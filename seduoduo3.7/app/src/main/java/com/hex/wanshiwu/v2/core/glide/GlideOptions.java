package com.hex.wanshiwu.v2.core.glide;

import android.graphics.Bitmap;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;

/* renamed from: com.hex.wanshiwu.v2.core.glide.GlideOptions */
/* loaded from: classes2.dex */
public final class GlideOptions extends RequestOptions implements Cloneable {
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    /* renamed from: J  reason: avoid collision after fix types in other method */
    public RequestOptions mo14625J() {
        super.mo14625J();
        return this;
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: K  reason: avoid collision after fix types in other method */
    public RequestOptions mo14624K() {
        return (GlideOptions) super.mo14624K();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: L  reason: avoid collision after fix types in other method */
    public RequestOptions mo14623L() {
        return (GlideOptions) super.mo14623L();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: M  reason: avoid collision after fix types in other method */
    public RequestOptions mo14622M() {
        return (GlideOptions) super.mo14622M();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public RequestOptions mo14627c() {
        return (GlideOptions) super.mo14627c();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: d  reason: avoid collision after fix types in other method */
    public RequestOptions mo14626d() {
        return (GlideOptions) super.mo14626d();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    public RequestOptions clone() {
        return (GlideOptions) super.clone();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public RequestOptions mo14606b(boolean z) {
        return (GlideOptions) super.mo14606b(z);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public RequestOptions mo14608b(@DrawableRes int i) {
        return (GlideOptions) super.mo14608b(i);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public RequestOptions mo14607b(int i, int i2) {
        return (GlideOptions) super.mo14607b(i, i2);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14621a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (GlideOptions) super.mo14621a(f);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14616a(@NonNull DiskCacheStrategy diskCacheStrategy) {
        return (GlideOptions) super.mo14616a(diskCacheStrategy);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14620a(@NonNull Priority priority) {
        return (GlideOptions) super.mo14620a(priority);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14609a(boolean z) {
        return (GlideOptions) super.mo14609a(z);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14619a(@NonNull Key key) {
        return (GlideOptions) super.mo14619a(key);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public <Y> RequestOptions mo14618a(@NonNull Option<Y> option, @NonNull Y y) {
        return (GlideOptions) super.mo14618a((Option<Option<Y>>) option, (Option<Y>) y);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14612a(@NonNull Class<?> cls) {
        return (GlideOptions) super.mo14612a(cls);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14615a(@NonNull DownsampleStrategy downsampleStrategy) {
        return (GlideOptions) super.mo14615a(downsampleStrategy);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14617a(@NonNull Transformation<Bitmap> transformation) {
        return (GlideOptions) super.mo14617a(transformation);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14614a(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        return (GlideOptions) super.mo14614a(baseRequestOptions);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public RequestOptions mo14628a() {
        return (GlideOptions) super.mo14628a();
    }
}
