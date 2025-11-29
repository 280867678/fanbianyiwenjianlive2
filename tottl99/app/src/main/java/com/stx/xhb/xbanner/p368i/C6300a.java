package com.stx.xhb.xbanner.p368i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.a */
/* loaded from: classes.dex */
public class C6300a extends AbstractC6302c {
    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: c */
    public void mo23236c(View view, float f) {
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: d */
    public void mo23237d(View view, float f) {
        view.setPivotX(view.getWidth());
        view.setScaleX(f + 1.0f);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: e */
    public void mo23238e(View view, float f) {
        view.setPivotX(0.0f);
        view.setScaleX(1.0f - f);
        view.setAlpha(1.0f);
    }
}
