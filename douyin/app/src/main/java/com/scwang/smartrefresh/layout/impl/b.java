package com.scwang.smartrefresh.layout.impl;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smartrefresh.layout.b.k;
import com.scwang.smartrefresh.layout.d.d;

/* compiled from: ScrollBoundaryDeciderAdapter.java */
/* loaded from: classes2.dex */
public class b implements k {

    /* renamed from: a  reason: collision with root package name */
    public PointF f9436a;

    /* renamed from: b  reason: collision with root package name */
    public k f9437b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9438c = true;

    @Override // com.scwang.smartrefresh.layout.b.k
    public boolean a(View view) {
        k kVar = this.f9437b;
        if (kVar != null) {
            return kVar.a(view);
        }
        return d.a(view, this.f9436a);
    }

    @Override // com.scwang.smartrefresh.layout.b.k
    public boolean b(View view) {
        k kVar = this.f9437b;
        if (kVar != null) {
            return kVar.b(view);
        }
        return d.a(view, this.f9436a, this.f9438c);
    }
}
