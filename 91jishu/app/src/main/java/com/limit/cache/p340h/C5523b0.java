package com.limit.cache.p340h;

import androidx.viewpager.widget.ViewPager;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p436b.AbstractC7241q;

/* renamed from: com.limit.cache.h.b0 */
/* loaded from: classes.dex */
public final class C5523b0 implements ViewPager.AbstractC0828j {

    /* renamed from: a */
    private AbstractC7236l<? super Integer, C7145r> f23175a;

    /* renamed from: b */
    private AbstractC7241q<? super Integer, ? super Float, ? super Integer, C7145r> f23176b;

    /* renamed from: c */
    private AbstractC7236l<? super Integer, C7145r> f23177c;

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: a */
    public void mo4875a(int i, float f, int i2) {
        AbstractC7241q<? super Integer, ? super Float, ? super Integer, C7145r> abstractC7241q = this.f23176b;
        if (abstractC7241q == null) {
            return;
        }
        abstractC7241q.m1881a(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2));
    }

    /* renamed from: b */
    public final void m7001b(AbstractC7236l<? super Integer, C7145r> abstractC7236l) {
        this.f23177c = abstractC7236l;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: c */
    public void mo4874c(int i) {
        AbstractC7236l<? super Integer, C7145r> abstractC7236l = this.f23175a;
        if (abstractC7236l == null) {
            return;
        }
        abstractC7236l.mo336a(Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: d */
    public void mo4873d(int i) {
        AbstractC7236l<? super Integer, C7145r> abstractC7236l = this.f23177c;
        if (abstractC7236l == null) {
            return;
        }
        abstractC7236l.mo336a(Integer.valueOf(i));
    }
}
