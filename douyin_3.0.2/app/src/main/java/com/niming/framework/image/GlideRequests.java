package com.niming.framework.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.p146d.GifDrawable;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import java.io.File;
import java.net.URL;

/* renamed from: com.niming.framework.image.d */
/* loaded from: classes2.dex */
public class GlideRequests extends RequestManager {
    @Override // com.bumptech.glide.RequestManager
    @NonNull
    /* renamed from: a */
    public /* synthetic */ RequestManager mo9442a(RequestListener fVar) {
        return m9430b((RequestListener<Object>) fVar);
    }

    public GlideRequests(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context) {
        super(cVar, hVar, lVar, context);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public <ResourceType> GlideRequest<ResourceType> mo9439a(@NonNull Class<ResourceType> cls) {
        return new GlideRequest<>(this.f11431a, this, cls, this.f11432b);
    }

    @NonNull
    /* renamed from: d */
    public synchronized GlideRequests mo9429b(@NonNull RequestOptions gVar) {
        return (GlideRequests) super.mo9429b(gVar);
    }

    @NonNull
    /* renamed from: e */
    public synchronized GlideRequests mo9419c(@NonNull RequestOptions gVar) {
        return (GlideRequests) super.mo9419c(gVar);
    }

    @NonNull
    /* renamed from: b */
    public GlideRequests m9430b(RequestListener<Object> fVar) {
        return (GlideRequests) super.mo9442a(fVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public GlideRequest<Bitmap> mo9407k() {
        return (GlideRequest) super.mo9407k();
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public GlideRequest<GifDrawable> mo9406l() {
        return (GlideRequest) super.mo9406l();
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public GlideRequest<Drawable> mo9405m() {
        return (GlideRequest) super.mo9405m();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo9433b(@Nullable Bitmap bitmap) {
        return (GlideRequest) super.mo9445a(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo9432b(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo9444a(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo9425b(@Nullable String str) {
        return (GlideRequest) super.mo9436a(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo9431b(@Nullable Uri uri) {
        return (GlideRequest) super.mo9443a(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo9428b(@Nullable File file) {
        return (GlideRequest) super.mo9440a(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo9427b(@Nullable @DrawableRes @RawRes Integer num) {
        return (GlideRequest) super.mo9438a(num);
    }

    @CheckResult
    @Deprecated
    /* renamed from: c */
    public GlideRequest<Drawable> mo9424b(@Nullable URL url) {
        return (GlideRequest) super.mo9435a(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo9423b(@Nullable byte[] bArr) {
        return (GlideRequest) super.mo9434a(bArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<Drawable> mo9426b(@Nullable Object obj) {
        return (GlideRequest) super.mo9437a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public GlideRequest<File> mo9404n() {
        return (GlideRequest) super.mo9404n();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public GlideRequest<File> mo9415c(@Nullable Object obj) {
        return (GlideRequest) super.mo9415c(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public GlideRequest<File> mo9403o() {
        return (GlideRequest) super.mo9403o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.RequestManager
    /* renamed from: a */
    public void mo9441a(@NonNull RequestOptions gVar) {
        if (gVar instanceof GlideOptions) {
            super.mo9441a(gVar);
        } else {
            super.mo9441a((RequestOptions) new GlideOptions().mo9517b(gVar));
        }
    }
}
