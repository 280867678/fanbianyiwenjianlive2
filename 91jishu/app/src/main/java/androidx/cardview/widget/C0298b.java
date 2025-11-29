package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* renamed from: androidx.cardview.widget.b */
/* loaded from: classes.dex */
class C0298b implements AbstractC0302e {
    /* renamed from: p */
    private C0303f m25434p(AbstractC0301d abstractC0301d) {
        return (C0303f) abstractC0301d.mo25426f();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: a */
    public void mo25424a(AbstractC0301d abstractC0301d, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        abstractC0301d.mo25429c(new C0303f(colorStateList, f));
        View mo25425g = abstractC0301d.mo25425g();
        mo25425g.setClipToOutline(true);
        mo25425g.setElevation(f2);
        mo25410o(abstractC0301d, f3);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: b */
    public void mo25423b(AbstractC0301d abstractC0301d, float f) {
        m25434p(abstractC0301d).m25402h(f);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: c */
    public float mo25422c(AbstractC0301d abstractC0301d) {
        return abstractC0301d.mo25425g().getElevation();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: d */
    public float mo25421d(AbstractC0301d abstractC0301d) {
        return m25434p(abstractC0301d).m25406d();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: e */
    public void mo25420e(AbstractC0301d abstractC0301d) {
        mo25410o(abstractC0301d, mo25418g(abstractC0301d));
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: f */
    public void mo25419f(AbstractC0301d abstractC0301d, float f) {
        abstractC0301d.mo25425g().setElevation(f);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: g */
    public float mo25418g(AbstractC0301d abstractC0301d) {
        return m25434p(abstractC0301d).m25407c();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: h */
    public ColorStateList mo25417h(AbstractC0301d abstractC0301d) {
        return m25434p(abstractC0301d).m25408b();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: i */
    public void mo25416i(AbstractC0301d abstractC0301d) {
        if (!abstractC0301d.mo25427e()) {
            abstractC0301d.mo25431a(0, 0, 0, 0);
            return;
        }
        float mo25418g = mo25418g(abstractC0301d);
        float mo25421d = mo25421d(abstractC0301d);
        int ceil = (int) Math.ceil(C0304g.m25398c(mo25418g, mo25421d, abstractC0301d.mo25428d()));
        int ceil2 = (int) Math.ceil(C0304g.m25397d(mo25418g, mo25421d, abstractC0301d.mo25428d()));
        abstractC0301d.mo25431a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: j */
    public void mo25415j() {
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: k */
    public float mo25414k(AbstractC0301d abstractC0301d) {
        return mo25421d(abstractC0301d) * 2.0f;
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: l */
    public float mo25413l(AbstractC0301d abstractC0301d) {
        return mo25421d(abstractC0301d) * 2.0f;
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: m */
    public void mo25412m(AbstractC0301d abstractC0301d) {
        mo25410o(abstractC0301d, mo25418g(abstractC0301d));
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: n */
    public void mo25411n(AbstractC0301d abstractC0301d, ColorStateList colorStateList) {
        m25434p(abstractC0301d).m25404f(colorStateList);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: o */
    public void mo25410o(AbstractC0301d abstractC0301d, float f) {
        m25434p(abstractC0301d).m25403g(f, abstractC0301d.mo25427e(), abstractC0301d.mo25428d());
        mo25416i(abstractC0301d);
    }
}
