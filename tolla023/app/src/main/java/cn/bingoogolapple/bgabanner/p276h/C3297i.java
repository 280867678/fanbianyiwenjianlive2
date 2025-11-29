package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.h.i */
/* loaded from: classes.dex */
public class C3297i extends AbstractC3290c {

    /* renamed from: a */
    private float f13432a = 15.0f;

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: c */
    public void mo15666c(View view, float f) {
        C1158w.m22639D0(view, view.getMeasuredWidth() * 0.5f);
        C1158w.m22637E0(view, view.getMeasuredHeight());
        C1158w.m22633G0(view, 0.0f);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: d */
    public void mo15665d(View view, float f) {
        float f2 = this.f13432a * f;
        C1158w.m22639D0(view, view.getMeasuredWidth() * 0.5f);
        C1158w.m22637E0(view, view.getMeasuredHeight());
        C1158w.m22633G0(view, f2);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: e */
    public void mo15664e(View view, float f) {
        mo15665d(view, f);
    }
}
