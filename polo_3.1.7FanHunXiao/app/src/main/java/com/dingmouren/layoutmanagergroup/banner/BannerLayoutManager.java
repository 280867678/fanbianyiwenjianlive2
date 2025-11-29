package com.dingmouren.layoutmanagergroup.banner;

import android.content.Context;
import android.os.Handler;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.LinearSmoothScroller;
import android.support.p004v7.widget.LinearSnapHelper;
import android.support.p004v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;

/* loaded from: classes.dex */
public class BannerLayoutManager extends LinearLayoutManager {

    /* renamed from: b */
    public LinearSnapHelper f1973b;

    /* renamed from: c */
    public AbstractC0929b f1974c;

    /* renamed from: d */
    public int f1975d;

    /* renamed from: e */
    public int f1976e;

    /* renamed from: f */
    public HandlerC0930c f1977f;

    /* renamed from: g */
    public float f1978g;

    /* renamed from: com.dingmouren.layoutmanagergroup.banner.BannerLayoutManager$a */
    /* loaded from: classes.dex */
    public class C0928a extends LinearSmoothScroller {
        public C0928a(Context context) {
            super(context);
        }

        @Override // android.support.p004v7.widget.LinearSmoothScroller
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return BannerLayoutManager.this.f1978g / displayMetrics.densityDpi;
        }
    }

    /* renamed from: com.dingmouren.layoutmanagergroup.banner.BannerLayoutManager$b */
    /* loaded from: classes.dex */
    public interface AbstractC0929b {
        /* renamed from: a */
        void m19935a(View view, int i);
    }

    /* renamed from: com.dingmouren.layoutmanagergroup.banner.BannerLayoutManager$c */
    /* loaded from: classes.dex */
    public static class HandlerC0930c extends Handler {
        /* renamed from: a */
        public void m19934a(boolean z) {
            throw null;
        }
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f1973b.attachToRecyclerView(recyclerView);
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
        this.f1977f.m19934a(true);
        throw null;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0) {
            LinearSnapHelper linearSnapHelper = this.f1973b;
            if (linearSnapHelper != null) {
                View findSnapView = linearSnapHelper.findSnapView(this);
                this.f1976e = getPosition(findSnapView);
                AbstractC0929b bVar = this.f1974c;
                if (bVar != null) {
                    bVar.m19935a(findSnapView, this.f1976e % this.f1975d);
                }
                this.f1977f.m19934a(true);
                throw null;
            }
        } else if (i == 1) {
            this.f1977f.m19934a(false);
            throw null;
        }
    }

    public void setOnSelectedViewListener(AbstractC0929b bVar) {
        this.f1974c = bVar;
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        C0928a aVar = new C0928a(recyclerView.getContext());
        aVar.setTargetPosition(i);
        startSmoothScroll(aVar);
    }
}
