package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;

@Deprecated
/* loaded from: classes.dex */
public abstract class BaseTarget<Z> implements Target<Z> {

    /* renamed from: a */
    public Request f12270a;

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: a */
    public void mo32161a() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32150a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32149a(@Nullable Request request) {
        this.f12270a = request;
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo32160b() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public void mo32146b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    @Nullable
    /* renamed from: c */
    public Request mo32144c() {
        return this.f12270a;
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: c */
    public void mo32049c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }
}
