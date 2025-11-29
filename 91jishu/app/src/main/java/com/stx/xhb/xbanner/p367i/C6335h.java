package com.stx.xhb.xbanner.p367i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.h */
/* loaded from: classes.dex */
public class C6335h extends AbstractC6329c {

    /* renamed from: a */
    private float f25496a = 15.0f;

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: c */
    public void mo4833c(View view, float f) {
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(0.0f);
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: d */
    public void mo4832d(View view, float f) {
        float f2 = this.f25496a * f;
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(f2);
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: e */
    public void mo4831e(View view, float f) {
        mo4832d(view, f);
    }
}
