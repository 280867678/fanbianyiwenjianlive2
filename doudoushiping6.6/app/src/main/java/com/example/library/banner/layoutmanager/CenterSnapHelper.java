package com.example.library.banner.layoutmanager;

import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.example.library.banner.layoutmanager.BannerLayoutManager;

/* loaded from: classes2.dex */
public class CenterSnapHelper extends RecyclerView.OnFlingListener {

    /* renamed from: a */
    RecyclerView f13485a;

    /* renamed from: b */
    Scroller f13486b;

    /* renamed from: c */
    private boolean f13487c = false;

    /* renamed from: d */
    private final RecyclerView.OnScrollListener f13488d = new RecyclerView.OnScrollListener() { // from class: com.example.library.banner.layoutmanager.CenterSnapHelper.1

        /* renamed from: a */
        boolean f13489a = false;

        @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            BannerLayoutManager bannerLayoutManager = (BannerLayoutManager) recyclerView.getLayoutManager();
            BannerLayoutManager.AbstractC4638a aVar = bannerLayoutManager.f13470m;
            if (aVar != null) {
                aVar.m55254b(i);
            }
            if (i == 0 && this.f13489a) {
                this.f13489a = false;
                if (!CenterSnapHelper.this.f13487c) {
                    CenterSnapHelper.this.f13487c = true;
                    CenterSnapHelper.this.m55251a(bannerLayoutManager, aVar);
                    return;
                }
                CenterSnapHelper.this.f13487c = false;
            }
        }

        @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f13489a = true;
            }
        }
    };

    @Override // android.support.p022v7.widget.RecyclerView.OnFlingListener
    public boolean onFling(int i, int i2) {
        BannerLayoutManager bannerLayoutManager = (BannerLayoutManager) this.f13485a.getLayoutManager();
        if (bannerLayoutManager == null || this.f13485a.getAdapter() == null) {
            return false;
        }
        if (!bannerLayoutManager.m55268p() && (bannerLayoutManager.f13467j == bannerLayoutManager.m55274j() || bannerLayoutManager.f13467j == bannerLayoutManager.m55273k())) {
            return false;
        }
        int minFlingVelocity = this.f13485a.getMinFlingVelocity();
        this.f13486b.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (bannerLayoutManager.f13464g != 1 || Math.abs(i2) <= minFlingVelocity) {
            if (bannerLayoutManager.f13464g == 0 && Math.abs(i) > minFlingVelocity) {
                int n = bannerLayoutManager.m55270n();
                int finalX = (int) ((this.f13486b.getFinalX() / bannerLayoutManager.f13469l) / bannerLayoutManager.m55308a());
                this.f13485a.smoothScrollToPosition(bannerLayoutManager.m55280f() ? n - finalX : n + finalX);
            }
            return true;
        }
        int n2 = bannerLayoutManager.m55270n();
        int finalY = (int) ((this.f13486b.getFinalY() / bannerLayoutManager.f13469l) / bannerLayoutManager.m55308a());
        this.f13485a.smoothScrollToPosition(bannerLayoutManager.m55280f() ? n2 - finalY : n2 + finalY);
        return true;
    }

    /* renamed from: a */
    public void m55252a(@AbstractC0209ag RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f13485a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m55248b();
            }
            this.f13485a = recyclerView;
            RecyclerView recyclerView3 = this.f13485a;
            if (recyclerView3 != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
                if (layoutManager instanceof BannerLayoutManager) {
                    m55253a();
                    this.f13486b = new Scroller(this.f13485a.getContext(), new DecelerateInterpolator());
                    BannerLayoutManager bannerLayoutManager = (BannerLayoutManager) layoutManager;
                    m55251a(bannerLayoutManager, bannerLayoutManager.f13470m);
                }
            }
        }
    }

    /* renamed from: a */
    void m55251a(BannerLayoutManager bannerLayoutManager, BannerLayoutManager.AbstractC4638a aVar) {
        int o = bannerLayoutManager.m55269o();
        if (o == 0) {
            this.f13487c = false;
        } else if (bannerLayoutManager.m55289d() == 1) {
            this.f13485a.smoothScrollBy(0, o);
        } else {
            this.f13485a.smoothScrollBy(o, 0);
        }
        if (aVar != null) {
            aVar.m55255a(bannerLayoutManager.m55270n());
        }
    }

    /* renamed from: a */
    void m55253a() throws IllegalStateException {
        if (this.f13485a.getOnFlingListener() == null) {
            this.f13485a.addOnScrollListener(this.f13488d);
            this.f13485a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    /* renamed from: b */
    void m55248b() {
        this.f13485a.removeOnScrollListener(this.f13488d);
        this.f13485a.setOnFlingListener(null);
    }
}
