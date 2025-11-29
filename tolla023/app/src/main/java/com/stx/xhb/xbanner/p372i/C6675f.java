package com.stx.xhb.xbanner.p372i;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: com.stx.xhb.xbanner.i.f */
/* loaded from: classes.dex */
public class C6675f extends AbstractC6671c {

    /* renamed from: a */
    private float f26253a = 0.8f;

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: c */
    public void mo4962c(View view, float f) {
        C1158w.m22568q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: d */
    public void mo4961d(View view, float f) {
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: e */
    public void mo4960e(View view, float f) {
        float f2 = 1.0f - f;
        view.setAlpha(f2);
        view.setTranslationX((-view.getWidth()) * f);
        float f3 = this.f26253a;
        float f4 = f3 + ((1.0f - f3) * f2);
        view.setScaleX(f4);
        view.setScaleY(f4);
    }
}
