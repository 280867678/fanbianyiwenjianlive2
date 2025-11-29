package com.stx.xhb.xbanner.p372i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.g */
/* loaded from: classes.dex */
public class C6676g extends AbstractC6671c {
    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: c */
    public void mo4962c(View view, float f) {
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: d */
    public void mo4961d(View view, float f) {
        view.setTranslationX((-view.getWidth()) * f);
        view.setRotationY(180.0f * f);
        view.setVisibility(((double) f) > -0.5d ? 0 : 4);
    }

    @Override // com.stx.xhb.xbanner.p372i.AbstractC6671c
    /* renamed from: e */
    public void mo4960e(View view, float f) {
        view.setTranslationX((-view.getWidth()) * f);
        view.setRotationY(180.0f * f);
        view.setVisibility(((double) f) < 0.5d ? 0 : 4);
    }
}
