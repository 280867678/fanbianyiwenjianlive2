package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public abstract class CustomTarget<T> implements Target<T> {

    /* renamed from: a */
    public final int f12271a;

    /* renamed from: b */
    public final int f12272b;
    @Nullable

    /* renamed from: c */
    public Request f12273c;

    public CustomTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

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
    public final void mo32149a(@Nullable Request request) {
        this.f12273c = request;
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public final void mo32148a(@NonNull SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo32160b() {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public final void mo32145b(@NonNull SizeReadyCallback sizeReadyCallback) {
        sizeReadyCallback.mo32052a(this.f12271a, this.f12272b);
    }

    @Override // com.bumptech.glide.request.target.Target
    @Nullable
    /* renamed from: c */
    public final Request mo32144c() {
        return this.f12273c;
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: c */
    public void mo32049c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    public CustomTarget(int i, int i2) {
        if (Util.m32059b(i, i2)) {
            this.f12271a = i;
            this.f12272b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
