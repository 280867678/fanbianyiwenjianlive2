package com.stx.xhb.xbanner.p367i;

import android.view.View;
import p006b.p028g.p038l.C1150w;

/* renamed from: com.stx.xhb.xbanner.i.n */
/* loaded from: classes.dex */
public class C6341n extends AbstractC6329c {

    /* renamed from: a */
    private float f25497a = 0.85f;

    /* renamed from: b */
    private float f25498b = 0.65f;

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: c */
    public void mo4833c(View view, float f) {
        C1150w.m21523q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: d */
    public void mo4832d(View view, float f) {
        float max = Math.max(this.f25497a, f + 1.0f);
        float f2 = 1.0f - max;
        view.setTranslationX(((view.getWidth() * f2) / 2.0f) - (((view.getHeight() * f2) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f3 = this.f25498b;
        float f4 = this.f25497a;
        view.setAlpha(f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: e */
    public void mo4831e(View view, float f) {
        float max = Math.max(this.f25497a, 1.0f - f);
        float f2 = 1.0f - max;
        view.setTranslationX((-((view.getWidth() * f2) / 2.0f)) + (((view.getHeight() * f2) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f3 = this.f25498b;
        float f4 = this.f25497a;
        view.setAlpha(f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }
}
