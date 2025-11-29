package com.wasai.apk.view;

import android.graphics.PointF;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.LinearSmoothScroller;
import android.support.p036v7.widget.RecyclerView;
import android.util.DisplayMetrics;

/* loaded from: classes2.dex */
public class ScrollLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private float f23307a;

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0678u uVar, int i) {
        LinearSmoothScroller atVar = new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.wasai.apk.view.ScrollLinearLayoutManager.1
            @Override // android.support.p036v7.widget.RecyclerView.AbstractC0675t
            /* renamed from: d */
            public PointF mo3627d(int i2) {
                return ScrollLinearLayoutManager.this.computeScrollVectorForPosition(i2);
            }

            @Override // android.support.p036v7.widget.LinearSmoothScroller
            /* renamed from: a */
            protected float mo3539a(DisplayMetrics displayMetrics) {
                return ScrollLinearLayoutManager.this.f23307a / displayMetrics.density;
            }
        };
        atVar.m22671c(i);
        startSmoothScroll(atVar);
    }
}
