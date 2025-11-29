package com.wasai.apk.view.banner;

import android.content.Context;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.LinearSmoothScroller;
import android.support.p036v7.widget.RecyclerView;
import android.util.DisplayMetrics;

/* loaded from: classes2.dex */
public class BannerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private float f23314a;

    public BannerLayoutManager(Context context) {
        this(context, 0, false);
        setItemPrefetchEnabled(false);
    }

    public BannerLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        this.f23314a = 75.0f;
        setItemPrefetchEnabled(false);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public RecyclerView.C0663j generateDefaultLayoutParams() {
        return new RecyclerView.C0663j(-1, -1);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0678u uVar, int i) {
        LinearSmoothScroller atVar = new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.wasai.apk.view.banner.BannerLayoutManager.1
            @Override // android.support.p036v7.widget.LinearSmoothScroller
            /* renamed from: a */
            protected float mo3539a(DisplayMetrics displayMetrics) {
                return BannerLayoutManager.this.f23314a / displayMetrics.densityDpi;
            }
        };
        atVar.m22671c(i);
        startSmoothScroll(atVar);
    }
}
