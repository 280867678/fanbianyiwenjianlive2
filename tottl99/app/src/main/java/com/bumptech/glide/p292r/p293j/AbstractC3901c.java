package com.bumptech.glide.p292r.p293j;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.p292r.AbstractC3890c;
import com.bumptech.glide.p296t.C3939k;

/* renamed from: com.bumptech.glide.r.j.c */
/* loaded from: classes.dex */
public abstract class AbstractC3901c<T> implements AbstractC3908i<T> {

    /* renamed from: a */
    private final int f14911a;

    /* renamed from: b */
    private final int f14912b;

    /* renamed from: c */
    private AbstractC3890c f14913c;

    public AbstractC3901c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC3901c(int i, int i2) {
        if (C3939k.m17460t(i, i2)) {
            this.f14911a = i;
            this.f14912b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: a */
    public void mo12913a() {
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: b */
    public void mo12914b() {
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: c */
    public final void mo13679c(AbstractC3907h abstractC3907h) {
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: e */
    public final void mo13680e(AbstractC3890c abstractC3890c) {
        this.f14913c = abstractC3890c;
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: g */
    public void mo13675g(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: i */
    public void mo13676i(Drawable drawable) {
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: j */
    public final AbstractC3890c mo13681j() {
        return this.f14913c;
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: l */
    public final void mo13682l(AbstractC3907h abstractC3907h) {
        abstractC3907h.mo13673e(this.f14911a, this.f14912b);
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    public void onDestroy() {
    }
}
