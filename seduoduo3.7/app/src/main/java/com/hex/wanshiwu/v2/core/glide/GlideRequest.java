package com.hex.wanshiwu.v2.core.glide;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;

/* renamed from: com.hex.wanshiwu.v2.core.glide.GlideRequest */
/* loaded from: classes2.dex */
public class GlideRequest<TranscodeType> extends RequestBuilder<TranscodeType> implements Cloneable {
    public GlideRequest(@NonNull Glide glide, @NonNull RequestManager requestManager, @NonNull Class<TranscodeType> cls, @NonNull Context context) {
        super(glide, requestManager, cls, context);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    /* renamed from: J */
    public GlideRequest<TranscodeType> mo14625J() {
        super.mo14625J();
        return this;
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: K */
    public GlideRequest<TranscodeType> mo14624K() {
        return (GlideRequest) super.mo14624K();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: L */
    public GlideRequest<TranscodeType> mo14623L() {
        return (GlideRequest) super.mo14623L();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: M */
    public GlideRequest<TranscodeType> mo14622M() {
        return (GlideRequest) super.mo14622M();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo14606b(boolean z) {
        return (GlideRequest) super.mo14606b(z);
    }

    @Override // com.bumptech.glide.RequestBuilder, com.bumptech.glide.request.BaseRequestOptions
    @CheckResult
    public GlideRequest<TranscodeType> clone() {
        return (GlideRequest) super.clone();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo14608b(@DrawableRes int i) {
        return (GlideRequest) super.mo14608b(i);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo14607b(int i, int i2) {
        return (GlideRequest) super.mo14607b(i, i2);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14621a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (GlideRequest) super.mo14621a(f);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14616a(@NonNull DiskCacheStrategy diskCacheStrategy) {
        return (GlideRequest) super.mo14616a(diskCacheStrategy);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14620a(@NonNull Priority priority) {
        return (GlideRequest) super.mo14620a(priority);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14609a(boolean z) {
        return (GlideRequest) super.mo14609a(z);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14619a(@NonNull Key key) {
        return (GlideRequest) super.mo14619a(key);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public <Y> GlideRequest<TranscodeType> mo14618a(@NonNull Option<Y> option, @NonNull Y y) {
        return (GlideRequest) super.mo14618a((Option<Option<Y>>) option, (Option<Y>) y);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14612a(@NonNull Class<?> cls) {
        return (GlideRequest) super.mo14612a(cls);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14615a(@NonNull DownsampleStrategy downsampleStrategy) {
        return (GlideRequest) super.mo14615a(downsampleStrategy);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14617a(@NonNull Transformation<Bitmap> transformation) {
        return (GlideRequest) super.mo14617a(transformation);
    }

    @Override // com.bumptech.glide.RequestBuilder, com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14614a(@NonNull BaseRequestOptions<?> baseRequestOptions) {
        return (GlideRequest) super.mo14614a(baseRequestOptions);
    }

    @Override // com.bumptech.glide.RequestBuilder
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14613a(@Nullable RequestListener<TranscodeType> requestListener) {
        return (GlideRequest) super.mo14613a((RequestListener) requestListener);
    }

    @Override // com.bumptech.glide.RequestBuilder
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14611a(@Nullable Object obj) {
        return (GlideRequest) super.mo14611a(obj);
    }

    @Override // com.bumptech.glide.RequestBuilder
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<TranscodeType> mo14610a(@Nullable String str) {
        return (GlideRequest) super.mo14610a(str);
    }
}
