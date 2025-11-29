package com.hex.wanshiwu.v2.core.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;

/* renamed from: com.hex.wanshiwu.v2.core.glide.GlideRequests */
/* loaded from: classes2.dex */
public class GlideRequests extends RequestManager {
    public GlideRequests(@NonNull Glide glide, @NonNull Lifecycle lifecycle, @NonNull RequestManagerTreeNode requestManagerTreeNode, @NonNull Context context) {
        super(glide, lifecycle, requestManagerTreeNode, context);
    }

    @Override // com.bumptech.glide.RequestManager
    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<Bitmap> mo14602d() {
        return (GlideRequest) super.mo14602d();
    }

    @Override // com.bumptech.glide.RequestManager
    @NonNull
    @CheckResult
    /* renamed from: e */
    public GlideRequest<Drawable> mo14601e() {
        return (GlideRequest) super.mo14601e();
    }

    @Override // com.bumptech.glide.RequestManager
    @NonNull
    @CheckResult
    /* renamed from: a */
    public <ResourceType> GlideRequest<ResourceType> mo14604a(@NonNull Class<ResourceType> cls) {
        return new GlideRequest<>(this.f11274d, this, cls, this.f11275e);
    }

    @Override // com.bumptech.glide.RequestManager
    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideRequest<Drawable> mo14603a(@Nullable String str) {
        return (GlideRequest) super.mo14603a(str);
    }

    @Override // com.bumptech.glide.RequestManager
    /* renamed from: a */
    public void mo14605a(@NonNull RequestOptions requestOptions) {
        if (requestOptions instanceof GlideOptions) {
            super.mo14605a(requestOptions);
        } else {
            super.mo14605a(new GlideOptions().mo14614a((BaseRequestOptions<?>) requestOptions));
        }
    }
}
