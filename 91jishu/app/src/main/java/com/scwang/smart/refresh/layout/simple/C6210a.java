package com.scwang.smart.refresh.layout.simple;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smart.refresh.layout.p354d.AbstractC6206j;
import com.scwang.smart.refresh.layout.p355e.animationInterpolatorC6209b;

/* renamed from: com.scwang.smart.refresh.layout.simple.a */
/* loaded from: classes.dex */
public class C6210a implements AbstractC6206j {

    /* renamed from: a */
    public PointF f25120a;

    /* renamed from: b */
    public AbstractC6206j f25121b;

    /* renamed from: c */
    public boolean f25122c = true;

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6206j
    /* renamed from: a */
    public boolean mo5066a(View view) {
        AbstractC6206j abstractC6206j = this.f25121b;
        return abstractC6206j != null ? abstractC6206j.mo5066a(view) : animationInterpolatorC6209b.m5085b(view, this.f25120a);
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6206j
    /* renamed from: b */
    public boolean mo5065b(View view) {
        AbstractC6206j abstractC6206j = this.f25121b;
        return abstractC6206j != null ? abstractC6206j.mo5065b(view) : animationInterpolatorC6209b.m5086a(view, this.f25120a, this.f25122c);
    }
}
