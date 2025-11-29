package com.stx.xhb.xbanner.p368i;

import android.view.View;

/* renamed from: com.stx.xhb.xbanner.i.g */
/* loaded from: classes.dex */
public class C6307g extends AbstractC6302c {
    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: c */
    public void mo23236c(View view, float f) {
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: d */
    public void mo23237d(View view, float f) {
        view.setTranslationX((-view.getWidth()) * f);
        view.setRotationY(180.0f * f);
        view.setVisibility(((double) f) > -0.5d ? 0 : 4);
    }

    @Override // com.stx.xhb.xbanner.p368i.AbstractC6302c
    /* renamed from: e */
    public void mo23238e(View view, float f) {
        view.setTranslationX((-view.getWidth()) * f);
        view.setRotationY(180.0f * f);
        view.setVisibility(((double) f) < 0.5d ? 0 : 4);
    }
}
