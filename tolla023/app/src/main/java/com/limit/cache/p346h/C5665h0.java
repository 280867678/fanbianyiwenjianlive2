package com.limit.cache.p346h;

import androidx.viewpager.widget.ViewPager;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p441b.AbstractC7583q;

/* renamed from: com.limit.cache.h.h0 */
/* loaded from: classes.dex */
public final class C5665h0 implements ViewPager.AbstractC0835j {

    /* renamed from: a */
    private AbstractC7578l<? super Integer, C7487r> f23518a;

    /* renamed from: b */
    private AbstractC7583q<? super Integer, ? super Float, ? super Integer, C7487r> f23519b;

    /* renamed from: c */
    private AbstractC7578l<? super Integer, C7487r> f23520c;

    /* renamed from: a */
    public final void m7669a(AbstractC7578l<? super Integer, C7487r> abstractC7578l) {
        this.f23520c = abstractC7578l;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: b */
    public void mo5002b(int i, float f, int i2) {
        AbstractC7583q<? super Integer, ? super Float, ? super Integer, C7487r> abstractC7583q = this.f23519b;
        if (abstractC7583q == null) {
            return;
        }
        abstractC7583q.m1998a(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2));
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: c */
    public void mo5001c(int i) {
        AbstractC7578l<? super Integer, C7487r> abstractC7578l = this.f23518a;
        if (abstractC7578l == null) {
            return;
        }
        abstractC7578l.mo368a(Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: d */
    public void mo5000d(int i) {
        AbstractC7578l<? super Integer, C7487r> abstractC7578l = this.f23520c;
        if (abstractC7578l == null) {
            return;
        }
        abstractC7578l.mo368a(Integer.valueOf(i));
    }
}
