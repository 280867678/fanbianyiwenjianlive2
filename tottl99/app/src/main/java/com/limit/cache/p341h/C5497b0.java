package com.limit.cache.p341h;

import androidx.viewpager.widget.ViewPager;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p438b.AbstractC7214q;

/* renamed from: com.limit.cache.h.b0 */
/* loaded from: classes.dex */
public final class C5497b0 implements ViewPager.AbstractC0811j {

    /* renamed from: a */
    private AbstractC7209l<? super Integer, C7118r> f21023a;

    /* renamed from: b */
    private AbstractC7214q<? super Integer, ? super Float, ? super Integer, C7118r> f21024b;

    /* renamed from: c */
    private AbstractC7209l<? super Integer, C7118r> f21025c;

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: a */
    public void mo4844a(int i, float f, int i2) {
        AbstractC7214q<? super Integer, ? super Float, ? super Integer, C7118r> abstractC7214q = this.f21024b;
        if (abstractC7214q == null) {
            return;
        }
        abstractC7214q.mo25009a(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2));
    }

    /* renamed from: b */
    public final void mo21145b(AbstractC7209l<? super Integer, C7118r> abstractC7209l) {
        this.f21025c = abstractC7209l;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: c */
    public void mo4846c(int i) {
        AbstractC7209l<? super Integer, C7118r> abstractC7209l = this.f21023a;
        if (abstractC7209l == null) {
            return;
        }
        abstractC7209l.mo21298a(Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: d */
    public void mo4847d(int i) {
        AbstractC7209l<? super Integer, C7118r> abstractC7209l = this.f21025c;
        if (abstractC7209l == null) {
            return;
        }
        abstractC7209l.mo21298a(Integer.valueOf(i));
    }
}
