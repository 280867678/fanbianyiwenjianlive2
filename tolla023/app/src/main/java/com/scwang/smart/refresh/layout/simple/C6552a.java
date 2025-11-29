package com.scwang.smart.refresh.layout.simple;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smart.refresh.layout.p359d.AbstractC6548j;
import com.scwang.smart.refresh.layout.p360e.animationInterpolatorC6551b;

/* renamed from: com.scwang.smart.refresh.layout.simple.a */
/* loaded from: classes.dex */
public class C6552a implements AbstractC6548j {

    /* renamed from: a */
    public PointF f25878a;

    /* renamed from: b */
    public AbstractC6548j f25879b;

    /* renamed from: c */
    public boolean f25880c = true;

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6548j
    /* renamed from: a */
    public boolean mo5193a(View view) {
        AbstractC6548j abstractC6548j = this.f25879b;
        return abstractC6548j != null ? abstractC6548j.mo5193a(view) : animationInterpolatorC6551b.m5212b(view, this.f25878a);
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6548j
    /* renamed from: b */
    public boolean mo5192b(View view) {
        AbstractC6548j abstractC6548j = this.f25879b;
        return abstractC6548j != null ? abstractC6548j.mo5192b(view) : animationInterpolatorC6551b.m5213a(view, this.f25878a, this.f25880c);
    }
}
