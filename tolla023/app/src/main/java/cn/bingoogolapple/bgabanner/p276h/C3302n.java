package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.h.n */
/* loaded from: classes.dex */
public class C3302n extends AbstractC3290c {

    /* renamed from: a */
    private float f13433a = 0.85f;

    /* renamed from: b */
    private float f13434b = 0.65f;

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: c */
    public void mo15666c(View view, float f) {
        C1158w.m22568q0(view, 0.0f);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: d */
    public void mo15665d(View view, float f) {
        float max = Math.max(this.f13433a, f + 1.0f);
        float f2 = 1.0f - max;
        C1158w.m22619N0(view, ((view.getWidth() * f2) / 2.0f) - (((view.getHeight() * f2) / 2.0f) / 2.0f));
        C1158w.m22627J0(view, max);
        C1158w.m22625K0(view, max);
        float f3 = this.f13434b;
        float f4 = this.f13433a;
        C1158w.m22568q0(view, f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: e */
    public void mo15664e(View view, float f) {
        float max = Math.max(this.f13433a, 1.0f - f);
        float f2 = 1.0f - max;
        C1158w.m22619N0(view, (-((view.getWidth() * f2) / 2.0f)) + (((view.getHeight() * f2) / 2.0f) / 2.0f));
        C1158w.m22627J0(view, max);
        C1158w.m22625K0(view, max);
        float f3 = this.f13434b;
        float f4 = this.f13433a;
        C1158w.m22568q0(view, f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }
}
