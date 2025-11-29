package com.stx.xhb.xbanner.p368i;

import android.view.View;
import p006b.p028g.p038l.C1132w;

/* renamed from: com.stx.xhb.xbanner.i.b */
/* loaded from: classes.dex */
public class C6301b extends AbstractC6302c {

    /* renamed from: a */
    private float f23335a = 0.4f;

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: c */
    public void mo23236c(View view, float f) {
        C1132w.m6325q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: d */
    public void mo23237d(View view, float f) {
        float f2 = this.f23335a;
        view.setAlpha(f2 + ((1.0f - f2) * (f + 1.0f)));
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: e */
    public void mo23238e(View view, float f) {
        float f2 = this.f23335a;
        view.setAlpha(f2 + ((1.0f - f2) * (1.0f - f)));
    }
}
