package com.stx.xhb.xbanner.p372i;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: com.stx.xhb.xbanner.i.n */
/* loaded from: classes.dex */
public class C6683n extends AbstractC6671c {

    /* renamed from: a */
    private float f26255a = 0.85f;

    /* renamed from: b */
    private float f26256b = 0.65f;

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: c */
    public void mo4962c(View view, float f) {
        C1158w.m22568q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: d */
    public void mo4961d(View view, float f) {
        float max = Math.max(this.f26255a, f + 1.0f);
        float f2 = 1.0f - max;
        view.setTranslationX(((view.getWidth() * f2) / 2.0f) - (((view.getHeight() * f2) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f3 = this.f26256b;
        float f4 = this.f26255a;
        view.setAlpha(f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: e */
    public void mo4960e(View view, float f) {
        float max = Math.max(this.f26255a, 1.0f - f);
        float f2 = 1.0f - max;
        view.setTranslationX((-((view.getWidth() * f2) / 2.0f)) + (((view.getHeight() * f2) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f3 = this.f26256b;
        float f4 = this.f26255a;
        view.setAlpha(f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }
}
