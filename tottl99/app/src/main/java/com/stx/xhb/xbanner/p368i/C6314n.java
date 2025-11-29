package com.stx.xhb.xbanner.p368i;

import android.view.View;
import p006b.p028g.p038l.C1132w;

/* renamed from: com.stx.xhb.xbanner.i.n */
/* loaded from: classes.dex */
public class C6314n extends AbstractC6302c {

    /* renamed from: a */
    private float f23340a = 0.85f;

    /* renamed from: b */
    private float f23341b = 0.65f;

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: c */
    public void mo23236c(View view, float f) {
        C1132w.m6325q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: d */
    public void mo23237d(View view, float f) {
        float max = Math.max(this.f23340a, f + 1.0f);
        float f2 = 1.0f - max;
        view.setTranslationX(((view.getWidth() * f2) / 2.0f) - (((view.getHeight() * f2) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f3 = this.f23341b;
        float f4 = this.f23340a;
        view.setAlpha(f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: e */
    public void mo23238e(View view, float f) {
        float max = Math.max(this.f23340a, 1.0f - f);
        float f2 = 1.0f - max;
        view.setTranslationX((-((view.getWidth() * f2) / 2.0f)) + (((view.getHeight() * f2) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f3 = this.f23341b;
        float f4 = this.f23340a;
        view.setAlpha(f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }
}
