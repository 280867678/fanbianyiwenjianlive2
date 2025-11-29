package p477jc.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0236j;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
import java.util.Map;
import p477jc.glide.Priority;
import p477jc.glide.load.DecodeFormat;
import p477jc.glide.load.Key;
import p477jc.glide.load.MultiTransformation;
import p477jc.glide.load.Option;
import p477jc.glide.load.Options;
import p477jc.glide.load.Transformation;
import p477jc.glide.load.engine.DiskCacheStrategy;
import p477jc.glide.load.model.stream.HttpGlideUrlLoader;
import p477jc.glide.load.resource.bitmap.BitmapEncoder;
import p477jc.glide.load.resource.bitmap.CenterCrop;
import p477jc.glide.load.resource.bitmap.CenterInside;
import p477jc.glide.load.resource.bitmap.CircleCrop;
import p477jc.glide.load.resource.bitmap.DownsampleStrategy;
import p477jc.glide.load.resource.bitmap.Downsampler;
import p477jc.glide.load.resource.bitmap.DrawableTransformation;
import p477jc.glide.load.resource.bitmap.FitCenter;
import p477jc.glide.load.resource.bitmap.VideoDecoder;
import p477jc.glide.load.resource.gif.GifDrawable;
import p477jc.glide.load.resource.gif.GifDrawableTransformation;
import p477jc.glide.load.resource.gif.GifOptions;
import p477jc.glide.signature.EmptySignature;
import p477jc.glide.util.CachedHashCodeArrayMap;
import p477jc.glide.util.Preconditions;
import p477jc.glide.util.Util;

/* renamed from: jc.glide.request.RequestOptions */
/* loaded from: classes.dex */
public class RequestOptions implements Cloneable {
    private static final int DISK_CACHE_STRATEGY = 4;
    private static final int ERROR_ID = 32;
    private static final int ERROR_PLACEHOLDER = 16;
    private static final int FALLBACK = 8192;
    private static final int FALLBACK_ID = 16384;
    private static final int IS_CACHEABLE = 256;
    private static final int ONLY_RETRIEVE_FROM_CACHE = 524288;
    private static final int OVERRIDE = 512;
    private static final int PLACEHOLDER = 64;
    private static final int PLACEHOLDER_ID = 128;
    private static final int PRIORITY = 8;
    private static final int RESOURCE_CLASS = 4096;
    private static final int SIGNATURE = 1024;
    private static final int SIZE_MULTIPLIER = 2;
    private static final int THEME = 32768;
    private static final int TRANSFORMATION = 2048;
    private static final int TRANSFORMATION_ALLOWED = 65536;
    private static final int TRANSFORMATION_REQUIRED = 131072;
    private static final int UNSET = -1;
    private static final int USE_ANIMATION_POOL = 1048576;
    private static final int USE_UNLIMITED_SOURCE_GENERATORS_POOL = 262144;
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
    private int errorId;
    @AbstractC0209ag
    private Drawable errorPlaceholder;
    @AbstractC0209ag
    private Drawable fallbackDrawable;
    private int fallbackId;
    private int fields;
    private boolean isAutoCloneEnabled;
    private boolean isLocked;
    private boolean isTransformationRequired;
    private boolean onlyRetrieveFromCache;
    @AbstractC0209ag
    private Drawable placeholderDrawable;
    private int placeholderId;
    @AbstractC0209ag
    private Resources.Theme theme;
    private boolean useAnimationPool;
    private boolean useUnlimitedSourceGeneratorsPool;
    private float sizeMultiplier = 1.0f;
    @AbstractC0208af
    private DiskCacheStrategy diskCacheStrategy = DiskCacheStrategy.AUTOMATIC;
    @AbstractC0208af
    private Priority priority = Priority.NORMAL;
    private boolean isCacheable = true;
    private int overrideHeight = -1;
    private int overrideWidth = -1;
    @AbstractC0208af
    private Key signature = EmptySignature.obtain();
    private boolean isTransformationAllowed = true;
    @AbstractC0208af
    private Options options = new Options();
    @AbstractC0208af
    private Map<Class<?>, Transformation<?>> transformations = new CachedHashCodeArrayMap();
    @AbstractC0208af
    private Class<?> resourceClass = Object.class;
    private boolean isScaleOnlyOrNoTransform = true;

    private static boolean isSet(int i, int i2) {
        return (i & i2) != 0;
    }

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

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions sizeMultiplier(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        if (this.isAutoCloneEnabled) {
            return clone().sizeMultiplier(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.sizeMultiplier = f;
        this.fields |= 2;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions useUnlimitedSourceGeneratorsPool(boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().useUnlimitedSourceGeneratorsPool(z);
        }
        this.useUnlimitedSourceGeneratorsPool = z;
        this.fields |= 262144;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions useAnimationPool(boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().useAnimationPool(z);
        }
        this.useAnimationPool = z;
        this.fields |= 1048576;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions onlyRetrieveFromCache(boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().onlyRetrieveFromCache(z);
        }
        this.onlyRetrieveFromCache = z;
        this.fields |= 524288;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions diskCacheStrategy(@AbstractC0208af DiskCacheStrategy diskCacheStrategy) {
        if (this.isAutoCloneEnabled) {
            return clone().diskCacheStrategy(diskCacheStrategy);
        }
        this.diskCacheStrategy = (DiskCacheStrategy) Preconditions.checkNotNull(diskCacheStrategy);
        this.fields |= 4;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions priority(@AbstractC0208af Priority priority) {
        if (this.isAutoCloneEnabled) {
            return clone().priority(priority);
        }
        this.priority = (Priority) Preconditions.checkNotNull(priority);
        this.fields |= 8;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions placeholder(@AbstractC0209ag Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return clone().placeholder(drawable);
        }
        this.placeholderDrawable = drawable;
        this.fields |= 64;
        this.placeholderId = 0;
        this.fields &= -129;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions placeholder(@AbstractC0242p int i) {
        if (this.isAutoCloneEnabled) {
            return clone().placeholder(i);
        }
        this.placeholderId = i;
        this.fields |= 128;
        this.placeholderDrawable = null;
        this.fields &= -65;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions fallback(@AbstractC0209ag Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return clone().fallback(drawable);
        }
        this.fallbackDrawable = drawable;
        this.fields |= 8192;
        this.fallbackId = 0;
        this.fields &= -16385;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions fallback(@AbstractC0242p int i) {
        if (this.isAutoCloneEnabled) {
            return clone().fallback(i);
        }
        this.fallbackId = i;
        this.fields |= 16384;
        this.fallbackDrawable = null;
        this.fields &= -8193;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions error(@AbstractC0209ag Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return clone().error(drawable);
        }
        this.errorPlaceholder = drawable;
        this.fields |= 16;
        this.errorId = 0;
        this.fields &= -33;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions error(@AbstractC0242p int i) {
        if (this.isAutoCloneEnabled) {
            return clone().error(i);
        }
        this.errorId = i;
        this.fields |= 32;
        this.errorPlaceholder = null;
        this.fields &= -17;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions theme(@AbstractC0209ag Resources.Theme theme) {
        if (this.isAutoCloneEnabled) {
            return clone().theme(theme);
        }
        this.theme = theme;
        this.fields |= 32768;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions skipMemoryCache(boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().skipMemoryCache(true);
        }
        this.isCacheable = !z;
        this.fields |= 256;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions override(int i, int i2) {
        if (this.isAutoCloneEnabled) {
            return clone().override(i, i2);
        }
        this.overrideWidth = i;
        this.overrideHeight = i2;
        this.fields |= 512;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions override(int i) {
        return override(i, i);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions signature(@AbstractC0208af Key key) {
        if (this.isAutoCloneEnabled) {
            return clone().signature(key);
        }
        this.signature = (Key) Preconditions.checkNotNull(key);
        this.fields |= 1024;
        return selfOrThrowIfLocked();
    }

    @AbstractC0236j
    public RequestOptions clone() {
        try {
            RequestOptions requestOptions = (RequestOptions) super.clone();
            requestOptions.options = new Options();
            requestOptions.options.putAll(this.options);
            requestOptions.transformations = new CachedHashCodeArrayMap();
            requestOptions.transformations.putAll(this.transformations);
            requestOptions.isLocked = false;
            requestOptions.isAutoCloneEnabled = false;
            return requestOptions;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @AbstractC0208af
    @AbstractC0236j
    public <T> RequestOptions set(@AbstractC0208af Option<T> option, @AbstractC0208af T t) {
        if (this.isAutoCloneEnabled) {
            return clone().set(option, t);
        }
        Preconditions.checkNotNull(option);
        Preconditions.checkNotNull(t);
        this.options.set(option, t);
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions decode(@AbstractC0208af Class<?> cls) {
        if (this.isAutoCloneEnabled) {
            return clone().decode(cls);
        }
        this.resourceClass = (Class) Preconditions.checkNotNull(cls);
        this.fields |= 4096;
        return selfOrThrowIfLocked();
    }

    public final boolean isTransformationAllowed() {
        return this.isTransformationAllowed;
    }

    public final boolean isTransformationSet() {
        return isSet(2048);
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions encodeFormat(@AbstractC0208af Bitmap.CompressFormat compressFormat) {
        return set(BitmapEncoder.COMPRESSION_FORMAT, Preconditions.checkNotNull(compressFormat));
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions encodeQuality(@AbstractC0250x(m72204a = 0, m72203b = 100) int i) {
        return set(BitmapEncoder.COMPRESSION_QUALITY, Integer.valueOf(i));
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions frame(@AbstractC0250x(m72204a = 0) long j) {
        return set(VideoDecoder.TARGET_FRAME, Long.valueOf(j));
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions format(@AbstractC0208af DecodeFormat decodeFormat) {
        Preconditions.checkNotNull(decodeFormat);
        return set(Downsampler.DECODE_FORMAT, decodeFormat).set(GifOptions.DECODE_FORMAT, decodeFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions disallowHardwareConfig() {
        return set(Downsampler.ALLOW_HARDWARE_CONFIG, false);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions downsample(@AbstractC0208af DownsampleStrategy downsampleStrategy) {
        return set(DownsampleStrategy.OPTION, Preconditions.checkNotNull(downsampleStrategy));
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions timeout(@AbstractC0250x(m72204a = 0) int i) {
        return set(HttpGlideUrlLoader.TIMEOUT, Integer.valueOf(i));
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions optionalCenterCrop() {
        return optionalTransform(DownsampleStrategy.CENTER_OUTSIDE, new CenterCrop());
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions centerCrop() {
        return transform(DownsampleStrategy.CENTER_OUTSIDE, new CenterCrop());
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions optionalFitCenter() {
        return optionalScaleOnlyTransform(DownsampleStrategy.FIT_CENTER, new FitCenter());
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions fitCenter() {
        return scaleOnlyTransform(DownsampleStrategy.FIT_CENTER, new FitCenter());
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions optionalCenterInside() {
        return optionalScaleOnlyTransform(DownsampleStrategy.CENTER_INSIDE, new CenterInside());
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions centerInside() {
        return scaleOnlyTransform(DownsampleStrategy.CENTER_INSIDE, new CenterInside());
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions optionalCircleCrop() {
        return optionalTransform(DownsampleStrategy.CENTER_OUTSIDE, new CircleCrop());
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions circleCrop() {
        return transform(DownsampleStrategy.CENTER_INSIDE, new CircleCrop());
    }

    @AbstractC0208af
    final RequestOptions optionalTransform(@AbstractC0208af DownsampleStrategy downsampleStrategy, @AbstractC0208af Transformation<Bitmap> transformation) {
        if (this.isAutoCloneEnabled) {
            return clone().optionalTransform(downsampleStrategy, transformation);
        }
        downsample(downsampleStrategy);
        return transform(transformation, false);
    }

    @AbstractC0208af
    @AbstractC0236j
    final RequestOptions transform(@AbstractC0208af DownsampleStrategy downsampleStrategy, @AbstractC0208af Transformation<Bitmap> transformation) {
        if (this.isAutoCloneEnabled) {
            return clone().transform(downsampleStrategy, transformation);
        }
        downsample(downsampleStrategy);
        return transform(transformation);
    }

    @AbstractC0208af
    private RequestOptions scaleOnlyTransform(@AbstractC0208af DownsampleStrategy downsampleStrategy, @AbstractC0208af Transformation<Bitmap> transformation) {
        return scaleOnlyTransform(downsampleStrategy, transformation, true);
    }

    @AbstractC0208af
    private RequestOptions optionalScaleOnlyTransform(@AbstractC0208af DownsampleStrategy downsampleStrategy, @AbstractC0208af Transformation<Bitmap> transformation) {
        return scaleOnlyTransform(downsampleStrategy, transformation, false);
    }

    @AbstractC0208af
    private RequestOptions scaleOnlyTransform(@AbstractC0208af DownsampleStrategy downsampleStrategy, @AbstractC0208af Transformation<Bitmap> transformation, boolean z) {
        RequestOptions transform = z ? transform(downsampleStrategy, transformation) : optionalTransform(downsampleStrategy, transformation);
        transform.isScaleOnlyOrNoTransform = true;
        return transform;
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions transform(@AbstractC0208af Transformation<Bitmap> transformation) {
        return transform(transformation, true);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions transforms(@AbstractC0208af Transformation<Bitmap>... transformationArr) {
        return transform((Transformation<Bitmap>) new MultiTransformation(transformationArr), true);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions optionalTransform(@AbstractC0208af Transformation<Bitmap> transformation) {
        return transform(transformation, false);
    }

    @AbstractC0208af
    private RequestOptions transform(@AbstractC0208af Transformation<Bitmap> transformation, boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().transform(transformation, z);
        }
        DrawableTransformation drawableTransformation = new DrawableTransformation(transformation, z);
        transform(Bitmap.class, transformation, z);
        transform(Drawable.class, drawableTransformation, z);
        transform(BitmapDrawable.class, drawableTransformation.asBitmapDrawable(), z);
        transform(GifDrawable.class, new GifDrawableTransformation(transformation), z);
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public <T> RequestOptions optionalTransform(@AbstractC0208af Class<T> cls, @AbstractC0208af Transformation<T> transformation) {
        return transform(cls, transformation, false);
    }

    @AbstractC0208af
    private <T> RequestOptions transform(@AbstractC0208af Class<T> cls, @AbstractC0208af Transformation<T> transformation, boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().transform(cls, transformation, z);
        }
        Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(transformation);
        this.transformations.put(cls, transformation);
        this.fields |= 2048;
        this.isTransformationAllowed = true;
        this.fields |= 65536;
        this.isScaleOnlyOrNoTransform = false;
        if (z) {
            this.fields |= 131072;
            this.isTransformationRequired = true;
        }
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public <T> RequestOptions transform(@AbstractC0208af Class<T> cls, @AbstractC0208af Transformation<T> transformation) {
        return transform(cls, transformation, true);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions dontTransform() {
        if (this.isAutoCloneEnabled) {
            return clone().dontTransform();
        }
        this.transformations.clear();
        this.fields &= -2049;
        this.isTransformationRequired = false;
        this.fields &= -131073;
        this.isTransformationAllowed = false;
        this.fields |= 65536;
        this.isScaleOnlyOrNoTransform = true;
        return selfOrThrowIfLocked();
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions dontAnimate() {
        return set(GifOptions.DISABLE_ANIMATION, true);
    }

    @AbstractC0208af
    @AbstractC0236j
    public RequestOptions apply(@AbstractC0208af RequestOptions requestOptions) {
        if (this.isAutoCloneEnabled) {
            return clone().apply(requestOptions);
        }
        if (isSet(requestOptions.fields, 2)) {
            this.sizeMultiplier = requestOptions.sizeMultiplier;
        }
        if (isSet(requestOptions.fields, 262144)) {
            this.useUnlimitedSourceGeneratorsPool = requestOptions.useUnlimitedSourceGeneratorsPool;
        }
        if (isSet(requestOptions.fields, 1048576)) {
            this.useAnimationPool = requestOptions.useAnimationPool;
        }
        if (isSet(requestOptions.fields, 4)) {
            this.diskCacheStrategy = requestOptions.diskCacheStrategy;
        }
        if (isSet(requestOptions.fields, 8)) {
            this.priority = requestOptions.priority;
        }
        if (isSet(requestOptions.fields, 16)) {
            this.errorPlaceholder = requestOptions.errorPlaceholder;
            this.errorId = 0;
            this.fields &= -33;
        }
        if (isSet(requestOptions.fields, 32)) {
            this.errorId = requestOptions.errorId;
            this.errorPlaceholder = null;
            this.fields &= -17;
        }
        if (isSet(requestOptions.fields, 64)) {
            this.placeholderDrawable = requestOptions.placeholderDrawable;
            this.placeholderId = 0;
            this.fields &= -129;
        }
        if (isSet(requestOptions.fields, 128)) {
            this.placeholderId = requestOptions.placeholderId;
            this.placeholderDrawable = null;
            this.fields &= -65;
        }
        if (isSet(requestOptions.fields, 256)) {
            this.isCacheable = requestOptions.isCacheable;
        }
        if (isSet(requestOptions.fields, 512)) {
            this.overrideWidth = requestOptions.overrideWidth;
            this.overrideHeight = requestOptions.overrideHeight;
        }
        if (isSet(requestOptions.fields, 1024)) {
            this.signature = requestOptions.signature;
        }
        if (isSet(requestOptions.fields, 4096)) {
            this.resourceClass = requestOptions.resourceClass;
        }
        if (isSet(requestOptions.fields, 8192)) {
            this.fallbackDrawable = requestOptions.fallbackDrawable;
            this.fallbackId = 0;
            this.fields &= -16385;
        }
        if (isSet(requestOptions.fields, 16384)) {
            this.fallbackId = requestOptions.fallbackId;
            this.fallbackDrawable = null;
            this.fields &= -8193;
        }
        if (isSet(requestOptions.fields, 32768)) {
            this.theme = requestOptions.theme;
        }
        if (isSet(requestOptions.fields, 65536)) {
            this.isTransformationAllowed = requestOptions.isTransformationAllowed;
        }
        if (isSet(requestOptions.fields, 131072)) {
            this.isTransformationRequired = requestOptions.isTransformationRequired;
        }
        if (isSet(requestOptions.fields, 2048)) {
            this.transformations.putAll(requestOptions.transformations);
            this.isScaleOnlyOrNoTransform = requestOptions.isScaleOnlyOrNoTransform;
        }
        if (isSet(requestOptions.fields, 524288)) {
            this.onlyRetrieveFromCache = requestOptions.onlyRetrieveFromCache;
        }
        if (!this.isTransformationAllowed) {
            this.transformations.clear();
            this.fields &= -2049;
            this.isTransformationRequired = false;
            this.fields &= -131073;
            this.isScaleOnlyOrNoTransform = true;
        }
        this.fields |= requestOptions.fields;
        this.options.putAll(requestOptions.options);
        return selfOrThrowIfLocked();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RequestOptions)) {
            return false;
        }
        RequestOptions requestOptions = (RequestOptions) obj;
        return Float.compare(requestOptions.sizeMultiplier, this.sizeMultiplier) == 0 && this.errorId == requestOptions.errorId && Util.bothNullOrEqual(this.errorPlaceholder, requestOptions.errorPlaceholder) && this.placeholderId == requestOptions.placeholderId && Util.bothNullOrEqual(this.placeholderDrawable, requestOptions.placeholderDrawable) && this.fallbackId == requestOptions.fallbackId && Util.bothNullOrEqual(this.fallbackDrawable, requestOptions.fallbackDrawable) && this.isCacheable == requestOptions.isCacheable && this.overrideHeight == requestOptions.overrideHeight && this.overrideWidth == requestOptions.overrideWidth && this.isTransformationRequired == requestOptions.isTransformationRequired && this.isTransformationAllowed == requestOptions.isTransformationAllowed && this.useUnlimitedSourceGeneratorsPool == requestOptions.useUnlimitedSourceGeneratorsPool && this.onlyRetrieveFromCache == requestOptions.onlyRetrieveFromCache && this.diskCacheStrategy.equals(requestOptions.diskCacheStrategy) && this.priority == requestOptions.priority && this.options.equals(requestOptions.options) && this.transformations.equals(requestOptions.transformations) && this.resourceClass.equals(requestOptions.resourceClass) && Util.bothNullOrEqual(this.signature, requestOptions.signature) && Util.bothNullOrEqual(this.theme, requestOptions.theme);
    }

    public int hashCode() {
        return Util.hashCode(this.theme, Util.hashCode(this.signature, Util.hashCode(this.resourceClass, Util.hashCode(this.transformations, Util.hashCode(this.options, Util.hashCode(this.priority, Util.hashCode(this.diskCacheStrategy, Util.hashCode(this.onlyRetrieveFromCache, Util.hashCode(this.useUnlimitedSourceGeneratorsPool, Util.hashCode(this.isTransformationAllowed, Util.hashCode(this.isTransformationRequired, Util.hashCode(this.overrideWidth, Util.hashCode(this.overrideHeight, Util.hashCode(this.isCacheable, Util.hashCode(this.fallbackDrawable, Util.hashCode(this.fallbackId, Util.hashCode(this.placeholderDrawable, Util.hashCode(this.placeholderId, Util.hashCode(this.errorPlaceholder, Util.hashCode(this.errorId, Util.hashCode(this.sizeMultiplier)))))))))))))))))))));
    }

    @AbstractC0208af
    public RequestOptions lock() {
        this.isLocked = true;
        return this;
    }

    @AbstractC0208af
    public RequestOptions autoClone() {
        if (!this.isLocked || this.isAutoCloneEnabled) {
            this.isAutoCloneEnabled = true;
            return lock();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    @AbstractC0208af
    private RequestOptions selfOrThrowIfLocked() {
        if (!this.isLocked) {
            return this;
        }
        throw new IllegalStateException("You cannot modify locked RequestOptions, consider clone()");
    }

    protected boolean isAutoCloneEnabled() {
        return this.isAutoCloneEnabled;
    }

    public final boolean isDiskCacheStrategySet() {
        return isSet(4);
    }

    public final boolean isSkipMemoryCacheSet() {
        return isSet(256);
    }

    @AbstractC0208af
    public final Map<Class<?>, Transformation<?>> getTransformations() {
        return this.transformations;
    }

    public final boolean isTransformationRequired() {
        return this.isTransformationRequired;
    }

    @AbstractC0208af
    public final Options getOptions() {
        return this.options;
    }

    @AbstractC0208af
    public final Class<?> getResourceClass() {
        return this.resourceClass;
    }

    @AbstractC0208af
    public final DiskCacheStrategy getDiskCacheStrategy() {
        return this.diskCacheStrategy;
    }

    @AbstractC0209ag
    public final Drawable getErrorPlaceholder() {
        return this.errorPlaceholder;
    }

    public final int getErrorId() {
        return this.errorId;
    }

    public final int getPlaceholderId() {
        return this.placeholderId;
    }

    @AbstractC0209ag
    public final Drawable getPlaceholderDrawable() {
        return this.placeholderDrawable;
    }

    public final int getFallbackId() {
        return this.fallbackId;
    }

    @AbstractC0209ag
    public final Drawable getFallbackDrawable() {
        return this.fallbackDrawable;
    }

    @AbstractC0209ag
    public final Resources.Theme getTheme() {
        return this.theme;
    }

    public final boolean isMemoryCacheable() {
        return this.isCacheable;
    }

    @AbstractC0208af
    public final Key getSignature() {
        return this.signature;
    }

    public final boolean isPrioritySet() {
        return isSet(8);
    }

    @AbstractC0208af
    public final Priority getPriority() {
        return this.priority;
    }

    public final int getOverrideWidth() {
        return this.overrideWidth;
    }

    public final boolean isValidOverride() {
        return Util.isValidDimensions(this.overrideWidth, this.overrideHeight);
    }

    public final int getOverrideHeight() {
        return this.overrideHeight;
    }

    public final float getSizeMultiplier() {
        return this.sizeMultiplier;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isScaleOnlyOrNoTransform() {
        return this.isScaleOnlyOrNoTransform;
    }

    private boolean isSet(int i) {
        return isSet(this.fields, i);
    }

    public final boolean getUseUnlimitedSourceGeneratorsPool() {
        return this.useUnlimitedSourceGeneratorsPool;
    }

    public final boolean getUseAnimationPool() {
        return this.useAnimationPool;
    }

    public final boolean getOnlyRetrieveFromCache() {
        return this.onlyRetrieveFromCache;
    }
}
