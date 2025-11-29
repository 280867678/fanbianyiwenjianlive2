package com.zzhoujay.richtext;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.p002v4.util.Pair;
import android.widget.TextView;
import com.zzhoujay.richtext.ImageHolder;
import com.zzhoujay.richtext.callback.Callback;
import com.zzhoujay.richtext.callback.DrawableGetter;
import com.zzhoujay.richtext.callback.ImageFixCallback;
import com.zzhoujay.richtext.callback.ImageGetter;
import com.zzhoujay.richtext.callback.LinkFixCallback;
import com.zzhoujay.richtext.callback.OnImageClickListener;
import com.zzhoujay.richtext.callback.OnImageLongClickListener;
import com.zzhoujay.richtext.callback.OnUrlClickListener;
import com.zzhoujay.richtext.callback.OnUrlLongClickListener;
import com.zzhoujay.richtext.drawable.DrawableBorderHolder;
import com.zzhoujay.richtext.p111ig.DefaultImageDownloader;
import com.zzhoujay.richtext.p111ig.DefaultImageGetter;
import com.zzhoujay.richtext.p111ig.ImageDownloader;
import java.lang.ref.WeakReference;
import java.util.HashMap;

public final class RichTextConfig {
    public final boolean autoFix;
    public final boolean autoPlay;
    public final DrawableBorderHolder borderHolder;
    public final CacheType cacheType;
    public final Callback callback;
    public final int clickable;
    public final DrawableGetter errorImageDrawableGetter;
    public final int height;
    public final ImageDownloader imageDownloader;
    public final ImageFixCallback imageFixCallback;
    final ImageGetter imageGetter;
    public final LinkFixCallback linkFixCallback;
    public final boolean noImage;
    public final OnImageClickListener onImageClickListener;
    public final OnImageLongClickListener onImageLongClickListener;
    public final OnUrlClickListener onUrlClickListener;
    public final OnUrlLongClickListener onUrlLongClickListener;
    public final DrawableGetter placeHolderDrawableGetter;
    public final boolean resetSize;
    private WeakReference<RichText> richTextInstanceWeakReference;
    public final RichType richType;
    public final ImageHolder.ScaleType scaleType;
    public final boolean singleLoad;
    public final String source;
    public final int width;

    /* access modifiers changed from: package-private */
    public void setRichTextInstance(RichText richText) {
        if (this.richTextInstanceWeakReference == null) {
            this.richTextInstanceWeakReference = new WeakReference<>(richText);
        }
    }

    private RichTextConfig(RichTextConfigBuild richTextConfigBuild) {
        this(richTextConfigBuild.source, richTextConfigBuild.richType, richTextConfigBuild.autoFix, richTextConfigBuild.resetSize, richTextConfigBuild.cacheType, richTextConfigBuild.imageFixCallback, richTextConfigBuild.linkFixCallback, richTextConfigBuild.noImage, richTextConfigBuild.clickable, richTextConfigBuild.onImageClickListener, richTextConfigBuild.onUrlClickListener, richTextConfigBuild.onImageLongClickListener, richTextConfigBuild.onUrlLongClickListener, richTextConfigBuild.imageGetter, richTextConfigBuild.callback, richTextConfigBuild.autoPlay, richTextConfigBuild.scaleType, richTextConfigBuild.width, richTextConfigBuild.height, richTextConfigBuild.borderHolder, richTextConfigBuild.singleLoad, richTextConfigBuild.imageDownloader, richTextConfigBuild.placeHolderDrawableGetter, richTextConfigBuild.errorImageDrawableGetter);
    }

    private RichTextConfig(String str, RichType richType2, boolean z, boolean z2, CacheType cacheType2, ImageFixCallback imageFixCallback2, LinkFixCallback linkFixCallback2, boolean z3, int i, OnImageClickListener onImageClickListener2, OnUrlClickListener onUrlClickListener2, OnImageLongClickListener onImageLongClickListener2, OnUrlLongClickListener onUrlLongClickListener2, ImageGetter imageGetter2, Callback callback2, boolean z4, ImageHolder.ScaleType scaleType2, int i2, int i3, DrawableBorderHolder drawableBorderHolder, boolean z5, ImageDownloader imageDownloader2, DrawableGetter drawableGetter, DrawableGetter drawableGetter2) {
        this.source = str;
        this.richType = richType2;
        this.autoFix = z;
        this.resetSize = z2;
        this.imageFixCallback = imageFixCallback2;
        this.linkFixCallback = linkFixCallback2;
        this.noImage = z3;
        this.cacheType = cacheType2;
        this.onImageClickListener = onImageClickListener2;
        this.onUrlClickListener = onUrlClickListener2;
        this.onImageLongClickListener = onImageLongClickListener2;
        this.onUrlLongClickListener = onUrlLongClickListener2;
        this.imageGetter = imageGetter2;
        this.callback = callback2;
        this.scaleType = scaleType2;
        this.autoPlay = z4;
        this.width = i2;
        this.height = i3;
        this.borderHolder = drawableBorderHolder;
        this.singleLoad = z5;
        this.imageDownloader = imageDownloader2;
        this.placeHolderDrawableGetter = drawableGetter;
        this.errorImageDrawableGetter = drawableGetter2;
        this.clickable = (i != 0 || (onImageLongClickListener2 == null && onUrlLongClickListener2 == null && onImageClickListener2 == null && onUrlClickListener2 == null)) ? i : 1;
        new HashMap();
    }

    public static final class RichTextConfigBuild {
        private static final DrawableGetter ERROR_IMAGE_DRAWABLE_GETTER = new DrawableGetter() {
            /* class com.zzhoujay.richtext.RichTextConfig.RichTextConfigBuild.C48573 */

            @Override // com.zzhoujay.richtext.callback.DrawableGetter
            public Drawable getDrawable(ImageHolder imageHolder, RichTextConfig richTextConfig, TextView textView) {
                ColorDrawable colorDrawable = new ColorDrawable(-12303292);
                int width = textView.getWidth();
                colorDrawable.setBounds(0, 0, width, width / 2);
                RichTextConfigBuild.HANDLER.obtainMessage(9, Pair.create(colorDrawable, textView)).sendToTarget();
                return colorDrawable;
            }
        };
        private static final Handler HANDLER = new Handler(Looper.getMainLooper()) {
            /* class com.zzhoujay.richtext.RichTextConfig.RichTextConfigBuild.HandlerC48551 */

            public void dispatchMessage(Message message) {
                if (message.what == 9) {
                    Pair pair = (Pair) message.obj;
                    S s = pair.second;
                    int width = (s.getWidth() - s.getPaddingLeft()) - s.getPaddingRight();
                    pair.first.setBounds(0, 0, width, width / 2);
                }
            }
        };
        private static final DrawableGetter PLACE_HOLDER_DRAWABLE_GETTER = new DrawableGetter() {
            /* class com.zzhoujay.richtext.RichTextConfig.RichTextConfigBuild.C48562 */

            @Override // com.zzhoujay.richtext.callback.DrawableGetter
            public Drawable getDrawable(ImageHolder imageHolder, RichTextConfig richTextConfig, TextView textView) {
                ColorDrawable colorDrawable = new ColorDrawable(-3355444);
                int width = textView.getWidth();
                colorDrawable.setBounds(0, 0, width, width / 2);
                RichTextConfigBuild.HANDLER.obtainMessage(9, Pair.create(colorDrawable, textView)).sendToTarget();
                return colorDrawable;
            }
        };
        boolean autoFix = true;
        boolean autoPlay = false;
        DrawableBorderHolder borderHolder = new DrawableBorderHolder();
        CacheType cacheType = CacheType.all;
        Callback callback;
        int clickable = 0;
        DrawableGetter errorImageDrawableGetter = ERROR_IMAGE_DRAWABLE_GETTER;
        int height = Integer.MIN_VALUE;
        ImageDownloader imageDownloader;
        ImageFixCallback imageFixCallback;
        ImageGetter imageGetter;
        LinkFixCallback linkFixCallback;
        boolean noImage = false;
        OnImageClickListener onImageClickListener;
        OnImageLongClickListener onImageLongClickListener;
        OnUrlClickListener onUrlClickListener;
        OnUrlLongClickListener onUrlLongClickListener;
        DrawableGetter placeHolderDrawableGetter = PLACE_HOLDER_DRAWABLE_GETTER;
        boolean resetSize = false;
        RichType richType;
        ImageHolder.ScaleType scaleType = ImageHolder.ScaleType.none;
        boolean singleLoad = true;
        final String source;
        WeakReference<Object> tag;
        int width = Integer.MIN_VALUE;

        RichTextConfigBuild(String str, RichType richType2) {
            this.source = str;
            this.richType = richType2;
        }

        public RichText into(TextView textView) {
            if (this.imageGetter == null) {
                this.imageGetter = new DefaultImageGetter();
            }
            if ((this.imageGetter instanceof DefaultImageGetter) && this.imageDownloader == null) {
                try {
                    Class<?> cls = Class.forName("com.zzhoujay.okhttpimagedownloader.OkHttpImageDownloader");
                    ImageDownloader imageDownloader2 = (ImageDownloader) RichText.getArgs("com.zzhoujay.okhttpimagedownloader.OkHttpImageDownloader");
                    if (imageDownloader2 == null) {
                        imageDownloader2 = (ImageDownloader) cls.newInstance();
                        RichText.putArgs("com.zzhoujay.okhttpimagedownloader.OkHttpImageDownloader", imageDownloader2);
                    }
                    this.imageDownloader = imageDownloader2;
                } catch (Exception unused) {
                    DefaultImageDownloader defaultImageDownloader = (DefaultImageDownloader) RichText.getArgs(DefaultImageDownloader.GLOBAL_ID);
                    if (defaultImageDownloader == null) {
                        defaultImageDownloader = new DefaultImageDownloader();
                        RichText.putArgs(DefaultImageDownloader.GLOBAL_ID, defaultImageDownloader);
                    }
                    this.imageDownloader = defaultImageDownloader;
                }
            }
            RichText richText = new RichText(new RichTextConfig(this), textView);
            WeakReference<Object> weakReference = this.tag;
            if (weakReference != null) {
                RichText.bind(weakReference.get(), richText);
            }
            this.tag = null;
            richText.generateAndSet();
            return richText;
        }
    }
}
