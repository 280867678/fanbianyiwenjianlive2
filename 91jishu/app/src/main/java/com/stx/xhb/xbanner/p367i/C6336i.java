package com.stx.xhb.xbanner.p367i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.i */
/* loaded from: classes.dex */
public class C6336i extends AbstractC6329c {
    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: c */
    public void mo4833c(View view, float f) {
        view.setScaleY(0.9f);
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: d */
    public void mo4832d(View view, float f) {
        view.setScaleY(Math.max(0.9f, 1.0f - Math.abs(f)));
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: e */
    public void mo4831e(View view, float f) {
        view.setScaleY(Math.max(0.9f, 1.0f - Math.abs(f)));
    }
}
