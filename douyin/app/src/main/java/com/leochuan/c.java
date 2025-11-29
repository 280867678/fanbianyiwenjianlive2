package com.leochuan;

import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.leochuan.ViewPagerLayoutManager;

/* compiled from: CenterSnapHelper.java */
/* loaded from: classes2.dex */
public class c extends RecyclerView.o {

    /* renamed from: a  reason: collision with root package name */
    RecyclerView f7795a;

    /* renamed from: b  reason: collision with root package name */
    Scroller f7796b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7797c = false;

    /* renamed from: d  reason: collision with root package name */
    private final RecyclerView.q f7798d = new a();

    /* compiled from: CenterSnapHelper.java */
    /* loaded from: classes2.dex */
    class a extends RecyclerView.q {

        /* renamed from: a  reason: collision with root package name */
        boolean f7799a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) recyclerView.getLayoutManager();
            ViewPagerLayoutManager.a aVar = viewPagerLayoutManager.o;
            if (aVar != null) {
                aVar.onPageScrollStateChanged(i);
            }
            if (i == 0 && this.f7799a) {
                this.f7799a = false;
                if (!c.this.f7797c) {
                    c.this.f7797c = true;
                    c.this.a(viewPagerLayoutManager, aVar);
                    return;
                }
                c.this.f7797c = false;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f7799a = true;
            }
        }
    }

    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f7795a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                destroyCallbacks();
            }
            this.f7795a = recyclerView;
            RecyclerView recyclerView3 = this.f7795a;
            if (recyclerView3 != null) {
                RecyclerView.m layoutManager = recyclerView3.getLayoutManager();
                if (layoutManager instanceof ViewPagerLayoutManager) {
                    setupCallbacks();
                    this.f7796b = new Scroller(this.f7795a.getContext(), new DecelerateInterpolator());
                    ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
                    a(viewPagerLayoutManager, viewPagerLayoutManager.o);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void destroyCallbacks() {
        this.f7795a.removeOnScrollListener(this.f7798d);
        this.f7795a.setOnFlingListener(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean onFling(int i, int i2) {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.f7795a.getLayoutManager();
        if (viewPagerLayoutManager == null || this.f7795a.getAdapter() == null) {
            return false;
        }
        if (!viewPagerLayoutManager.k() && (viewPagerLayoutManager.g == viewPagerLayoutManager.l() || viewPagerLayoutManager.g == viewPagerLayoutManager.n())) {
            return false;
        }
        int minFlingVelocity = this.f7795a.getMinFlingVelocity();
        this.f7796b.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (viewPagerLayoutManager.f7790d != 1 || Math.abs(i2) <= minFlingVelocity) {
            if (viewPagerLayoutManager.f7790d == 0 && Math.abs(i) > minFlingVelocity) {
                int g = viewPagerLayoutManager.g();
                int finalX = (int) ((this.f7796b.getFinalX() / viewPagerLayoutManager.n) / viewPagerLayoutManager.h());
                f.a(this.f7795a, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-g) - finalX : g + finalX);
            }
            return true;
        }
        int g2 = viewPagerLayoutManager.g();
        int finalY = (int) ((this.f7796b.getFinalY() / viewPagerLayoutManager.n) / viewPagerLayoutManager.h());
        f.a(this.f7795a, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-g2) - finalY : g2 + finalY);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setupCallbacks() throws IllegalStateException {
        if (this.f7795a.getOnFlingListener() == null) {
            this.f7795a.addOnScrollListener(this.f7798d);
            this.f7795a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ViewPagerLayoutManager viewPagerLayoutManager, ViewPagerLayoutManager.a aVar) {
        int o = viewPagerLayoutManager.o();
        if (o == 0) {
            this.f7797c = false;
        } else if (viewPagerLayoutManager.getOrientation() == 1) {
            this.f7795a.smoothScrollBy(0, o);
        } else {
            this.f7795a.smoothScrollBy(o, 0);
        }
        if (aVar != null) {
            aVar.onPageSelected(viewPagerLayoutManager.f());
        }
    }
}
