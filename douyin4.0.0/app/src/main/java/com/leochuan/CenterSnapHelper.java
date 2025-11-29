package com.leochuan;

import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.leochuan.ViewPagerLayoutManager;

/* renamed from: com.leochuan.c */
/* loaded from: classes2.dex */
public class CenterSnapHelper extends RecyclerView.AbstractC0944h {

    /* renamed from: a */
    private boolean f27019a = false;

    /* renamed from: b */
    private final RecyclerView.AbstractC0946j f27020b = new RecyclerView.AbstractC0946j() { // from class: com.leochuan.c.1

        /* renamed from: a */
        boolean f27023a = false;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) recyclerView.getLayoutManager();
            ViewPagerLayoutManager.AbstractC4743a aVar = viewPagerLayoutManager.f26993t;
            if (aVar != null) {
                aVar.m14242b(i);
            }
            if (i == 0 && this.f27023a) {
                this.f27023a = false;
                if (!CenterSnapHelper.this.f27019a) {
                    CenterSnapHelper.this.f27019a = true;
                    CenterSnapHelper.this.m14229a(viewPagerLayoutManager, aVar);
                    return;
                }
                CenterSnapHelper.this.f27019a = false;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f27023a = true;
            }
        }
    };

    /* renamed from: d */
    RecyclerView f27021d;

    /* renamed from: e */
    Scroller f27022e;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0944h
    public boolean onFling(int i, int i2) {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.f27021d.getLayoutManager();
        if (viewPagerLayoutManager == null || this.f27021d.getAdapter() == null) {
            return false;
        }
        if (!viewPagerLayoutManager.m14249u() && (viewPagerLayoutManager.f26990q == viewPagerLayoutManager.m14254p() || viewPagerLayoutManager.f26990q == viewPagerLayoutManager.m14253q())) {
            return false;
        }
        int minFlingVelocity = this.f27021d.getMinFlingVelocity();
        this.f27022e.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (viewPagerLayoutManager.f26987n == 1 && Math.abs(i2) > minFlingVelocity) {
            int s = viewPagerLayoutManager.m14251s();
            int finalY = (int) ((this.f27022e.getFinalY() / viewPagerLayoutManager.f26992s) / viewPagerLayoutManager.mo14266e());
            ScrollHelper.m14205a(this.f27021d, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-s) - finalY : s + finalY);
            return true;
        } else if (viewPagerLayoutManager.f26987n != 0 || Math.abs(i) <= minFlingVelocity) {
            return true;
        } else {
            int s2 = viewPagerLayoutManager.m14251s();
            int finalX = (int) ((this.f27022e.getFinalX() / viewPagerLayoutManager.f26992s) / viewPagerLayoutManager.mo14266e());
            ScrollHelper.m14205a(this.f27021d, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-s2) - finalX : s2 + finalX);
            return true;
        }
    }

    /* renamed from: a */
    public void mo14230a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f27021d;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                mo14231a();
            }
            this.f27021d = recyclerView;
            RecyclerView recyclerView3 = this.f27021d;
            if (recyclerView3 != null) {
                RecyclerView.AbstractC0938f layoutManager = recyclerView3.getLayoutManager();
                if (layoutManager instanceof ViewPagerLayoutManager) {
                    m14226d();
                    this.f27022e = new Scroller(this.f27021d.getContext(), new DecelerateInterpolator());
                    ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
                    m14229a(viewPagerLayoutManager, viewPagerLayoutManager.f26993t);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14229a(ViewPagerLayoutManager viewPagerLayoutManager, ViewPagerLayoutManager.AbstractC4743a aVar) {
        int t = viewPagerLayoutManager.m14250t();
        if (t == 0) {
            this.f27019a = false;
        } else if (viewPagerLayoutManager.getOrientation() == 1) {
            this.f27021d.smoothScrollBy(0, t);
        } else {
            this.f27021d.smoothScrollBy(t, 0);
        }
        if (aVar != null) {
            aVar.m14243a(viewPagerLayoutManager.m14252r());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m14226d() throws IllegalStateException {
        if (this.f27021d.getOnFlingListener() == null) {
            this.f27021d.addOnScrollListener(this.f27020b);
            this.f27021d.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo14231a() {
        this.f27021d.removeOnScrollListener(this.f27020b);
        this.f27021d.setOnFlingListener(null);
    }
}
