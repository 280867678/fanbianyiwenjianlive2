package com.scwang.smart.refresh.layout.simple;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;
import com.scwang.smart.refresh.layout.util.SmartUtil;

/* loaded from: classes2.dex */
public class SimpleBoundaryDecider implements ScrollBoundaryDecider {

    /* renamed from: a */
    public PointF f32879a;

    /* renamed from: b */
    public ScrollBoundaryDecider f32880b;

    /* renamed from: c */
    public boolean f32881c = true;

    @Override // com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider
    /* renamed from: a */
    public boolean mo8503a(View view) {
        ScrollBoundaryDecider scrollBoundaryDecider = this.f32880b;
        if (scrollBoundaryDecider != null) {
            return scrollBoundaryDecider.mo8503a(view);
        }
        return SmartUtil.m8476a(view, this.f32879a);
    }

    @Override // com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider
    /* renamed from: b */
    public boolean mo8502b(View view) {
        ScrollBoundaryDecider scrollBoundaryDecider = this.f32880b;
        if (scrollBoundaryDecider != null) {
            return scrollBoundaryDecider.mo8502b(view);
        }
        return SmartUtil.m8475a(view, this.f32879a, this.f32881c);
    }
}
