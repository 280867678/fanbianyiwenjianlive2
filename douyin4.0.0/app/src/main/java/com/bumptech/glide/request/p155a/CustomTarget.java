package com.bumptech.glide.request.p155a;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.C2281l;

/* renamed from: com.bumptech.glide.request.a.e */
/* loaded from: classes.dex */
public abstract class CustomTarget<T> implements Target<T> {

    /* renamed from: a */
    private final int f14175a;

    /* renamed from: b */
    private final int f14176b;
    @Nullable

    /* renamed from: d */
    private Request f14177d;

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

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public final void mo27457b(@NonNull SizeReadyCallback oVar) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo27454d() {
    }

    public CustomTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public CustomTarget(int i, int i2) {
        if (C2281l.m27313a(i, i2)) {
            this.f14175a = i;
            this.f14176b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public final void mo27461a(@NonNull SizeReadyCallback oVar) {
        oVar.mo27294a(this.f14175a, this.f14176b);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public final void mo27460a(@Nullable Request dVar) {
        this.f14177d = dVar;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    @Nullable
    /* renamed from: a */
    public final Request mo27463a() {
        return this.f14177d;
    }
}
