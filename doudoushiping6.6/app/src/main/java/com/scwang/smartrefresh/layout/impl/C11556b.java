package com.scwang.smartrefresh.layout.impl;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smartrefresh.layout.p316a.AbstractC11537k;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;

/* renamed from: com.scwang.smartrefresh.layout.impl.b */
/* loaded from: classes4.dex */
public class C11556b implements AbstractC11537k {

    /* renamed from: a */
    public PointF f39631a;

    /* renamed from: b */
    public AbstractC11537k f39632b;

    /* renamed from: c */
    public boolean f39633c = true;

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11537k
    /* renamed from: a */
    public boolean mo33256a(View view) {
        AbstractC11537k kVar = this.f39632b;
        if (kVar != null) {
            return kVar.mo33256a(view);
        }
        return animationInterpolatorC11547b.m33312a(view, this.f39631a);
    }

    @Override // com.scwang.smartrefresh.layout.p316a.AbstractC11537k
    /* renamed from: b */
    public boolean mo33255b(View view) {
        AbstractC11537k kVar = this.f39632b;
        if (kVar != null) {
            return kVar.mo33255b(view);
        }
        return animationInterpolatorC11547b.m33311a(view, this.f39631a, this.f39633c);
    }
}
