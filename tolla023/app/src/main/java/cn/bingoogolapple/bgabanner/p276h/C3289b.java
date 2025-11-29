package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.h.b */
/* loaded from: classes.dex */
public class C3289b extends AbstractC3290c {

    /* renamed from: a */
    private float f13428a = 0.4f;

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: c */
    public void mo15666c(View view, float f) {
        C1158w.m22568q0(view, 0.0f);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: d */
    public void mo15665d(View view, float f) {
        float f2 = this.f13428a;
        C1158w.m22568q0(view, f2 + ((1.0f - f2) * (f + 1.0f)));
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: e */
    public void mo15664e(View view, float f) {
        float f2 = this.f13428a;
        C1158w.m22568q0(view, f2 + ((1.0f - f2) * (1.0f - f)));
    }
}
