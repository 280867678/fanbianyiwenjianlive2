package com.scwang.smartrefresh.layout.p394c;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smartrefresh.layout.p392a.ScrollBoundaryDecider;
import com.scwang.smartrefresh.layout.p397f.ScrollBoundaryUtil;

/* renamed from: com.scwang.smartrefresh.layout.c.d */
/* loaded from: classes.dex */
public class ScrollBoundaryDeciderAdapter implements ScrollBoundaryDecider {

    /* renamed from: a */
    public PointF f17735a;

    /* renamed from: b */
    public ScrollBoundaryDecider f17736b;

    /* renamed from: c */
    public boolean f17737c = true;

    @Override // com.scwang.smartrefresh.layout.p392a.ScrollBoundaryDecider
    /* renamed from: a */
    public boolean mo6505a(View view) {
        ScrollBoundaryDecider jVar = this.f17736b;
        if (jVar != null) {
            return jVar.mo6505a(view);
        }
        return ScrollBoundaryUtil.m6483a(view, this.f17735a);
    }

    @Override // com.scwang.smartrefresh.layout.p392a.ScrollBoundaryDecider
    /* renamed from: b */
    public boolean mo6504b(View view) {
        ScrollBoundaryDecider jVar = this.f17736b;
        if (jVar != null) {
            return jVar.mo6504b(view);
        }
        return ScrollBoundaryUtil.m6482a(view, this.f17735a, this.f17737c);
    }
}
