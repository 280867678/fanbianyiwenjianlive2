package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* renamed from: androidx.cardview.widget.b */
/* loaded from: classes.dex */
class C0287b implements AbstractC0291e {
    /* renamed from: p */
    private C0292f m1523p(AbstractC0290d abstractC0290d) {
        return (C0292f) abstractC0290d.mo1978f();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: a */
    public void mo1982a(AbstractC0290d abstractC0290d, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        abstractC0290d.mo1975c(new C0292f(colorStateList, f));
        View mo1979g = abstractC0290d.mo1979g();
        mo1979g.setClipToOutline(true);
        mo1979g.setElevation(f2);
        mo1995o(abstractC0290d, f3);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: b */
    public void mo1983b(AbstractC0290d abstractC0290d, float f) {
        m1523p(abstractC0290d).mo2004h(f);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: c */
    public float mo1984c(AbstractC0290d abstractC0290d) {
        return abstractC0290d.mo1979g().getElevation();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: d */
    public float mo1985d(AbstractC0290d abstractC0290d) {
        return m1523p(abstractC0290d).mo1998d();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: e */
    public void mo1986e(AbstractC0290d abstractC0290d) {
        mo1995o(abstractC0290d, mo1988g(abstractC0290d));
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: f */
    public void mo1987f(AbstractC0290d abstractC0290d, float f) {
        abstractC0290d.mo1979g().setElevation(f);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: g */
    public float mo1988g(AbstractC0290d abstractC0290d) {
        return m1523p(abstractC0290d).mo1997c();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: h */
    public ColorStateList mo1989h(AbstractC0290d abstractC0290d) {
        return m1523p(abstractC0290d).mo1996b();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: i */
    public void mo1990i(AbstractC0290d abstractC0290d) {
        if (!abstractC0290d.mo1977e()) {
            abstractC0290d.mo1973a(0, 0, 0, 0);
            return;
        }
        float mo1988g = mo1988g(abstractC0290d);
        float mo1985d = mo1985d(abstractC0290d);
        int ceil = (int) Math.ceil(C0293g.m1590c(mo1988g, mo1985d, abstractC0290d.mo1976d()));
        int ceil2 = (int) Math.ceil(C0293g.m1591d(mo1988g, mo1985d, abstractC0290d.mo1976d()));
        abstractC0290d.mo1973a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: j */
    public void mo1980j() {
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: k */
    public float mo1991k(AbstractC0290d abstractC0290d) {
        return mo1985d(abstractC0290d) * 2.0f;
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: l */
    public float mo1992l(AbstractC0290d abstractC0290d) {
        return mo1985d(abstractC0290d) * 2.0f;
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: m */
    public void mo1993m(AbstractC0290d abstractC0290d) {
        mo1995o(abstractC0290d, mo1988g(abstractC0290d));
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: n */
    public void mo1994n(AbstractC0290d abstractC0290d, ColorStateList colorStateList) {
        m1523p(abstractC0290d).mo2000f(colorStateList);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: o */
    public void mo1995o(AbstractC0290d abstractC0290d, float f) {
        m1523p(abstractC0290d).mo2001g(f, abstractC0290d.mo1977e(), abstractC0290d.mo1976d());
        mo1990i(abstractC0290d);
    }
}
