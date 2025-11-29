package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.h.f */
/* loaded from: classes.dex */
public class C3294f extends AbstractC3290c {

    /* renamed from: a */
    private float f13431a = 0.8f;

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: c */
    public void mo15666c(View view, float f) {
        C1158w.m22568q0(view, 0.0f);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: d */
    public void mo15665d(View view, float f) {
        C1158w.m22568q0(view, 1.0f);
        C1158w.m22619N0(view, 0.0f);
        C1158w.m22627J0(view, 1.0f);
        C1158w.m22625K0(view, 1.0f);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: e */
    public void mo15664e(View view, float f) {
        float f2 = 1.0f - f;
        C1158w.m22568q0(view, f2);
        C1158w.m22619N0(view, (-view.getWidth()) * f);
        float f3 = this.f13431a;
        float f4 = f3 + ((1.0f - f3) * f2);
        C1158w.m22627J0(view, f4);
        C1158w.m22625K0(view, f4);
    }
}
