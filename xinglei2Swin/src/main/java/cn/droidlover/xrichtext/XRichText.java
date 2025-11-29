package cn.droidlover.xrichtext;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Html.ImageGetter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class XRichText extends TextView implements OnGlobalLayoutListener {
    private static Pattern PATTERN_IMG_HEIGHT = Pattern.compile("height=\"(.*?)\"");
    private static Pattern PATTERN_IMG_SRC = Pattern.compile("src=\"(.*?)\"");
    private static Pattern PATTERN_IMG_TAG = Pattern.compile("\\<img(.*?)\\>");
    private static Pattern PATTERN_IMG_WIDTH = Pattern.compile("width=\"(.*?)\"");
    Callback callback;
    ImageLoader downLoader;
    private HashMap<String, ImageHolder> imageHolderMap = new HashMap();
    LocalImageGetter imgGetter;
    private boolean isInit = true;
    private int richWidth;

    /* renamed from: cn.droidlover.xrichtext.XRichText$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$cn$droidlover$xrichtext$XRichText$Style = new int[Style.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = cn.droidlover.xrichtext.XRichText.Style.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$cn$droidlover$xrichtext$XRichText$Style = r0;
            r0 = $SwitchMap$cn$droidlover$xrichtext$XRichText$Style;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = cn.droidlover.xrichtext.XRichText.Style.LEFT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$cn$droidlover$xrichtext$XRichText$Style;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = cn.droidlover.xrichtext.XRichText.Style.CENTER;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$cn$droidlover$xrichtext$XRichText$Style;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = cn.droidlover.xrichtext.XRichText.Style.RIGHT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.droidlover.xrichtext.XRichText.2.<clinit>():void");
        }
    }

    public interface Callback {
        void onFix(ImageHolder imageHolder);

        void onImageClick(List<String> list, int i);

        boolean onLinkClick(String str);
    }

    public static class BaseClickCallback implements Callback {
        public void onFix(ImageHolder imageHolder) {
        }

        public void onImageClick(List<String> list, int i) {
        }

        public boolean onLinkClick(String str) {
            return false;
        }
    }

    public interface ILoad {
        void afterLoad();
    }

    public static class ImageHolder {
        private int height = -1;
        private int position;
        private String src;
        private Style style = Style.CENTER;
        private int width = -1;

        public ImageHolder(String str, int i) {
            this.src = str;
            this.position = i;
        }

        public String getSrc() {
            return this.src;
        }

        public void setSrc(String str) {
            this.src = str;
        }

        public int getPosition() {
            return this.position;
        }

        public void setPosition(int i) {
            this.position = i;
        }

        public int getWidth() {
            return this.width;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public Style getStyle() {
            return this.style;
        }

        public void setStyle(Style style) {
            this.style = style;
        }

        public Bitmap valid(Bitmap bitmap, int i) {
            if (bitmap == null) {
                return null;
            }
            int i2 = this.width;
            int i3 = this.height;
            if (i2 == -1 || i3 == -1) {
                i2 = bitmap.getWidth();
                i3 = bitmap.getHeight();
            }
            if (i2 >= i) {
                i3 = (int) (((float) i3) * ((((float) i) * 1.0f) / ((float) i2)));
            } else {
                i = i2;
            }
            this.width = i;
            this.height = i3;
            return Kit.scaleImageTo(bitmap, i, i3, false);
        }
    }

    private static class Kit {
        private Kit() {
        }

        private static Bitmap scaleImageTo(Bitmap bitmap, int i, int i2, boolean z) {
            return scaleImage(bitmap, ((float) i) / ((float) bitmap.getWidth()), ((float) i2) / ((float) bitmap.getHeight()), z);
        }

        private static Bitmap scaleImage(Bitmap bitmap, float f, float f2, boolean z) {
            if (bitmap == null) {
                return null;
            }
            Matrix matrix = new Matrix();
            matrix.postScale(f, f2);
            f = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            if (z && bitmap.isRecycled() == null) {
                bitmap.recycle();
            }
            return f;
        }
    }

    public static class LinkSpan extends URLSpan {
        private Callback callback;

        public LinkSpan(String str, Callback callback) {
            super(str);
            this.callback = callback;
        }

        public void onClick(View view) {
            Callback callback = this.callback;
            if (callback == null || !callback.onLinkClick(getURL())) {
                super.onClick(view);
            }
        }
    }

    private class LocalImageGetter implements ImageGetter {
        private LocalImageGetter() {
        }

        public Drawable getDrawable(String str) {
            final Drawable urlDrawable = new UrlDrawable();
            final ImageHolder imageHolder = (ImageHolder) XRichText.this.imageHolderMap.get(str);
            if (imageHolder == null) {
                return null;
            }
            TextView textView = XRichText.this;
            if (textView.downLoader == null) {
                textView.downLoader = new BaseImageLoader(textView.getContext());
            }
            LoaderTask.getThreadPoolExecutor().execute(new Runnable() {
                public void run() {
                    try {
                        final Bitmap bitmap = XRichText.this.downLoader.getBitmap(imageHolder.getSrc());
                        if (bitmap != null) {
                            LoaderTask.getMainHandler().obtainMessage(100, new ILoad() {
                                public void afterLoad() {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    XRichText.this.fillBmp(urlDrawable, imageHolder, bitmap);
                                }
                            }).sendToTarget();
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            });
            return urlDrawable;
        }
    }

    public enum Style {
        LEFT,
        CENTER,
        RIGHT
    }

    public static class UrlDrawable extends BitmapDrawable {
        private Bitmap bitmap;
        private Paint paint = new Paint();
        private Rect rect;

        public void draw(Canvas canvas) {
            Bitmap bitmap = this.bitmap;
            if (bitmap != null) {
                Rect rect = this.rect;
                canvas.drawBitmap(bitmap, (float) rect.left, (float) rect.top, this.paint);
            }
        }

        public void setBitmap(Bitmap bitmap, Rect rect) {
            this.bitmap = bitmap;
            this.rect = rect;
        }
    }

    public XRichText(Context context) {
        super(context);
    }

    public XRichText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public XRichText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void text(String str) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        int i2;
        queryImgs(str);
        if (this.imgGetter == null) {
            this.imgGetter = new LocalImageGetter();
        }
        str = Html.fromHtml(str, this.imgGetter, null);
        if (str instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) str;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(str);
        }
        int i3 = 0;
        ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
        final List arrayList = new ArrayList();
        int length = imageSpanArr.length;
        for (i = 0; i < length; i++) {
            ImageSpan imageSpan = imageSpanArr[i];
            String source = imageSpan.getSource();
            int spanStart = spannableStringBuilder.getSpanStart(imageSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(imageSpan);
            arrayList.add(source);
            AnonymousClass1 anonymousClass1 = new ClickableSpan() {
                public void onClick(View view) {
                    view = XRichText.this.callback;
                    if (view != null) {
                        view.onImageClick((ArrayList) arrayList, i);
                    }
                }
            };
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilder.getSpans(spanStart, spanEnd, ClickableSpan.class);
            if (!(clickableSpanArr == null || clickableSpanArr.length == 0)) {
                for (Object removeSpan : clickableSpanArr) {
                    spannableStringBuilder.removeSpan(removeSpan);
                }
            }
            spannableStringBuilder.setSpan(anonymousClass1, spanStart, spanEnd, 33);
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        if (uRLSpanArr == null) {
            i2 = 0;
        } else {
            i2 = uRLSpanArr.length;
        }
        while (i3 < i2) {
            URLSpan uRLSpan = uRLSpanArr[i3];
            i = spannableStringBuilder.getSpanStart(uRLSpan);
            spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            spannableStringBuilder.setSpan(new LinkSpan(uRLSpan.getURL(), this.callback), i, spanEnd, 33);
            i3++;
        }
        super.setText(str);
        setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void queryImgs(String str) {
        str = PATTERN_IMG_TAG.matcher(str);
        int i = 0;
        while (str.find()) {
            CharSequence trim = str.group().trim();
            Matcher matcher = PATTERN_IMG_SRC.matcher(trim);
            Object obj = null;
            if (matcher.find()) {
                obj = getTextBetweenQuotation(matcher.group().trim().substring(4));
            }
            if (!TextUtils.isEmpty(obj)) {
                ImageHolder imageHolder = new ImageHolder(obj, i);
                Matcher matcher2 = PATTERN_IMG_WIDTH.matcher(trim);
                if (matcher2.find()) {
                    imageHolder.setWidth(str2Int(getTextBetweenQuotation(matcher2.group().trim().substring(6))));
                }
                Matcher matcher3 = PATTERN_IMG_HEIGHT.matcher(trim);
                if (matcher3.find()) {
                    imageHolder.setHeight(str2Int(getTextBetweenQuotation(matcher3.group().trim().substring(6))));
                }
                this.imageHolderMap.put(imageHolder.src, imageHolder);
                i++;
            }
        }
    }

    public void fillBmp(UrlDrawable urlDrawable, ImageHolder imageHolder, Bitmap bitmap) {
        if (!(urlDrawable == null || imageHolder == null || bitmap == null)) {
            if (this.richWidth > 0) {
                Callback callback = this.callback;
                if (callback != null) {
                    callback.onFix(imageHolder);
                }
                bitmap = imageHolder.valid(bitmap, this.richWidth);
                if (bitmap != null) {
                    wrapDrawable(urlDrawable, imageHolder, bitmap);
                }
            }
        }
    }

    private void wrapDrawable(UrlDrawable urlDrawable, ImageHolder imageHolder, Bitmap bitmap) {
        if (bitmap.getWidth() <= this.richWidth) {
            Rect rect = null;
            imageHolder = AnonymousClass2.$SwitchMap$cn$droidlover$xrichtext$XRichText$Style[imageHolder.style.ordinal()];
            if (imageHolder == 1) {
                rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            } else if (imageHolder == 2) {
                imageHolder = (this.richWidth - bitmap.getWidth()) / 2;
                if (imageHolder < null) {
                    imageHolder = null;
                }
                rect = new Rect(imageHolder, 0, bitmap.getWidth() + imageHolder, bitmap.getHeight());
            } else if (imageHolder == 3) {
                imageHolder = this.richWidth - bitmap.getWidth();
                if (imageHolder < null) {
                    imageHolder = null;
                }
                rect = new Rect(imageHolder, 0, this.richWidth, bitmap.getHeight());
            }
            urlDrawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            urlDrawable.setBitmap(bitmap, rect);
            setText(getText());
        }
    }

    private static String getTextBetweenQuotation(String str) {
        str = Pattern.compile("\"(.*?)\"").matcher(str);
        return str.find() ? str.group(1) : null;
    }

    private int str2Int(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ Exception -> 0x0009 }
        r1 = r1.intValue();	 Catch:{ Exception -> 0x0009 }
        goto L_0x000a;
    L_0x0009:
        r1 = -1;
    L_0x000a:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.droidlover.xrichtext.XRichText.str2Int(java.lang.String):int");
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @TargetApi(16)
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    public XRichText callback(Callback callback) {
        this.callback = callback;
        return this;
    }

    public XRichText imageDownloader(ImageLoader imageLoader) {
        this.downLoader = imageLoader;
        return this;
    }

    public void onGlobalLayout() {
        if (this.isInit) {
            this.richWidth = (getWidth() - getPaddingLeft()) - getPaddingRight();
            if (this.richWidth > 0) {
                this.isInit = false;
            }
        }
    }
}
