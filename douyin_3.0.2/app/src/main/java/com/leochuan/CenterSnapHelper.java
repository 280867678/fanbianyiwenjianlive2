package com.leochuan;

import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.leochuan.ViewPagerLayoutManager;

/* renamed from: com.leochuan.c */
/* loaded from: classes.dex */
public class CenterSnapHelper extends RecyclerView.AbstractC0817i {

    /* renamed from: a */
    private boolean f24835a = false;

    /* renamed from: b */
    private final RecyclerView.AbstractC0819k f24836b = new RecyclerView.AbstractC0819k() { // from class: com.leochuan.c.1

        /* renamed from: a */
        boolean f24839a = false;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo9905a(RecyclerView recyclerView, int i) {
            super.mo9905a(recyclerView, i);
            ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) recyclerView.getLayoutManager();
            ViewPagerLayoutManager.AbstractC4354a aVar = viewPagerLayoutManager.f24800O;
            if (aVar != null) {
                aVar.m11841b(i);
            }
            if (i == 0 && this.f24839a) {
                this.f24839a = false;
                if (!CenterSnapHelper.this.f24835a) {
                    CenterSnapHelper.this.f24835a = true;
                    CenterSnapHelper.this.m11828a(viewPagerLayoutManager, aVar);
                    return;
                }
                CenterSnapHelper.this.f24835a = false;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo8132a(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f24839a = true;
            }
        }
    };

    /* renamed from: d */
    RecyclerView f24837d;

    /* renamed from: e */
    Scroller f24838e;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0817i
    /* renamed from: a */
    public boolean mo11805a(int i, int i2) {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.f24837d.getLayoutManager();
        if (viewPagerLayoutManager == null || this.f24837d.getAdapter() == null) {
            return false;
        }
        if (!viewPagerLayoutManager.m11882at() && (viewPagerLayoutManager.f24797L == viewPagerLayoutManager.m11887ao() || viewPagerLayoutManager.f24797L == viewPagerLayoutManager.m11886ap())) {
            return false;
        }
        int minFlingVelocity = this.f24837d.getMinFlingVelocity();
        this.f24838e.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (viewPagerLayoutManager.f24794I == 1 && Math.abs(i2) > minFlingVelocity) {
            int ar = viewPagerLayoutManager.m11884ar();
            int finalY = (int) ((this.f24838e.getFinalY() / viewPagerLayoutManager.f24799N) / viewPagerLayoutManager.mo11895ad());
            ScrollHelper.m11803a(this.f24837d, viewPagerLayoutManager, viewPagerLayoutManager.mo11852l() ? (-ar) - finalY : ar + finalY);
            return true;
        } else if (viewPagerLayoutManager.f24794I != 0 || Math.abs(i) <= minFlingVelocity) {
            return true;
        } else {
            int ar2 = viewPagerLayoutManager.m11884ar();
            int finalX = (int) ((this.f24838e.getFinalX() / viewPagerLayoutManager.f24799N) / viewPagerLayoutManager.mo11895ad());
            ScrollHelper.m11803a(this.f24837d, viewPagerLayoutManager, viewPagerLayoutManager.mo11852l() ? (-ar2) - finalX : ar2 + finalX);
            return true;
        }
    }

    /* renamed from: a */
    public void mo11829a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f24837d;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                mo11830a();
            }
            this.f24837d = recyclerView;
            RecyclerView recyclerView3 = this.f24837d;
            if (recyclerView3 != null) {
                RecyclerView.AbstractC0811g layoutManager = recyclerView3.getLayoutManager();
                if (layoutManager instanceof ViewPagerLayoutManager) {
                    m11825d();
                    this.f24838e = new Scroller(this.f24837d.getContext(), new DecelerateInterpolator());
                    ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
                    m11828a(viewPagerLayoutManager, viewPagerLayoutManager.f24800O);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11828a(ViewPagerLayoutManager viewPagerLayoutManager, ViewPagerLayoutManager.AbstractC4354a aVar) {
        int as = viewPagerLayoutManager.m11883as();
        if (as == 0) {
            this.f24835a = false;
        } else if (viewPagerLayoutManager.mo11854k() == 1) {
            this.f24837d.m32951b(0, as);
        } else {
            this.f24837d.m32951b(as, 0);
        }
        if (aVar != null) {
            aVar.m11842a(viewPagerLayoutManager.m11885aq());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m11825d() throws IllegalStateException {
        if (this.f24837d.getOnFlingListener() == null) {
            this.f24837d.mo9914a(this.f24836b);
            this.f24837d.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo11830a() {
        this.f24837d.m32944b(this.f24836b);
        this.f24837d.setOnFlingListener(null);
    }
}
