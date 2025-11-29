package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0236j;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* loaded from: classes3.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {
    @AbstractC0209ag
    private static RequestOptions centerCropOptions;
    @AbstractC0209ag
    private static RequestOptions centerInsideOptions;
    @AbstractC0209ag
    private static RequestOptions circleCropOptions;
    @AbstractC0209ag
    private static RequestOptions fitCenterOptions;
    @AbstractC0209ag
    private static RequestOptions noAnimationOptions;
    @AbstractC0209ag
    private static RequestOptions noTransformOptions;
    @AbstractC0209ag
    private static RequestOptions skipMemoryCacheFalseOptions;
    @AbstractC0209ag
    private static RequestOptions skipMemoryCacheTrueOptions;

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions sizeMultiplierOf(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return new RequestOptions().sizeMultiplier(f);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions diskCacheStrategyOf(@AbstractC0208af DiskCacheStrategy diskCacheStrategy) {
        return new RequestOptions().diskCacheStrategy(diskCacheStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions priorityOf(@AbstractC0208af Priority priority) {
        return new RequestOptions().priority(priority);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions placeholderOf(@AbstractC0209ag Drawable drawable) {
        return new RequestOptions().placeholder(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions placeholderOf(@AbstractC0242p int i) {
        return new RequestOptions().placeholder(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions errorOf(@AbstractC0209ag Drawable drawable) {
        return new RequestOptions().error(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions errorOf(@AbstractC0242p int i) {
        return new RequestOptions().error(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions skipMemoryCacheOf(boolean z) {
        if (z) {
            if (skipMemoryCacheTrueOptions == null) {
                skipMemoryCacheTrueOptions = new RequestOptions().skipMemoryCache(true).autoClone();
            }
            return skipMemoryCacheTrueOptions;
        }
        if (skipMemoryCacheFalseOptions == null) {
            skipMemoryCacheFalseOptions = new RequestOptions().skipMemoryCache(false).autoClone();
        }
        return skipMemoryCacheFalseOptions;
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions overrideOf(@AbstractC0250x(m72204a = 0) int i, @AbstractC0250x(m72204a = 0) int i2) {
        return new RequestOptions().override(i, i2);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions overrideOf(@AbstractC0250x(m72204a = 0) int i) {
        return overrideOf(i, i);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions signatureOf(@AbstractC0208af Key key) {
        return new RequestOptions().signature(key);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions fitCenterTransform() {
        if (fitCenterOptions == null) {
            fitCenterOptions = new RequestOptions().fitCenter().autoClone();
        }
        return fitCenterOptions;
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions centerInsideTransform() {
        if (centerInsideOptions == null) {
            centerInsideOptions = new RequestOptions().centerInside().autoClone();
        }
        return centerInsideOptions;
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions centerCropTransform() {
        if (centerCropOptions == null) {
            centerCropOptions = new RequestOptions().centerCrop().autoClone();
        }
        return centerCropOptions;
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions circleCropTransform() {
        if (circleCropOptions == null) {
            circleCropOptions = new RequestOptions().circleCrop().autoClone();
        }
        return circleCropOptions;
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions bitmapTransform(@AbstractC0208af Transformation<Bitmap> transformation) {
        return new RequestOptions().transform(transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions noTransformation() {
        if (noTransformOptions == null) {
            noTransformOptions = new RequestOptions().dontTransform().autoClone();
        }
        return noTransformOptions;
    }

    @AbstractC0208af
    @AbstractC0236j
    public static <T> RequestOptions option(@AbstractC0208af Option<T> option, @AbstractC0208af T t) {
        return new RequestOptions().set(option, t);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions decodeTypeOf(@AbstractC0208af Class<?> cls) {
        return new RequestOptions().decode(cls);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions formatOf(@AbstractC0208af DecodeFormat decodeFormat) {
        return new RequestOptions().format(decodeFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions frameOf(@AbstractC0250x(m72204a = 0) long j) {
        return new RequestOptions().frame(j);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions downsampleOf(@AbstractC0208af DownsampleStrategy downsampleStrategy) {
        return new RequestOptions().downsample(downsampleStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions timeoutOf(@AbstractC0250x(m72204a = 0) int i) {
        return new RequestOptions().timeout(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions encodeQualityOf(@AbstractC0250x(m72204a = 0, m72203b = 100) int i) {
        return new RequestOptions().encodeQuality(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions encodeFormatOf(@AbstractC0208af Bitmap.CompressFormat compressFormat) {
        return new RequestOptions().encodeFormat(compressFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    public static RequestOptions noAnimation() {
        if (noAnimationOptions == null) {
            noAnimationOptions = new RequestOptions().dontAnimate().autoClone();
        }
        return noAnimationOptions;
    }
}
