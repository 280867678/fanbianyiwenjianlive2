package com.one.cucumber.widget.rank;

import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.one.cucumber.widget.rank.ViewPagerLayoutManager;

/* loaded from: classes4.dex */
public class CenterSnapHelper extends RecyclerView.OnFlingListener {

    /* renamed from: a */
    RecyclerView f37941a;

    /* renamed from: b */
    Scroller f37942b;

    /* renamed from: c */
    private boolean f37943c = false;

    /* renamed from: d */
    private final RecyclerView.OnScrollListener f37944d = new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.widget.rank.CenterSnapHelper.1

        /* renamed from: a */
        boolean f37945a = false;

        @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) recyclerView.getLayoutManager();
            ViewPagerLayoutManager.AbstractC11101a aVar = viewPagerLayoutManager.f37993m;
            if (aVar != null) {
                aVar.m34641b(i);
            }
            if (i == 0 && this.f37945a) {
                this.f37945a = false;
                if (!CenterSnapHelper.this.f37943c) {
                    CenterSnapHelper.this.f37943c = true;
                    CenterSnapHelper.this.m34728a(viewPagerLayoutManager, aVar);
                    return;
                }
                CenterSnapHelper.this.f37943c = false;
            }
        }

        @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f37945a = true;
            }
        }
    };

    @Override // android.support.p022v7.widget.RecyclerView.OnFlingListener
    public boolean onFling(int i, int i2) {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.f37941a.getLayoutManager();
        if (viewPagerLayoutManager == null || this.f37941a.getAdapter() == null) {
            return false;
        }
        if (!viewPagerLayoutManager.m34648s() && (viewPagerLayoutManager.f37990j == viewPagerLayoutManager.m34655l() || viewPagerLayoutManager.f37990j == viewPagerLayoutManager.m34654m())) {
            return false;
        }
        int minFlingVelocity = this.f37941a.getMinFlingVelocity();
        this.f37942b.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (viewPagerLayoutManager.f37987g != 1 || Math.abs(i2) <= minFlingVelocity) {
            if (viewPagerLayoutManager.f37987g == 0 && Math.abs(i) > minFlingVelocity) {
                int q = viewPagerLayoutManager.m34650q();
                int finalX = (int) ((this.f37942b.getFinalX() / viewPagerLayoutManager.f37992l) / viewPagerLayoutManager.mo34663e());
                C11106b.m34620a(this.f37941a, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-q) - finalX : q + finalX);
            }
            return true;
        }
        int q2 = viewPagerLayoutManager.m34650q();
        int finalY = (int) ((this.f37942b.getFinalY() / viewPagerLayoutManager.f37992l) / viewPagerLayoutManager.mo34663e());
        C11106b.m34620a(this.f37941a, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-q2) - finalY : q2 + finalY);
        return true;
    }

    /* renamed from: a */
    public void m34731a(@AbstractC0209ag RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f37941a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m34727b();
            }
            this.f37941a = recyclerView;
            RecyclerView recyclerView3 = this.f37941a;
            if (recyclerView3 != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                if (layoutManager instanceof ViewPagerLayoutManager) {
                    m34732a();
                    this.f37942b = new Scroller(this.f37941a.getContext(), new DecelerateInterpolator());
                    ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
                    m34728a(viewPagerLayoutManager, viewPagerLayoutManager.f37993m);
                }
            }
        }
    }

    /* renamed from: a */
    void m34728a(ViewPagerLayoutManager viewPagerLayoutManager, ViewPagerLayoutManager.AbstractC11101a aVar) {
        int r = viewPagerLayoutManager.m34649r();
        if (r == 0) {
            this.f37943c = false;
        } else if (viewPagerLayoutManager.getOrientation() == 1) {
            this.f37941a.smoothScrollBy(0, r);
        } else {
            this.f37941a.smoothScrollBy(r, 0);
        }
        if (aVar != null) {
            aVar.m34642a(viewPagerLayoutManager.m34651p());
        }
    }

    /* renamed from: a */
    void m34732a() throws IllegalStateException {
        if (this.f37941a.getOnFlingListener() == null) {
            this.f37941a.addOnScrollListener(this.f37944d);
            this.f37941a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* renamed from: b */
    void m34727b() {
        this.f37941a.removeOnScrollListener(this.f37944d);
        this.f37941a.setOnFlingListener(null);
    }
}
