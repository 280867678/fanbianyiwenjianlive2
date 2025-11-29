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
import com.bumptech.glide.load.resource.p153d.GifDrawable;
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
    public /* synthetic */ RequestManager mo11822a(RequestListener fVar) {
        return m11810b((RequestListener<Object>) fVar);
    }

    public GlideRequests(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context) {
        super(cVar, hVar, lVar, context);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public <ResourceType> GlideRequest<ResourceType> mo11819a(@NonNull Class<ResourceType> cls) {
        return new GlideRequest<>(this.f13175a, this, cls, this.f13176b);
    }

    @NonNull
    /* renamed from: d */
    public synchronized GlideRequests mo11809b(@NonNull RequestOptions gVar) {
        return (GlideRequests) super.mo11809b(gVar);
    }

    @NonNull
    /* renamed from: e */
    public synchronized GlideRequests mo11799c(@NonNull RequestOptions gVar) {
        return (GlideRequests) super.mo11799c(gVar);
    }

    @NonNull
    /* renamed from: b */
    public GlideRequests m11810b(RequestListener<Object> fVar) {
        return (GlideRequests) super.mo11822a(fVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public GlideRequest<Bitmap> mo11787k() {
        return (GlideRequest) super.mo11787k();
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public GlideRequest<GifDrawable> mo11786l() {
        return (GlideRequest) super.mo11786l();
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public GlideRequest<Drawable> mo11785m() {
        return (GlideRequest) super.mo11785m();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo11813b(@Nullable Bitmap bitmap) {
        return (GlideRequest) super.mo11825a(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo11812b(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo11824a(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo11805b(@Nullable String str) {
        return (GlideRequest) super.mo11816a(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo11811b(@Nullable Uri uri) {
        return (GlideRequest) super.mo11823a(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo11808b(@Nullable File file) {
        return (GlideRequest) super.mo11820a(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo11807b(@Nullable @DrawableRes @RawRes Integer num) {
        return (GlideRequest) super.mo11818a(num);
    }

    @CheckResult
    @Deprecated
    /* renamed from: c */
    public GlideRequest<Drawable> mo11804b(@Nullable URL url) {
        return (GlideRequest) super.mo11815a(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<Drawable> mo11803b(@Nullable byte[] bArr) {
        return (GlideRequest) super.mo11814a(bArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<Drawable> mo11806b(@Nullable Object obj) {
        return (GlideRequest) super.mo11817a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public GlideRequest<File> mo11784n() {
        return (GlideRequest) super.mo11784n();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public GlideRequest<File> mo11795c(@Nullable Object obj) {
        return (GlideRequest) super.mo11795c(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public GlideRequest<File> mo11783o() {
        return (GlideRequest) super.mo11783o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.RequestManager
    /* renamed from: a */
    public void mo11821a(@NonNull RequestOptions gVar) {
        if (gVar instanceof GlideOptions) {
            super.mo11821a(gVar);
        } else {
            super.mo11821a((RequestOptions) new GlideOptions().mo11897b(gVar));
        }
    }
}
