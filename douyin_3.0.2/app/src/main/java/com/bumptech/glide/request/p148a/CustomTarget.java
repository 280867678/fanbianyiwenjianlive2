package com.bumptech.glide.request.p148a;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.C1996l;

/* renamed from: com.bumptech.glide.request.a.e */
/* loaded from: classes.dex */
public abstract class CustomTarget<T> implements Target<T> {

    /* renamed from: a */
    private final int f12431a;

    /* renamed from: b */
    private final int f12432b;
    @Nullable

    /* renamed from: d */
    private Request f12433d;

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

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public final void mo24324b(@NonNull SizeReadyCallback oVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo24321d() {
    }

    public CustomTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public CustomTarget(int i, int i2) {
        if (C1996l.m24180a(i, i2)) {
            this.f12431a = i;
            this.f12432b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public final void mo24328a(@NonNull SizeReadyCallback oVar) {
        oVar.mo24161a(this.f12431a, this.f12432b);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public final void mo24327a(@Nullable Request dVar) {
        this.f12433d = dVar;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    @Nullable
    /* renamed from: a */
    public final Request mo24330a() {
        return this.f12433d;
    }
}
