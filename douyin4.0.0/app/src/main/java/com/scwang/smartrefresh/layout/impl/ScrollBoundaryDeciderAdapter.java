package com.scwang.smartrefresh.layout.impl;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smartrefresh.layout.p317a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p319c.ScrollBoundaryUtil;

/* renamed from: com.scwang.smartrefresh.layout.impl.b */
/* loaded from: classes2.dex */
public class ScrollBoundaryDeciderAdapter implements ScrollBoundaryDecider {

    /* renamed from: a */
    public PointF f33566a;

    /* renamed from: b */
    public ScrollBoundaryDecider f33567b;

    /* renamed from: c */
    public boolean f33568c = true;

    @Override // com.scwang.smartrefresh.layout.p317a.ScrollBoundaryDecider
    /* renamed from: a */
    public boolean mo5741a(View view) {
        ScrollBoundaryDecider kVar = this.f33567b;
        if (kVar != null) {
            return kVar.mo5741a(view);
        }
        return ScrollBoundaryUtil.m5798a(view, this.f33566a);
    }

    @Override // com.scwang.smartrefresh.layout.p317a.ScrollBoundaryDecider
    /* renamed from: b */
    public boolean mo5740b(View view) {
        ScrollBoundaryDecider kVar = this.f33567b;
        if (kVar != null) {
            return kVar.mo5740b(view);
        }
        return ScrollBoundaryUtil.m5797a(view, this.f33566a, this.f33568c);
    }
}
