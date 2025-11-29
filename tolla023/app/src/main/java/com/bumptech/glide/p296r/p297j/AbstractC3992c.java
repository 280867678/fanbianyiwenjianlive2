package com.bumptech.glide.p296r.p297j;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.p296r.AbstractC3981c;
import com.bumptech.glide.p300t.C4030k;

/* renamed from: com.bumptech.glide.r.j.c */
/* loaded from: classes.dex */
public abstract class AbstractC3992c<T> implements AbstractC3999i<T> {

    /* renamed from: a */
    private final int f15090a;

    /* renamed from: b */
    private final int f15091b;

    /* renamed from: c */
    private AbstractC3981c f15092c;

    public AbstractC3992c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC3992c(int i, int i2) {
        if (C4030k.m13851t(i, i2)) {
            this.f15090a = i;
            this.f15091b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: a */
    public void mo13953a() {
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: b */
    public void mo13952b() {
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: c */
    public final void mo13942c(AbstractC3998h abstractC3998h) {
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: e */
    public final void mo13941e(AbstractC3981c abstractC3981c) {
        this.f15092c = abstractC3981c;
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: g */
    public void mo13943g(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: i */
    public void mo13940i(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: j */
    public final AbstractC3981c mo13939j() {
        return this.f15092c;
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: l */
    public final void mo13937l(AbstractC3998h abstractC3998h) {
        abstractC3998h.mo13945e(this.f15090a, this.f15091b);
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    public void onDestroy() {
    }
}
