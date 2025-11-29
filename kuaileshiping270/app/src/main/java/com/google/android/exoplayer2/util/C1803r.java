package com.google.android.exoplayer2.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;

/* renamed from: com.google.android.exoplayer2.util.r */
/* loaded from: classes3.dex */
public final class C1803r extends RequestOptions implements Cloneable {
    @NonNull
    @CheckResult
    /* renamed from: OooO */
    public C1803r centerInside() {
        return (C1803r) super.centerInside();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0o */
    public C1803r apply(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        return (C1803r) super.apply(baseRequestOptions);
    }

    @NonNull
    /* renamed from: OooO0oO */
    public C1803r autoClone() {
        return (C1803r) super.autoClone();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0oo */
    public C1803r centerCrop() {
        return (C1803r) super.centerCrop();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOO0 */
    public C1803r circleCrop() {
        return (C1803r) super.circleCrop();
    }

    @CheckResult
    /* renamed from: OooOO0O */
    public C1803r clone2() {
        return (C1803r) super.clone();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOO0o */
    public C1803r decode(@NonNull Class<?> cls) {
        return (C1803r) super.decode(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOO */
    public C1803r diskCacheStrategy(@NonNull DiskCacheStrategy diskCacheStrategy) {
        return (C1803r) super.diskCacheStrategy(diskCacheStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOO0 */
    public C1803r disallowHardwareConfig() {
        return (C1803r) super.disallowHardwareConfig();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOOO */
    public C1803r dontAnimate() {
        return (C1803r) super.dontAnimate();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOOo */
    public C1803r dontTransform() {
        return (C1803r) super.dontTransform();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOo */
    public C1803r encodeFormat(@NonNull Bitmap.CompressFormat compressFormat) {
        return (C1803r) super.encodeFormat(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOo0 */
    public C1803r downsample(@NonNull DownsampleStrategy downsampleStrategy) {
        return (C1803r) super.downsample(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOoo */
    public C1803r encodeQuality(@IntRange(from = 0, m1100to = 100) int i) {
        return (C1803r) super.encodeQuality(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo */
    public C1803r fitCenter() {
        return (C1803r) super.fitCenter();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo0 */
    public C1803r error(@Nullable Drawable drawable) {
        return (C1803r) super.error(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo00 */
    public C1803r error(@DrawableRes int i) {
        return (C1803r) super.error(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo0O */
    public C1803r fallback(@DrawableRes int i) {
        return (C1803r) super.fallback(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo0o */
    public C1803r fallback(@Nullable Drawable drawable) {
        return (C1803r) super.fallback(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoO */
    public C1803r frame(@IntRange(from = 0) long j) {
        return (C1803r) super.frame(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoO0 */
    public C1803r format(@NonNull DecodeFormat decodeFormat) {
        return (C1803r) super.format(decodeFormat);
    }

    @NonNull
    /* renamed from: OooOoOO */
    public C1803r lock() {
        return (C1803r) super.lock();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoo */
    public C1803r optionalCenterCrop() {
        return (C1803r) super.optionalCenterCrop();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoo0 */
    public C1803r onlyRetrieveFromCache(boolean z) {
        return (C1803r) super.onlyRetrieveFromCache(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOooO */
    public C1803r optionalCenterInside() {
        return (C1803r) super.optionalCenterInside();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOooo */
    public C1803r optionalCircleCrop() {
        return (C1803r) super.optionalCircleCrop();
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo */
    public C1803r sizeMultiplier(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        return (C1803r) super.sizeMultiplier(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0 */
    public C1803r override(int i) {
        return (C1803r) super.override(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo000 */
    public C1803r optionalFitCenter() {
        return (C1803r) super.optionalFitCenter();
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo00O */
    public C1803r optionalTransform(@NonNull Transformation<Bitmap> transformation) {
        return (C1803r) super.optionalTransform(transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo00o */
    public <Y> C1803r optionalTransform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (C1803r) super.optionalTransform(cls, transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0O0 */
    public C1803r override(int i, int i2) {
        return (C1803r) super.override(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0OO */
    public C1803r placeholder(@DrawableRes int i) {
        return (C1803r) super.placeholder(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0o */
    public C1803r priority(@NonNull Priority priority) {
        return (C1803r) super.priority(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0o0 */
    public C1803r placeholder(@Nullable Drawable drawable) {
        return (C1803r) super.placeholder(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0oO */
    public <Y> C1803r set(@NonNull Option<Y> option, @NonNull Y y) {
        return (C1803r) super.set(option, y);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0oo */
    public C1803r signature(@NonNull Key key) {
        return (C1803r) super.signature(key);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO */
    public C1803r transform(@NonNull Transformation<Bitmap> transformation) {
        return (C1803r) super.transform(transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO0 */
    public C1803r theme(@Nullable Resources.Theme theme) {
        return (C1803r) super.theme(theme);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO00 */
    public C1803r skipMemoryCache(boolean z) {
        return (C1803r) super.skipMemoryCache(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO0O */
    public C1803r timeout(@IntRange(from = 0) int i) {
        return (C1803r) super.timeout(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOO0 */
    public <Y> C1803r transform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (C1803r) super.transform(cls, transformation);
    }

    @NonNull
    @Deprecated
    @SafeVarargs
    @CheckResult
    /* renamed from: OoooOOO */
    public final C1803r transforms(@NonNull Transformation<Bitmap>... transformationArr) {
        return (C1803r) super.transforms(transformationArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOOo */
    public C1803r useAnimationPool(boolean z) {
        return (C1803r) super.useAnimationPool(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOo0 */
    public C1803r useUnlimitedSourceGeneratorsPool(boolean z) {
        return (C1803r) super.useUnlimitedSourceGeneratorsPool(z);
    }

    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: o000oOoO */
    public final C1803r transform(@NonNull Transformation<Bitmap>... transformationArr) {
        return (C1803r) super.transform(transformationArr);
    }
}
