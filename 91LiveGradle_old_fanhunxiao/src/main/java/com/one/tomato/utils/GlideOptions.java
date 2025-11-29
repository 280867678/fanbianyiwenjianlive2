package com.one.tomato.utils;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.CheckResult;
import android.support.annotation.DrawableRes;
import android.support.annotation.FloatRange;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;

public final class GlideOptions extends RequestOptions implements Cloneable {
    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions sizeMultiplier(@FloatRange(from = 0.0d, mo94to = 1.0d) float f) {
        return (GlideOptions) super.sizeMultiplier(f);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions useUnlimitedSourceGeneratorsPool(boolean z) {
        return (GlideOptions) super.useUnlimitedSourceGeneratorsPool(z);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions useAnimationPool(boolean z) {
        return (GlideOptions) super.useAnimationPool(z);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions onlyRetrieveFromCache(boolean z) {
        return (GlideOptions) super.onlyRetrieveFromCache(z);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions diskCacheStrategy(@NonNull DiskCacheStrategy diskCacheStrategy) {
        return (GlideOptions) super.diskCacheStrategy(diskCacheStrategy);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions priority(@NonNull Priority priority) {
        return (GlideOptions) super.priority(priority);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions placeholder(@Nullable Drawable drawable) {
        return (GlideOptions) super.placeholder(drawable);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions placeholder(@DrawableRes int i) {
        return (GlideOptions) super.placeholder(i);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions fallback(@Nullable Drawable drawable) {
        return (GlideOptions) super.fallback(drawable);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions fallback(@DrawableRes int i) {
        return (GlideOptions) super.fallback(i);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions error(@Nullable Drawable drawable) {
        return (GlideOptions) super.error(drawable);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions error(@DrawableRes int i) {
        return (GlideOptions) super.error(i);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions theme(@Nullable Resources.Theme theme) {
        return (GlideOptions) super.theme(theme);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions skipMemoryCache(boolean z) {
        return (GlideOptions) super.skipMemoryCache(z);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions override(int i, int i2) {
        return (GlideOptions) super.override(i, i2);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions override(int i) {
        return (GlideOptions) super.override(i);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions signature(@NonNull Key key) {
        return (GlideOptions) super.signature(key);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions, com.bumptech.glide.request.BaseRequestOptions, java.lang.Object
    @CheckResult
    public RequestOptions clone() {
        return (GlideOptions) super.clone();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public <Y> RequestOptions set(@NonNull Option<Y> option, @NonNull Y y) {
        return (GlideOptions) super.set((Option) option, (Object) y);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions decode(@NonNull Class<?> cls) {
        return (GlideOptions) super.decode(cls);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions encodeFormat(@NonNull Bitmap.CompressFormat compressFormat) {
        return (GlideOptions) super.encodeFormat(compressFormat);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions encodeQuality(@IntRange(from = 0, mo100to = 100) int i) {
        return (GlideOptions) super.encodeQuality(i);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions frame(@IntRange(from = 0) long j) {
        return (GlideOptions) super.frame(j);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions format(@NonNull DecodeFormat decodeFormat) {
        return (GlideOptions) super.format(decodeFormat);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions disallowHardwareConfig() {
        return (GlideOptions) super.disallowHardwareConfig();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions downsample(@NonNull DownsampleStrategy downsampleStrategy) {
        return (GlideOptions) super.downsample(downsampleStrategy);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions timeout(@IntRange(from = 0) int i) {
        return (GlideOptions) super.timeout(i);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions optionalCenterCrop() {
        return (GlideOptions) super.optionalCenterCrop();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions centerCrop() {
        return (GlideOptions) super.centerCrop();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions optionalFitCenter() {
        return (GlideOptions) super.optionalFitCenter();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions fitCenter() {
        return (GlideOptions) super.fitCenter();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions optionalCenterInside() {
        return (GlideOptions) super.optionalCenterInside();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions centerInside() {
        return (GlideOptions) super.centerInside();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions optionalCircleCrop() {
        return (GlideOptions) super.optionalCircleCrop();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions circleCrop() {
        return (GlideOptions) super.circleCrop();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions transform(@NonNull Transformation<Bitmap> transformation) {
        return (GlideOptions) super.transform(transformation);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @SafeVarargs
    @CheckResult
    public final RequestOptions transform(@NonNull Transformation<Bitmap>... transformationArr) {
        return (GlideOptions) super.transform(transformationArr);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @Deprecated
    @SafeVarargs
    @CheckResult
    public final RequestOptions transforms(@NonNull Transformation<Bitmap>... transformationArr) {
        return (GlideOptions) super.transforms(transformationArr);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions optionalTransform(@NonNull Transformation<Bitmap> transformation) {
        return (GlideOptions) super.optionalTransform(transformation);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public <Y> RequestOptions optionalTransform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (GlideOptions) super.optionalTransform((Class) cls, (Transformation) transformation);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public <Y> RequestOptions transform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (GlideOptions) super.transform((Class) cls, (Transformation) transformation);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions dontTransform() {
        return (GlideOptions) super.dontTransform();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions dontAnimate() {
        return (GlideOptions) super.dontAnimate();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    @NonNull
    public RequestOptions apply(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        return (GlideOptions) super.apply(baseRequestOptions);
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    public RequestOptions lock() {
        return (GlideOptions) super.lock();
    }

    /* Return type fixed from 'com.one.tomato.utils.GlideOptions' to match base method */
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    public RequestOptions autoClone() {
        return (GlideOptions) super.autoClone();
    }
}
