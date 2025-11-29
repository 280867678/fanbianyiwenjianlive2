package com.stx.xhb.xbanner.p372i;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: com.stx.xhb.xbanner.i.b */
/* loaded from: classes.dex */
public class C6670b extends AbstractC6671c {

    /* renamed from: a */
    private float f26250a = 0.4f;

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: c */
    public void mo4962c(View view, float f) {
        C1158w.m22568q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: d */
    public void mo4961d(View view, float f) {
        float f2 = this.f26250a;
        view.setAlpha(f2 + ((1.0f - f2) * (f + 1.0f)));
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: e */
    public void mo4960e(View view, float f) {
        float f2 = this.f26250a;
        view.setAlpha(f2 + ((1.0f - f2) * (1.0f - f)));
    }
}
