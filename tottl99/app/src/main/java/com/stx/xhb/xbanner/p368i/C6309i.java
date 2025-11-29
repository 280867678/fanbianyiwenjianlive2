package com.stx.xhb.xbanner.p368i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.i */
/* loaded from: classes.dex */
public class C6309i extends AbstractC6302c {
    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: c */
    public void mo23236c(View view, float f) {
        view.setScaleY(0.9f);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: d */
    public void mo23237d(View view, float f) {
        view.setScaleY(Math.max(0.9f, 1.0f - Math.abs(f)));
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: e */
    public void mo23238e(View view, float f) {
        view.setScaleY(Math.max(0.9f, 1.0f - Math.abs(f)));
    }
}
