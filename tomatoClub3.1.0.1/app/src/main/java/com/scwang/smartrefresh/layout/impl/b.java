package com.scwang.smartrefresh.layout.impl;

import android.graphics.PointF;
import android.view.View;

/* compiled from: ScrollBoundaryDeciderAdapter.java */
/* loaded from: classes2.dex */
public class b implements zm {
    public PointF a;
    public zm b;
    public boolean c = true;

    @Override // defpackage.zm
    public boolean a(View view) {
        zm zmVar = this.b;
        if (zmVar != null) {
            return zmVar.a(view);
        }
        return jn.a(view, this.a);
    }

    @Override // defpackage.zm
    public boolean b(View view) {
        zm zmVar = this.b;
        if (zmVar != null) {
            return zmVar.b(view);
        }
        return jn.a(view, this.a, this.c);
    }
}
