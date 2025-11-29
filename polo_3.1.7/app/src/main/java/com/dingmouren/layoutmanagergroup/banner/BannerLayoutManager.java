package com.dingmouren.layoutmanagergroup.banner;

import android.content.Context;
import android.os.Handler;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.LinearSmoothScroller;
import android.support.v7.widget.LinearSnapHelper;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;

/* loaded from: classes.dex */
public class BannerLayoutManager extends LinearLayoutManager {

    /* renamed from: b  reason: collision with root package name */
    public LinearSnapHelper f1226b;

    /* renamed from: c  reason: collision with root package name */
    public b f1227c;

    /* renamed from: d  reason: collision with root package name */
    public int f1228d;

    /* renamed from: e  reason: collision with root package name */
    public int f1229e;

    /* renamed from: f  reason: collision with root package name */
    public c f1230f;

    /* renamed from: g  reason: collision with root package name */
    public float f1231g;

    /* loaded from: classes.dex */
    public class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // android.support.v7.widget.LinearSmoothScroller
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return BannerLayoutManager.this.f1231g / displayMetrics.densityDpi;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(View view, int i2);
    }

    /* loaded from: classes.dex */
    public static class c extends Handler {
        public void a(boolean z) {
            throw null;
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f1226b.attachToRecyclerView(recyclerView);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
        this.f1230f.a(true);
        throw null;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i2) {
        super.onScrollStateChanged(i2);
        if (i2 == 0) {
            LinearSnapHelper linearSnapHelper = this.f1226b;
            if (linearSnapHelper != null) {
                View findSnapView = linearSnapHelper.findSnapView(this);
                this.f1229e = getPosition(findSnapView);
                b bVar = this.f1227c;
                if (bVar != null) {
                    bVar.a(findSnapView, this.f1229e % this.f1228d);
                }
                this.f1230f.a(true);
                throw null;
            }
        } else if (i2 == 1) {
            this.f1230f.a(false);
            throw null;
        }
    }

    public void setOnSelectedViewListener(b bVar) {
        this.f1227c = bVar;
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i2) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i2);
        startSmoothScroll(aVar);
    }
}
