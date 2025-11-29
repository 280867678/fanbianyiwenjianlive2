package com.stx.xhb.xbanner.p368i;

import android.view.View;
import p006b.p028g.p038l.C1132w;

/* renamed from: com.stx.xhb.xbanner.i.f */
/* loaded from: classes.dex */
public class C6306f extends AbstractC6302c {

    /* renamed from: a */
    private float f23338a = 0.8f;

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: c */
    public void mo23236c(View view, float f) {
        C1132w.m6325q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: d */
    public void mo23237d(View view, float f) {
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: e */
    public void mo23238e(View view, float f) {
        float f2 = 1.0f - f;
        view.setAlpha(f2);
        view.setTranslationX((-view.getWidth()) * f);
        float f3 = this.f23338a;
        float f4 = f3 + ((1.0f - f3) * f2);
        view.setScaleX(f4);
        view.setScaleY(f4);
    }
}
