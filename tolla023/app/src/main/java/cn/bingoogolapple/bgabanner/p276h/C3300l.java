package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.h.l */
/* loaded from: classes.dex */
public class C3300l extends AbstractC3290c {
    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: c */
    public void mo15666c(View view, float f) {
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: d */
    public void mo15665d(View view, float f) {
        C1158w.m22619N0(view, (-view.getWidth()) * f);
        C1158w.m22639D0(view, view.getWidth() * 0.5f);
        C1158w.m22637E0(view, view.getHeight() * 0.5f);
        float f2 = f + 1.0f;
        C1158w.m22627J0(view, f2);
        C1158w.m22625K0(view, f2);
        if (f < -0.95f) {
            C1158w.m22568q0(view, 0.0f);
        } else {
            C1158w.m22568q0(view, 1.0f);
        }
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: e */
    public void mo15664e(View view, float f) {
        C1158w.m22619N0(view, (-view.getWidth()) * f);
        C1158w.m22639D0(view, view.getWidth() * 0.5f);
        C1158w.m22637E0(view, view.getHeight() * 0.5f);
        float f2 = 1.0f - f;
        C1158w.m22627J0(view, f2);
        C1158w.m22625K0(view, f2);
        if (f > 0.95f) {
            C1158w.m22568q0(view, 0.0f);
        } else {
            C1158w.m22568q0(view, 1.0f);
        }
    }
}
