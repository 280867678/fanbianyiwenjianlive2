package com.bumptech.glide.p291r.p292j;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.p291r.AbstractC3908c;
import com.bumptech.glide.p295t.C3957k;

/* renamed from: com.bumptech.glide.r.j.c */
/* loaded from: classes.dex */
public abstract class AbstractC3919c<T> implements AbstractC3926i<T> {

    /* renamed from: a */
    private final int f14917a;

    /* renamed from: b */
    private final int f14918b;

    /* renamed from: c */
    private AbstractC3908c f14919c;

    public AbstractC3919c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC3919c(int i, int i2) {
        if (C3957k.m12940t(i, i2)) {
            this.f14917a = i;
            this.f14918b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: a */
    public void mo13042a() {
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: b */
    public void mo13041b() {
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: c */
    public final void mo13031c(AbstractC3925h abstractC3925h) {
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: e */
    public final void mo13030e(AbstractC3908c abstractC3908c) {
        this.f14919c = abstractC3908c;
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: g */
    public void mo13032g(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: i */
    public void mo13029i(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: j */
    public final AbstractC3908c mo13028j() {
        return this.f14919c;
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: l */
    public final void mo13026l(AbstractC3925h abstractC3925h) {
        abstractC3925h.mo13034e(this.f14917a, this.f14918b);
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    public void onDestroy() {
    }
}
