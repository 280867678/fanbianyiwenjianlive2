package com.bumptech.glide.request.p155a;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;

@Deprecated
/* renamed from: com.bumptech.glide.request.a.b */
/* loaded from: classes.dex */
public abstract class BaseTarget<Z> implements Target<Z> {

    /* renamed from: a */
    private Request f14174a;

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27462a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo27458b() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public void mo7037b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo27454d() {
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27460a(@Nullable Request dVar) {
        this.f14174a = dVar;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    @Nullable
    /* renamed from: a */
    public Request mo27463a() {
        return this.f14174a;
    }
}
