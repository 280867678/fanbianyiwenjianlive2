package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.h.h */
/* loaded from: classes.dex */
public class C3296h extends AbstractC3290c {
    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: c */
    public void mo15666c(View view, float f) {
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: d */
    public void mo15665d(View view, float f) {
        C1158w.m22619N0(view, (-view.getWidth()) * f);
        C1158w.m22629I0(view, 180.0f * f);
        view.setVisibility(((double) f) > -0.5d ? 0 : 4);
    }

    @Override // cn.bingoogolapple.bgabanner.p276h.AbstractC3290c
    /* renamed from: e */
    public void mo15664e(View view, float f) {
        C1158w.m22619N0(view, (-view.getWidth()) * f);
        C1158w.m22629I0(view, 180.0f * f);
        view.setVisibility(((double) f) < 0.5d ? 0 : 4);
    }
}
