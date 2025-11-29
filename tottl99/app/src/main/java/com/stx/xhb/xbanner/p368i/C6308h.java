package com.stx.xhb.xbanner.p368i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.h */
/* loaded from: classes.dex */
public class C6308h extends AbstractC6302c {

    /* renamed from: a */
    private float f23339a = 15.0f;

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: c */
    public void mo23236c(View view, float f) {
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(0.0f);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: d */
    public void mo23237d(View view, float f) {
        float f2 = this.f23339a * f;
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(f2);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: e */
    public void mo23238e(View view, float f) {
        mo23237d(view, f);
    }
}
