package com.scwang.smart.refresh.layout.simple;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smart.refresh.layout.p355d.AbstractC6179j;
import com.scwang.smart.refresh.layout.p356e.animationInterpolatorC6182b;

/* renamed from: com.scwang.smart.refresh.layout.simple.a */
/* loaded from: classes.dex */
public class C6183a implements AbstractC6179j {

    /* renamed from: a */
    public PointF f22968a;

    /* renamed from: b */
    public AbstractC6179j f22969b;

    /* renamed from: c */
    public boolean f22970c = true;

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6179j
    /* renamed from: a */
    public boolean mo22444a(View view) {
        AbstractC6179j abstractC6179j = this.f22969b;
        return abstractC6179j != null ? abstractC6179j.mo22444a(view) : animationInterpolatorC6182b.m26902b(view, this.f22968a);
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6179j
    /* renamed from: b */
    public boolean mo22445b(View view) {
        AbstractC6179j abstractC6179j = this.f22969b;
        return abstractC6179j != null ? abstractC6179j.mo22445b(view) : animationInterpolatorC6182b.m26901a(view, this.f22968a, this.f22970c);
    }
}
