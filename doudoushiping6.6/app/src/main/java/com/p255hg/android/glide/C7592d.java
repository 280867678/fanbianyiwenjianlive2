package com.p255hg.android.glide;

import android.content.res.Resources;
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
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;

/* renamed from: com.hg.android.glide.d */
/* loaded from: classes4.dex */
public final class C7592d extends RequestOptions implements Cloneable {

    /* renamed from: a */
    private static C7592d f25347a;

    /* renamed from: b */
    private static C7592d f25348b;

    /* renamed from: c */
    private static C7592d f25349c;

    /* renamed from: d */
    private static C7592d f25350d;

    /* renamed from: e */
    private static C7592d f25351e;

    /* renamed from: f */
    private static C7592d f25352f;

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @AbstractC0208af
    @AbstractC0236j
    public /* synthetic */ RequestOptions set(@AbstractC0208af Option option, @AbstractC0208af Object obj) {
        return m44488b((Option<Option>) option, (Option) obj);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @AbstractC0208af
    @AbstractC0236j
    public /* synthetic */ RequestOptions transform(@AbstractC0208af Transformation transformation) {
        return m44487b((Transformation<Bitmap>) transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44517a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return new C7592d().sizeMultiplier(f);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44505a(@AbstractC0208af DiskCacheStrategy diskCacheStrategy) {
        return new C7592d().diskCacheStrategy(diskCacheStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44510a(@AbstractC0208af Priority priority) {
        return new C7592d().priority(priority);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44511a(@AbstractC0209ag Drawable drawable) {
        return new C7592d().placeholder(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44516a(@AbstractC0242p int i) {
        return new C7592d().placeholder(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static C7592d m44492b(@AbstractC0209ag Drawable drawable) {
        return new C7592d().error(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static C7592d m44496b(@AbstractC0242p int i) {
        return new C7592d().error(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44500a(boolean z) {
        return new C7592d().skipMemoryCache(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44515a(@AbstractC0250x(m72204a = 0) int i, @AbstractC0250x(m72204a = 0) int i2) {
        return new C7592d().override(i, i2);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static C7592d m44479c(@AbstractC0250x(m72204a = 0) int i) {
        return new C7592d().override(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44508a(@AbstractC0208af Key key) {
        return new C7592d().signature(key);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44518a() {
        if (f25347a == null) {
            f25347a = new C7592d().fitCenter().autoClone();
        }
        return f25347a;
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static C7592d m44498b() {
        if (f25348b == null) {
            f25348b = new C7592d().centerInside().autoClone();
        }
        return f25348b;
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static C7592d m44480c() {
        if (f25349c == null) {
            f25349c = new C7592d().centerCrop().autoClone();
        }
        return f25349c;
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static C7592d m44475d() {
        if (f25350d == null) {
            f25350d = new C7592d().circleCrop().autoClone();
        }
        return f25350d;
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44506a(@AbstractC0208af Transformation<Bitmap> transformation) {
        return new C7592d().m44487b(transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public static C7592d m44471e() {
        if (f25351e == null) {
            f25351e = new C7592d().dontTransform().autoClone();
        }
        return f25351e;
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static <T> C7592d m44507a(@AbstractC0208af Option<T> option, @AbstractC0208af T t) {
        return new C7592d().m44488b((Option<Option<T>>) option, (Option<T>) t);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44502a(@AbstractC0208af Class<?> cls) {
        return new C7592d().decode(cls);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44509a(@AbstractC0208af DecodeFormat decodeFormat) {
        return new C7592d().format(decodeFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44514a(@AbstractC0250x(m72204a = 0) long j) {
        return new C7592d().frame(j);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44504a(@AbstractC0208af DownsampleStrategy downsampleStrategy) {
        return new C7592d().downsample(downsampleStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static C7592d m44474d(@AbstractC0250x(m72204a = 0) int i) {
        return new C7592d().timeout(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public static C7592d m44470e(@AbstractC0250x(m72204a = 0, m72203b = 100) int i) {
        return new C7592d().encodeQuality(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static C7592d m44512a(@AbstractC0208af Bitmap.CompressFormat compressFormat) {
        return new C7592d().encodeFormat(compressFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public static C7592d m44467f() {
        if (f25352f == null) {
            f25352f = new C7592d().dontAnimate().autoClone();
        }
        return f25352f;
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d sizeMultiplier(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return (C7592d) super.sizeMultiplier(f);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d useUnlimitedSourceGeneratorsPool(boolean z) {
        return (C7592d) super.useUnlimitedSourceGeneratorsPool(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7592d useAnimationPool(boolean z) {
        return (C7592d) super.useAnimationPool(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public C7592d onlyRetrieveFromCache(boolean z) {
        return (C7592d) super.onlyRetrieveFromCache(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d diskCacheStrategy(@AbstractC0208af DiskCacheStrategy diskCacheStrategy) {
        return (C7592d) super.diskCacheStrategy(diskCacheStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d priority(@AbstractC0208af Priority priority) {
        return (C7592d) super.priority(priority);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7592d placeholder(@AbstractC0209ag Drawable drawable) {
        return (C7592d) super.placeholder(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public C7592d placeholder(@AbstractC0242p int i) {
        return (C7592d) super.placeholder(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public C7592d fallback(@AbstractC0209ag Drawable drawable) {
        return (C7592d) super.fallback(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: g */
    public C7592d fallback(@AbstractC0242p int i) {
        return (C7592d) super.fallback(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public C7592d error(@AbstractC0209ag Drawable drawable) {
        return (C7592d) super.error(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: h */
    public C7592d error(@AbstractC0242p int i) {
        return (C7592d) super.error(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7592d theme(@AbstractC0209ag Resources.Theme theme) {
        return (C7592d) super.theme(theme);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public C7592d skipMemoryCache(boolean z) {
        return (C7592d) super.skipMemoryCache(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d override(int i, int i2) {
        return (C7592d) super.override(i, i2);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: i */
    public C7592d override(int i) {
        return (C7592d) super.override(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d signature(@AbstractC0208af Key key) {
        return (C7592d) super.signature(key);
    }

    @AbstractC0236j
    /* renamed from: g */
    public C7592d clone2() {
        return (C7592d) super.clone();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public <Y> C7592d m44488b(@AbstractC0208af Option<Y> option, @AbstractC0208af Y y) {
        return (C7592d) super.set(option, y);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d decode(@AbstractC0208af Class<?> cls) {
        return (C7592d) super.decode(cls);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d encodeFormat(@AbstractC0208af Bitmap.CompressFormat compressFormat) {
        return (C7592d) super.encodeFormat(compressFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: j */
    public C7592d encodeQuality(@AbstractC0250x(m72204a = 0, m72203b = 100) int i) {
        return (C7592d) super.encodeQuality(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d frame(@AbstractC0250x(m72204a = 0) long j) {
        return (C7592d) super.frame(j);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d format(@AbstractC0208af DecodeFormat decodeFormat) {
        return (C7592d) super.format(decodeFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: h */
    public C7592d disallowHardwareConfig() {
        return (C7592d) super.disallowHardwareConfig();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d downsample(@AbstractC0208af DownsampleStrategy downsampleStrategy) {
        return (C7592d) super.downsample(downsampleStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: k */
    public C7592d timeout(@AbstractC0250x(m72204a = 0) int i) {
        return (C7592d) super.timeout(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: i */
    public C7592d optionalCenterCrop() {
        return (C7592d) super.optionalCenterCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: j */
    public C7592d centerCrop() {
        return (C7592d) super.centerCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: k */
    public C7592d optionalFitCenter() {
        return (C7592d) super.optionalFitCenter();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: l */
    public C7592d fitCenter() {
        return (C7592d) super.fitCenter();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: m */
    public C7592d optionalCenterInside() {
        return (C7592d) super.optionalCenterInside();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: n */
    public C7592d centerInside() {
        return (C7592d) super.centerInside();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: o */
    public C7592d optionalCircleCrop() {
        return (C7592d) super.optionalCircleCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: p */
    public C7592d circleCrop() {
        return (C7592d) super.circleCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7592d m44487b(@AbstractC0208af Transformation<Bitmap> transformation) {
        return (C7592d) super.transform(transformation);
    }

    @SafeVarargs
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public final C7592d transform(@AbstractC0208af Transformation<Bitmap>... transformationArr) {
        return (C7592d) super.transform(transformationArr);
    }

    @AbstractC0208af
    @Deprecated
    @SafeVarargs
    @AbstractC0236j
    /* renamed from: b */
    public final C7592d transforms(@AbstractC0208af Transformation<Bitmap>... transformationArr) {
        return (C7592d) super.transforms(transformationArr);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7592d optionalTransform(@AbstractC0208af Transformation<Bitmap> transformation) {
        return (C7592d) super.optionalTransform(transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public <Y> C7592d optionalTransform(@AbstractC0208af Class<Y> cls, @AbstractC0208af Transformation<Y> transformation) {
        return (C7592d) super.optionalTransform(cls, transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public <Y> C7592d transform(@AbstractC0208af Class<Y> cls, @AbstractC0208af Transformation<Y> transformation) {
        return (C7592d) super.transform(cls, transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: q */
    public C7592d dontTransform() {
        return (C7592d) super.dontTransform();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: r */
    public C7592d dontAnimate() {
        return (C7592d) super.dontAnimate();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7592d apply(@AbstractC0208af BaseRequestOptions<?> baseRequestOptions) {
        return (C7592d) super.apply(baseRequestOptions);
    }

    @AbstractC0208af
    /* renamed from: s */
    public C7592d lock() {
        return (C7592d) super.lock();
    }

    @AbstractC0208af
    /* renamed from: t */
    public C7592d autoClone() {
        return (C7592d) super.autoClone();
    }
}
