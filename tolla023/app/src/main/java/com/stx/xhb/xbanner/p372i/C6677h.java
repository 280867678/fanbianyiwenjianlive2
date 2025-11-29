package com.stx.xhb.xbanner.p372i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.h */
/* loaded from: classes.dex */
public class C6677h extends AbstractC6671c {

    /* renamed from: a */
    private float f26254a = 15.0f;

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: c */
    public void mo4962c(View view, float f) {
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(0.0f);
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: d */
    public void mo4961d(View view, float f) {
        float f2 = this.f26254a * f;
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(f2);
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: e */
    public void mo4960e(View view, float f) {
        mo4961d(view, f);
    }
}
