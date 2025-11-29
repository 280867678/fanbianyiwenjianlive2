package com.bumptech.glide.request.p148a;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;

@Deprecated
/* renamed from: com.bumptech.glide.request.a.b */
/* loaded from: classes.dex */
public abstract class BaseTarget<Z> implements Target<Z> {

    /* renamed from: a */
    private Request f12430a;

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24329a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo24325b() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public void mo24158b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo24321d() {
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24327a(@Nullable Request dVar) {
        this.f12430a = dVar;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    @Nullable
    /* renamed from: a */
    public Request mo24330a() {
        return this.f12430a;
    }
}
