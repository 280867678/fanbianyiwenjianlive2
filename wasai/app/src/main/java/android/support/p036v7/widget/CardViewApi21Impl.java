package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* renamed from: android.support.v7.widget.ac */
/* loaded from: classes.dex */
class CardViewApi21Impl implements CardViewImpl {
    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22380a() {
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22377a(CardViewDelegate aeVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        aeVar.mo22384a(new RoundRectDrawable(colorStateList, f));
        View d = aeVar.mo22381d();
        d.setClipToOutline(true);
        d.setElevation(f2);
        mo22374b(aeVar, f3);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22378a(CardViewDelegate aeVar, float f) {
        m22391j(aeVar).m22126a(f);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: b */
    public void mo22374b(CardViewDelegate aeVar, float f) {
        m22391j(aeVar).m22125a(f, aeVar.mo22387a(), aeVar.mo22383b());
        m22392f(aeVar);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public float mo22379a(CardViewDelegate aeVar) {
        return m22391j(aeVar).m22127a();
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: b */
    public float mo22375b(CardViewDelegate aeVar) {
        return mo22371d(aeVar) * 2.0f;
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: c */
    public float mo22373c(CardViewDelegate aeVar) {
        return mo22371d(aeVar) * 2.0f;
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: d */
    public float mo22371d(CardViewDelegate aeVar) {
        return m22391j(aeVar).m22121b();
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: c */
    public void mo22372c(CardViewDelegate aeVar, float f) {
        aeVar.mo22381d().setElevation(f);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: e */
    public float mo22370e(CardViewDelegate aeVar) {
        return aeVar.mo22381d().getElevation();
    }

    /* renamed from: f */
    public void m22392f(CardViewDelegate aeVar) {
        if (!aeVar.mo22387a()) {
            aeVar.mo22385a(0, 0, 0, 0);
            return;
        }
        float a = mo22379a(aeVar);
        float d = mo22371d(aeVar);
        int ceil = (int) Math.ceil(RoundRectDrawableWithShadow.m22108b(a, d, aeVar.mo22383b()));
        int ceil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m22115a(a, d, aeVar.mo22383b()));
        aeVar.mo22385a(ceil, ceil2, ceil, ceil2);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: g */
    public void mo22369g(CardViewDelegate aeVar) {
        mo22374b(aeVar, mo22379a(aeVar));
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: h */
    public void mo22368h(CardViewDelegate aeVar) {
        mo22374b(aeVar, mo22379a(aeVar));
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22376a(CardViewDelegate aeVar, ColorStateList colorStateList) {
        m22391j(aeVar).m22124a(colorStateList);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: i */
    public ColorStateList mo22367i(CardViewDelegate aeVar) {
        return m22391j(aeVar).m22119c();
    }

    /* renamed from: j */
    private RoundRectDrawable m22391j(CardViewDelegate aeVar) {
        return (RoundRectDrawable) aeVar.mo22382c();
    }
}
