package com.scwang.smartrefresh.layout.impl;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smartrefresh.layout.p288a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p290c.ScrollBoundaryUtil;

/* renamed from: com.scwang.smartrefresh.layout.impl.b */
/* loaded from: classes2.dex */
public class ScrollBoundaryDeciderAdapter implements ScrollBoundaryDecider {

    /* renamed from: a */
    public PointF f29933a;

    /* renamed from: b */
    public ScrollBoundaryDecider f29934b;

    /* renamed from: c */
    public boolean f29935c = true;

    @Override // com.scwang.smartrefresh.layout.p288a.ScrollBoundaryDecider
    /* renamed from: a */
    public boolean mo5820a(View view) {
        ScrollBoundaryDecider kVar = this.f29934b;
        if (kVar != null) {
            return kVar.mo5820a(view);
        }
        return ScrollBoundaryUtil.m5877a(view, this.f29933a);
    }

    @Override // com.scwang.smartrefresh.layout.p288a.ScrollBoundaryDecider
    /* renamed from: b */
    public boolean mo5819b(View view) {
        ScrollBoundaryDecider kVar = this.f29934b;
        if (kVar != null) {
            return kVar.mo5819b(view);
        }
        return ScrollBoundaryUtil.m5876a(view, this.f29933a, this.f29935c);
    }
}
