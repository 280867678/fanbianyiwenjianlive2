package com.stx.xhb.xbanner.p372i;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: com.stx.xhb.xbanner.i.l */
/* loaded from: classes.dex */
public class C6681l extends AbstractC6671c {
    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: c */
    public void mo4962c(View view, float f) {
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: d */
    public void mo4961d(View view, float f) {
        view.setTranslationX((-view.getWidth()) * f);
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight() * 0.5f);
        float f2 = f + 1.0f;
        view.setScaleX(f2);
        view.setScaleY(f2);
        if (f < -0.95f) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(1.0f);
        }
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: e */
    public void mo4960e(View view, float f) {
        view.setTranslationX((-view.getWidth()) * f);
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight() * 0.5f);
        float f2 = 1.0f - f;
        view.setScaleX(f2);
        view.setScaleY(f2);
        if (f > 0.95f) {
            C1158w.m22568q0(view, 0.0f);
        } else {
            C1158w.m22568q0(view, 1.0f);
        }
    }
}
