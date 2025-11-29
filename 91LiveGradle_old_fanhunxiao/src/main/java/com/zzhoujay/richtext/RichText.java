package com.zzhoujay.richtext;

import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.zzhoujay.richtext.RichTextConfig;
import com.zzhoujay.richtext.cache.BitmapPool;
import com.zzhoujay.richtext.callback.ImageFixCallback;
import com.zzhoujay.richtext.callback.ImageLoadNotify;
import com.zzhoujay.richtext.ext.ContextKit;
import com.zzhoujay.richtext.ext.HtmlTagHandler;
import com.zzhoujay.richtext.ext.LongClickableLinkMovementMethod;
import com.zzhoujay.richtext.parser.CachedSpannedParser;
import com.zzhoujay.richtext.parser.Html2SpannedParser;
import com.zzhoujay.richtext.parser.ImageGetterWrapper;
import com.zzhoujay.richtext.parser.Markdown2SpannedParser;
import com.zzhoujay.richtext.parser.SpannedParser;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RichText implements ImageGetterWrapper, ImageLoadNotify {
    private static final HashMap<String, Object> GLOBAL_ARGS = new HashMap<>();
    private static Pattern IMAGE_HEIGHT_PATTERN = Pattern.compile("(height|HEIGHT)=\"(.*?)\"");
    private static Pattern IMAGE_SRC_PATTERN = Pattern.compile("(src|SRC)=\"(.*?)\"");
    private static Pattern IMAGE_TAG_PATTERN = Pattern.compile("<(img|IMG)(.*?)>");
    private static Pattern IMAGE_WIDTH_PATTERN = Pattern.compile("(width|WIDTH)=\"(.*?)\"");
    public static boolean debugMode;
    private final CachedSpannedParser cachedSpannedParser;
    private final RichTextConfig config;
    private int count;
    private HashMap<String, ImageHolder> imageHolderMap;
    private int loadingCount;
    private SoftReference<SpannableStringBuilder> richText;
    private final SpannedParser spannedParser;
    private final WeakReference<TextView> textViewWeakReference;

    static void bind(Object obj, RichText richText2) {
        RichTextPool.getPool().bind(obj, richText2);
    }

    public static void recycle() {
        BitmapPool.getPool().clear();
        RichTextPool.getPool().recycle();
    }

    static void putArgs(String str, Object obj) {
        synchronized (GLOBAL_ARGS) {
            GLOBAL_ARGS.put(str, obj);
        }
    }

    static Object getArgs(String str) {
        Object obj;
        synchronized (GLOBAL_ARGS) {
            obj = GLOBAL_ARGS.get(str);
        }
        return obj;
    }

    RichText(RichTextConfig richTextConfig, TextView textView) {
        RichState richState = RichState.ready;
        this.config = richTextConfig;
        this.textViewWeakReference = new WeakReference<>(textView);
        if (richTextConfig.richType == RichType.markdown) {
            this.spannedParser = new Markdown2SpannedParser(textView);
        } else {
            this.spannedParser = new Html2SpannedParser(new HtmlTagHandler(textView));
        }
        int i = richTextConfig.clickable;
        if (i > 0) {
            textView.setMovementMethod(new LongClickableLinkMovementMethod());
        } else if (i == 0) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        this.cachedSpannedParser = new CachedSpannedParser();
        richTextConfig.setRichTextInstance(this);
    }

    public static RichTextConfig.RichTextConfigBuild fromHtml(String str) {
        return from(str, RichType.html);
    }

    public static RichTextConfig.RichTextConfigBuild from(String str, RichType richType) {
        return new RichTextConfig.RichTextConfigBuild(str, richType);
    }

    /* access modifiers changed from: package-private */
    public void generateAndSet() {
        final TextView textView = this.textViewWeakReference.get();
        if (textView != null) {
            textView.post(new Runnable() {
                /* class com.zzhoujay.richtext.RichText.RunnableC48521 */

                public void run() {
                    RichText.this.asyncGenerate(textView);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public static class ParseAsyncTask extends AsyncTask<Void, Void, CharSequence> {
        private RichText richText;
        private WeakReference<TextView> textViewWeakReference;

        ParseAsyncTask(RichText richText2, TextView textView) {
            this.richText = richText2;
            this.textViewWeakReference = new WeakReference<>(textView);
        }

        /* access modifiers changed from: protected */
        public CharSequence doInBackground(Void[] voidArr) {
            if (this.textViewWeakReference.get() == null) {
                return null;
            }
            return this.richText.generateRichText();
        }

        /* access modifiers changed from: protected */
        public void onPostExecute(CharSequence charSequence) {
            TextView textView;
            WeakReference<TextView> weakReference = this.textViewWeakReference;
            if (weakReference != null && (textView = weakReference.get()) != null && charSequence != null) {
                textView.setText(charSequence);
                if (this.richText.config.callback != null) {
                    this.richText.config.callback.done(false);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void asyncGenerate(TextView textView) {
        ParseAsyncTask parseAsyncTask = new ParseAsyncTask(this, textView);
        new WeakReference(textView);
        if (this.config.singleLoad) {
            parseAsyncTask.execute(new Void[0]);
        } else {
            parseAsyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private CharSequence generateRichText() {
        SpannableStringBuilder spannableStringBuilder = null;
        if (this.textViewWeakReference.get() == null) {
            return null;
        }
        RichTextConfig richTextConfig = this.config;
        if (richTextConfig.richType != RichType.markdown) {
            analyzeImages(richTextConfig.source);
        } else {
            this.imageHolderMap = new HashMap<>();
        }
        RichState richState = RichState.loading;
        if (this.config.cacheType.intValue() > CacheType.none.intValue() + 100) {
            spannableStringBuilder = RichTextPool.getPool().loadCache(this.config.source);
        }
        if (spannableStringBuilder == null) {
            spannableStringBuilder = parseRichText();
        }
        this.richText = new SoftReference<>(spannableStringBuilder);
        this.config.imageGetter.registerImageLoadNotify(this);
        this.count = this.cachedSpannedParser.parse(spannableStringBuilder, this, this.config);
        return spannableStringBuilder;
    }

    @NonNull
    private SpannableStringBuilder parseRichText() {
        Spanned parse = this.spannedParser.parse(this.config.source);
        if (parse instanceof SpannableStringBuilder) {
            return (SpannableStringBuilder) parse;
        }
        if (parse == null) {
            parse = new SpannableString("");
        }
        return new SpannableStringBuilder(parse);
    }

    private synchronized void analyzeImages(String str) {
        this.imageHolderMap = new HashMap<>();
        int i = 0;
        Matcher matcher = IMAGE_TAG_PATTERN.matcher(str);
        while (matcher.find()) {
            String trim = matcher.group(2).trim();
            Matcher matcher2 = IMAGE_SRC_PATTERN.matcher(trim);
            String str2 = null;
            if (matcher2.find()) {
                str2 = matcher2.group(2).trim();
            }
            if (!TextUtils.isEmpty(str2)) {
                ImageHolder imageHolder = new ImageHolder(str2, i, this.config, this.textViewWeakReference.get());
                imageHolder.setIsGif(isGif(str2));
                if (!this.config.autoFix && !this.config.resetSize) {
                    Matcher matcher3 = IMAGE_WIDTH_PATTERN.matcher(trim);
                    if (matcher3.find()) {
                        imageHolder.setWidth(parseStringToInteger(matcher3.group(2).trim()));
                    }
                    Matcher matcher4 = IMAGE_HEIGHT_PATTERN.matcher(trim);
                    if (matcher4.find()) {
                        imageHolder.setHeight(parseStringToInteger(matcher4.group(2).trim()));
                    }
                }
                this.imageHolderMap.put(imageHolder.getSource(), imageHolder);
                i++;
            }
        }
    }

    private static int parseStringToInteger(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    private static boolean isGif(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf <= 0 || !"gif".toUpperCase().equals(str.substring(lastIndexOf + 1).toUpperCase())) {
            return false;
        }
        return true;
    }

    @Override // com.zzhoujay.richtext.parser.ImageGetterWrapper
    public Drawable getDrawable(String str) {
        TextView textView;
        ImageHolder imageHolder;
        this.loadingCount++;
        RichTextConfig richTextConfig = this.config;
        if (richTextConfig.imageGetter == null || richTextConfig.noImage || (textView = this.textViewWeakReference.get()) == null || !ContextKit.activityIsAlive(textView.getContext())) {
            return null;
        }
        RichTextConfig richTextConfig2 = this.config;
        if (richTextConfig2.richType == RichType.markdown) {
            imageHolder = new ImageHolder(str, this.loadingCount - 1, richTextConfig2, textView);
            this.imageHolderMap.put(str, imageHolder);
        } else {
            imageHolder = this.imageHolderMap.get(str);
            if (imageHolder == null) {
                imageHolder = new ImageHolder(str, this.loadingCount - 1, this.config, textView);
                this.imageHolderMap.put(str, imageHolder);
            }
        }
        imageHolder.setImageState(0);
        ImageFixCallback imageFixCallback = this.config.imageFixCallback;
        if (imageFixCallback != null) {
            imageFixCallback.onInit(imageHolder);
            if (!imageHolder.isShow()) {
                return null;
            }
        }
        RichTextConfig richTextConfig3 = this.config;
        return richTextConfig3.imageGetter.getDrawable(imageHolder, richTextConfig3, textView);
    }

    @Override // com.zzhoujay.richtext.callback.ImageLoadNotify
    public void done(Object obj) {
        SpannableStringBuilder spannableStringBuilder;
        if ((obj instanceof Integer) && ((Integer) obj).intValue() >= this.count) {
            RichState richState = RichState.loaded;
            TextView textView = this.textViewWeakReference.get();
            if (this.config.cacheType.intValue() >= CacheType.layout.intValue() && (spannableStringBuilder = this.richText.get()) != null) {
                RichTextPool.getPool().cache(this.config.source, spannableStringBuilder);
            }
            if (this.config.callback != null && textView != null) {
                textView.post(new Runnable() {
                    /* class com.zzhoujay.richtext.RichText.RunnableC48532 */

                    public void run() {
                        RichText.this.config.callback.done(true);
                    }
                });
            }
        }
    }
}
