package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import java.io.File;
import java.net.URL;

/* renamed from: com.google.android.exoplayer2.util.s */
/* loaded from: classes3.dex */
public class C1839s<TranscodeType> extends RequestBuilder<TranscodeType> implements Cloneable {
    public C1839s(@NonNull Class<TranscodeType> cls, @NonNull RequestBuilder<?> requestBuilder) {
        super(cls, requestBuilder);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO */
    public C1839s<TranscodeType> centerInside() {
        return (C1839s) super.centerInside();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0o */
    public C1839s<TranscodeType> addListener(@Nullable RequestListener<TranscodeType> requestListener) {
        return (C1839s) super.addListener(requestListener);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0oO */
    public C1839s<TranscodeType> apply(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        return (C1839s) super.apply(baseRequestOptions);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0oo */
    public C1839s<TranscodeType> centerCrop() {
        return (C1839s) super.centerCrop();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOO0 */
    public C1839s<TranscodeType> circleCrop() {
        return (C1839s) super.circleCrop();
    }

    @CheckResult
    /* renamed from: OooOO0O */
    public C1839s<TranscodeType> clone() {
        return (C1839s) super.clone();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOO0o */
    public C1839s<TranscodeType> decode(@NonNull Class<?> cls) {
        return (C1839s) super.decode(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOO */
    public C1839s<TranscodeType> diskCacheStrategy(@NonNull DiskCacheStrategy diskCacheStrategy) {
        return (C1839s) super.diskCacheStrategy(diskCacheStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOO0 */
    public C1839s<TranscodeType> disallowHardwareConfig() {
        return (C1839s) super.disallowHardwareConfig();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOOO */
    public C1839s<TranscodeType> dontAnimate() {
        return (C1839s) super.dontAnimate();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOOo */
    public C1839s<TranscodeType> dontTransform() {
        return (C1839s) super.dontTransform();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOo */
    public C1839s<TranscodeType> encodeFormat(@NonNull Bitmap.CompressFormat compressFormat) {
        return (C1839s) super.encodeFormat(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOo0 */
    public C1839s<TranscodeType> downsample(@NonNull DownsampleStrategy downsampleStrategy) {
        return (C1839s) super.downsample(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOoo */
    public C1839s<TranscodeType> encodeQuality(@IntRange(from = 0, m1100to = 100) int i) {
        return (C1839s) super.encodeQuality(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo */
    public C1839s<TranscodeType> fallback(@Nullable Drawable drawable) {
        return (C1839s) super.fallback(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo0 */
    public C1839s<TranscodeType> error(@Nullable Drawable drawable) {
        return (C1839s) super.error(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo00 */
    public C1839s<TranscodeType> error(@DrawableRes int i) {
        return (C1839s) super.error(i);
    }

    @NonNull
    /* renamed from: OooOo0O */
    public C1839s<TranscodeType> error(@Nullable RequestBuilder<TranscodeType> requestBuilder) {
        return (C1839s) super.error(requestBuilder);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOo0o */
    public C1839s<TranscodeType> fallback(@DrawableRes int i) {
        return (C1839s) super.fallback(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoO */
    public C1839s<TranscodeType> format(@NonNull DecodeFormat decodeFormat) {
        return (C1839s) super.format(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoO0 */
    public C1839s<TranscodeType> fitCenter() {
        return (C1839s) super.fitCenter();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoOO */
    public C1839s<TranscodeType> frame(@IntRange(from = 0) long j) {
        return (C1839s) super.frame(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoo */
    public C1839s<TranscodeType> listener(@Nullable RequestListener<TranscodeType> requestListener) {
        return (C1839s) super.listener(requestListener);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOoo0 */
    public C1839s<File> getDownloadOnlyRequest() {
        return new C1839s(File.class, this).apply(RequestBuilder.DOWNLOAD_ONLY_OPTIONS);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOooO */
    public C1839s<TranscodeType> load(@Nullable Bitmap bitmap) {
        return (C1839s) super.load(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOooo */
    public C1839s<TranscodeType> load(@Nullable Drawable drawable) {
        return (C1839s) super.load(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo */
    public C1839s<TranscodeType> optionalCircleCrop() {
        return (C1839s) super.optionalCircleCrop();
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0 */
    public C1839s<TranscodeType> load(@Nullable Object obj) {
        return (C1839s) super.load(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo000 */
    public C1839s<TranscodeType> load(@Nullable Uri uri) {
        return (C1839s) super.load(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo00O */
    public C1839s<TranscodeType> load(@Nullable File file) {
        return (C1839s) super.load(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo00o */
    public C1839s<TranscodeType> load(@Nullable @DrawableRes @RawRes Integer num) {
        return (C1839s) super.load(num);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0O0 */
    public C1839s<TranscodeType> load(@Nullable String str) {
        return (C1839s) super.load(str);
    }

    @CheckResult
    @Deprecated
    /* renamed from: Oooo0OO */
    public C1839s<TranscodeType> load(@Nullable URL url) {
        return (C1839s) super.load(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0o */
    public C1839s<TranscodeType> onlyRetrieveFromCache(boolean z) {
        return (C1839s) super.onlyRetrieveFromCache(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0o0 */
    public C1839s<TranscodeType> load(@Nullable byte[] bArr) {
        return (C1839s) super.load(bArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0oO */
    public C1839s<TranscodeType> optionalCenterCrop() {
        return (C1839s) super.optionalCenterCrop();
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooo0oo */
    public C1839s<TranscodeType> optionalCenterInside() {
        return (C1839s) super.optionalCenterInside();
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO */
    public C1839s<TranscodeType> override(int i) {
        return (C1839s) super.override(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO0 */
    public C1839s<TranscodeType> optionalTransform(@NonNull Transformation<Bitmap> transformation) {
        return (C1839s) super.optionalTransform(transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO00 */
    public C1839s<TranscodeType> optionalFitCenter() {
        return (C1839s) super.optionalFitCenter();
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooO0O */
    public <Y> C1839s<TranscodeType> optionalTransform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (C1839s) super.optionalTransform(cls, transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOO0 */
    public C1839s<TranscodeType> override(int i, int i2) {
        return (C1839s) super.override(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOOO */
    public C1839s<TranscodeType> placeholder(@Nullable Drawable drawable) {
        return (C1839s) super.placeholder(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOOo */
    public C1839s<TranscodeType> priority(@NonNull Priority priority) {
        return (C1839s) super.priority(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOo0 */
    public <Y> C1839s<TranscodeType> set(@NonNull Option<Y> option, @NonNull Y y) {
        return (C1839s) super.set(option, y);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOoO */
    public C1839s<TranscodeType> signature(@NonNull Key key) {
        return (C1839s) super.signature(key);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooOoo */
    public C1839s<TranscodeType> sizeMultiplier(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        return (C1839s) super.sizeMultiplier(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: Ooooo00 */
    public C1839s<TranscodeType> skipMemoryCache(boolean z) {
        return (C1839s) super.skipMemoryCache(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: Ooooo0o */
    public C1839s<TranscodeType> theme(@Nullable Resources.Theme theme) {
        return (C1839s) super.theme(theme);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooooO0 */
    public C1839s<TranscodeType> thumbnail(float f) {
        return (C1839s) super.thumbnail(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooooOO */
    public C1839s<TranscodeType> thumbnail(@Nullable RequestBuilder<TranscodeType> requestBuilder) {
        return (C1839s) super.thumbnail(requestBuilder);
    }

    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: OooooOo */
    public final C1839s<TranscodeType> thumbnail(@Nullable RequestBuilder<TranscodeType>... requestBuilderArr) {
        return (C1839s) super.thumbnail(requestBuilderArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooooo */
    public C1839s<TranscodeType> transform(@NonNull Transformation<Bitmap> transformation) {
        return (C1839s) super.transform(transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: Oooooo0 */
    public C1839s<TranscodeType> timeout(@IntRange(from = 0) int i) {
        return (C1839s) super.timeout(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: OoooooO */
    public <Y> C1839s<TranscodeType> transform(@NonNull Class<Y> cls, @NonNull Transformation<Y> transformation) {
        return (C1839s) super.transform(cls, transformation);
    }

    @NonNull
    @CheckResult
    /* renamed from: Ooooooo */
    public C1839s<TranscodeType> transform(@NonNull Transformation<Bitmap>... transformationArr) {
        return (C1839s) super.transform(transformationArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: o000oOoO */
    public C1839s<TranscodeType> placeholder(@DrawableRes int i) {
        return (C1839s) super.placeholder(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: o00O0O */
    public C1839s<TranscodeType> useAnimationPool(boolean z) {
        return (C1839s) super.useAnimationPool(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: o00Oo0 */
    public C1839s<TranscodeType> useUnlimitedSourceGeneratorsPool(boolean z) {
        return (C1839s) super.useUnlimitedSourceGeneratorsPool(z);
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: o0OoOo0 */
    public C1839s<TranscodeType> transforms(@NonNull Transformation<Bitmap>... transformationArr) {
        return (C1839s) super.transforms(transformationArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: ooOO */
    public C1839s<TranscodeType> transition(@NonNull TransitionOptions<?, ? super TranscodeType> transitionOptions) {
        return (C1839s) super.transition(transitionOptions);
    }

    public C1839s(@NonNull Glide glide, @NonNull RequestManager requestManager, @NonNull Class<TranscodeType> cls, @NonNull Context context) {
        super(glide, requestManager, cls, context);
    }
}
