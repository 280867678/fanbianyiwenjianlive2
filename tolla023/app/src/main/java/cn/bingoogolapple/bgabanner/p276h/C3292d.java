package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.h.d */
/* loaded from: classes.dex */
public class C3292d extends AbstractC3290c {

    /* renamed from: a */
    private float f13430a = 90.0f;

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: c */
    public void mo15666c(View view, float f) {
        C1158w.m22639D0(view, view.getMeasuredWidth());
        C1158w.m22637E0(view, view.getMeasuredHeight() * 0.5f);
        C1158w.m22629I0(view, 0.0f);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: d */
    public void mo15665d(View view, float f) {
        C1158w.m22639D0(view, view.getMeasuredWidth());
        C1158w.m22637E0(view, view.getMeasuredHeight() * 0.5f);
        C1158w.m22629I0(view, this.f13430a * f);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: e */
    public void mo15664e(View view, float f) {
        C1158w.m22639D0(view, 0.0f);
        C1158w.m22637E0(view, view.getMeasuredHeight() * 0.5f);
        C1158w.m22629I0(view, this.f13430a * f);
    }
}
