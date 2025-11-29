package org.xutils.image;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.lang.reflect.Field;
import org.xutils.common.util.DensityUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;

/* loaded from: classes.dex */
public class ImageOptions {
    public static final ImageOptions DEFAULT = new ImageOptions();

    /* renamed from: a */
    private int f67070a = 0;

    /* renamed from: b */
    private int f67071b = 0;

    /* renamed from: c */
    private int f67072c = 0;

    /* renamed from: d */
    private int f67073d = 0;

    /* renamed from: e */
    private boolean f67074e = false;

    /* renamed from: f */
    private int f67075f = 0;

    /* renamed from: g */
    private boolean f67076g = false;

    /* renamed from: h */
    private boolean f67077h = false;

    /* renamed from: i */
    private boolean f67078i = false;

    /* renamed from: j */
    private boolean f67079j = true;

    /* renamed from: k */
    private Bitmap.Config f67080k = Bitmap.Config.RGB_565;

    /* renamed from: l */
    private boolean f67081l = true;

    /* renamed from: m */
    private int f67082m = 0;

    /* renamed from: n */
    private int f67083n = 0;

    /* renamed from: o */
    private Drawable f67084o = null;

    /* renamed from: p */
    private Drawable f67085p = null;

    /* renamed from: q */
    private boolean f67086q = true;

    /* renamed from: r */
    private ImageView.ScaleType f67087r = ImageView.ScaleType.CENTER_INSIDE;

    /* renamed from: s */
    private ImageView.ScaleType f67088s = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: t */
    private boolean f67089t = false;

    /* renamed from: u */
    private Animation f67090u = null;

    /* renamed from: v */
    private boolean f67091v = true;

    /* renamed from: w */
    private ParamsBuilder f67092w;

    /* loaded from: classes.dex */
    public interface ParamsBuilder {
        RequestParams buildParams(RequestParams requestParams, ImageOptions imageOptions);
    }

    protected ImageOptions() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m877a(ImageView imageView) {
        int i;
        int i2 = this.f67072c;
        if (i2 <= 0 || (i = this.f67073d) <= 0) {
            int screenWidth = DensityUtil.getScreenWidth();
            int screenHeight = DensityUtil.getScreenHeight();
            if (this.f67072c < 0) {
                this.f67070a = (screenWidth * 3) / 2;
                this.f67079j = false;
            }
            if (this.f67073d < 0) {
                this.f67071b = (screenHeight * 3) / 2;
                this.f67079j = false;
            }
            if (imageView != null || this.f67070a > 0 || this.f67071b > 0) {
                int i3 = this.f67070a;
                int i4 = this.f67071b;
                if (imageView != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        if (i3 <= 0) {
                            if (layoutParams.width > 0) {
                                i3 = layoutParams.width;
                                if (this.f67072c <= 0) {
                                    this.f67072c = i3;
                                }
                            } else if (layoutParams.width != -2) {
                                i3 = imageView.getWidth();
                            }
                        }
                        if (i4 <= 0) {
                            if (layoutParams.height > 0) {
                                i4 = layoutParams.height;
                                if (this.f67073d <= 0) {
                                    this.f67073d = i4;
                                }
                            } else if (layoutParams.height != -2) {
                                i4 = imageView.getHeight();
                            }
                        }
                    }
                    if (i3 <= 0) {
                        i3 = m876a(imageView, "mMaxWidth");
                    }
                    if (i4 <= 0) {
                        i4 = m876a(imageView, "mMaxHeight");
                    }
                }
                if (i3 > 0) {
                    screenWidth = i3;
                }
                if (i4 > 0) {
                    screenHeight = i4;
                }
                this.f67070a = screenWidth;
                this.f67071b = screenHeight;
                return;
            }
            this.f67070a = screenWidth;
            this.f67071b = screenHeight;
            return;
        }
        this.f67070a = i2;
        this.f67071b = i;
    }

    public int getMaxWidth() {
        return this.f67070a;
    }

    public int getMaxHeight() {
        return this.f67071b;
    }

    public int getWidth() {
        return this.f67072c;
    }

    public int getHeight() {
        return this.f67073d;
    }

    public boolean isCrop() {
        return this.f67074e;
    }

    public int getRadius() {
        return this.f67075f;
    }

    public boolean isSquare() {
        return this.f67076g;
    }

    public boolean isCircular() {
        return this.f67077h;
    }

    public boolean isIgnoreGif() {
        return this.f67081l;
    }

    public boolean isAutoRotate() {
        return this.f67078i;
    }

    public boolean isCompress() {
        return this.f67079j;
    }

    public Bitmap.Config getConfig() {
        return this.f67080k;
    }

    public Drawable getLoadingDrawable(ImageView imageView) {
        if (this.f67084o == null && this.f67082m > 0 && imageView != null) {
            try {
                this.f67084o = imageView.getResources().getDrawable(this.f67082m);
            } catch (Throwable th) {
                LogUtil.m973e(th.getMessage(), th);
            }
        }
        return this.f67084o;
    }

    public Drawable getFailureDrawable(ImageView imageView) {
        if (this.f67085p == null && this.f67083n > 0 && imageView != null) {
            try {
                this.f67085p = imageView.getResources().getDrawable(this.f67083n);
            } catch (Throwable th) {
                LogUtil.m973e(th.getMessage(), th);
            }
        }
        return this.f67085p;
    }

    public boolean isFadeIn() {
        return this.f67089t;
    }

    public Animation getAnimation() {
        return this.f67090u;
    }

    public ImageView.ScaleType getPlaceholderScaleType() {
        return this.f67087r;
    }

    public ImageView.ScaleType getImageScaleType() {
        return this.f67088s;
    }

    public boolean isForceLoadingDrawable() {
        return this.f67086q;
    }

    public boolean isUseMemCache() {
        return this.f67091v;
    }

    public ParamsBuilder getParamsBuilder() {
        return this.f67092w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageOptions imageOptions = (ImageOptions) obj;
        return this.f67070a == imageOptions.f67070a && this.f67071b == imageOptions.f67071b && this.f67072c == imageOptions.f67072c && this.f67073d == imageOptions.f67073d && this.f67074e == imageOptions.f67074e && this.f67075f == imageOptions.f67075f && this.f67076g == imageOptions.f67076g && this.f67077h == imageOptions.f67077h && this.f67078i == imageOptions.f67078i && this.f67079j == imageOptions.f67079j && this.f67080k == imageOptions.f67080k;
    }

    public int hashCode() {
        int i = ((((((((((((((((((this.f67070a * 31) + this.f67071b) * 31) + this.f67072c) * 31) + this.f67073d) * 31) + (this.f67074e ? 1 : 0)) * 31) + this.f67075f) * 31) + (this.f67076g ? 1 : 0)) * 31) + (this.f67077h ? 1 : 0)) * 31) + (this.f67078i ? 1 : 0)) * 31) + (this.f67079j ? 1 : 0)) * 31;
        Bitmap.Config config = this.f67080k;
        return i + (config != null ? config.hashCode() : 0);
    }

    public String toString() {
        return AbstractC17582d.f55805a + this.f67070a + AbstractC17582d.f55805a + this.f67071b + AbstractC17582d.f55805a + this.f67072c + AbstractC17582d.f55805a + this.f67073d + AbstractC17582d.f55805a + this.f67075f + AbstractC17582d.f55805a + this.f67080k + AbstractC17582d.f55805a + (this.f67074e ? 1 : 0) + (this.f67076g ? 1 : 0) + (this.f67077h ? 1 : 0) + (this.f67078i ? 1 : 0) + (this.f67079j ? 1 : 0);
    }

    /* renamed from: a */
    private static int m876a(ImageView imageView, String str) {
        try {
            Field declaredField = ImageView.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            int intValue = ((Integer) declaredField.get(imageView)).intValue();
            if (intValue <= 0 || intValue >= Integer.MAX_VALUE) {
                return 0;
            }
            return intValue;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class Builder {
        protected ImageOptions options;

        public Builder() {
            newImageOptions();
        }

        protected void newImageOptions() {
            this.options = new ImageOptions();
        }

        public ImageOptions build() {
            return this.options;
        }

        public Builder setSize(int i, int i2) {
            this.options.f67072c = i;
            this.options.f67073d = i2;
            return this;
        }

        public Builder setCrop(boolean z) {
            this.options.f67074e = z;
            return this;
        }

        public Builder setRadius(int i) {
            this.options.f67075f = i;
            return this;
        }

        public Builder setSquare(boolean z) {
            this.options.f67076g = z;
            return this;
        }

        public Builder setCircular(boolean z) {
            this.options.f67077h = z;
            return this;
        }

        public Builder setAutoRotate(boolean z) {
            this.options.f67078i = z;
            return this;
        }

        public Builder setConfig(Bitmap.Config config) {
            this.options.f67080k = config;
            return this;
        }

        public Builder setIgnoreGif(boolean z) {
            this.options.f67081l = z;
            return this;
        }

        public Builder setLoadingDrawableId(int i) {
            this.options.f67082m = i;
            return this;
        }

        public Builder setLoadingDrawable(Drawable drawable) {
            this.options.f67084o = drawable;
            return this;
        }

        public Builder setFailureDrawableId(int i) {
            this.options.f67083n = i;
            return this;
        }

        public Builder setFailureDrawable(Drawable drawable) {
            this.options.f67085p = drawable;
            return this;
        }

        public Builder setFadeIn(boolean z) {
            this.options.f67089t = z;
            return this;
        }

        public Builder setAnimation(Animation animation) {
            this.options.f67090u = animation;
            return this;
        }

        public Builder setPlaceholderScaleType(ImageView.ScaleType scaleType) {
            this.options.f67087r = scaleType;
            return this;
        }

        public Builder setImageScaleType(ImageView.ScaleType scaleType) {
            this.options.f67088s = scaleType;
            return this;
        }

        public Builder setForceLoadingDrawable(boolean z) {
            this.options.f67086q = z;
            return this;
        }

        public Builder setUseMemCache(boolean z) {
            this.options.f67091v = z;
            return this;
        }

        public Builder setParamsBuilder(ParamsBuilder paramsBuilder) {
            this.options.f67092w = paramsBuilder;
            return this;
        }
    }
}
