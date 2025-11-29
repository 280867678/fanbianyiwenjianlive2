package com.stx.xhb.xbanner.p367i;

import android.view.View;
import p006b.p028g.p038l.C1150w;

/* renamed from: com.stx.xhb.xbanner.i.l */
/* loaded from: classes.dex */
public class C6339l extends AbstractC6329c {
    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: c */
    public void mo4833c(View view, float f) {
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: d */
    public void mo4832d(View view, float f) {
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

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: e */
    public void mo4831e(View view, float f) {
        view.setTranslationX((-view.getWidth()) * f);
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight() * 0.5f);
        float f2 = 1.0f - f;
        view.setScaleX(f2);
        view.setScaleY(f2);
        if (f > 0.95f) {
            C1150w.m21523q0(view, 0.0f);
        } else {
            C1150w.m21523q0(view, 1.0f);
        }
    }
}
