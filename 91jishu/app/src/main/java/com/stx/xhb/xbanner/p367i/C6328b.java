package com.stx.xhb.xbanner.p367i;

import android.view.View;
import p006b.p028g.p038l.C1150w;

/* renamed from: com.stx.xhb.xbanner.i.b */
/* loaded from: classes.dex */
public class C6328b extends AbstractC6329c {

    /* renamed from: a */
    private float f25492a = 0.4f;

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: c */
    public void mo4833c(View view, float f) {
        C1150w.m21523q0(view, 0.0f);
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: d */
    public void mo4832d(View view, float f) {
        float f2 = this.f25492a;
        view.setAlpha(f2 + ((1.0f - f2) * (f + 1.0f)));
    }

    @Override // com.stx.xhb.xbanner.p367i.AbstractC6329c
    /* renamed from: e */
    public void mo4831e(View view, float f) {
        float f2 = this.f25492a;
        view.setAlpha(f2 + ((1.0f - f2) * (1.0f - f)));
    }
}
