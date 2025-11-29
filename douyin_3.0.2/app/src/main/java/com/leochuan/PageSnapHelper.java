package com.leochuan;

/* renamed from: com.leochuan.e */
/* loaded from: classes.dex */
public class PageSnapHelper extends CenterSnapHelper {
    @Override // com.leochuan.CenterSnapHelper, androidx.recyclerview.widget.RecyclerView.AbstractC0817i
    /* renamed from: a */
    public boolean mo11805a(int i, int i2) {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.f24837d.getLayoutManager();
        int i3 = 0;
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
            if (this.f24838e.getFinalY() * viewPagerLayoutManager.mo11895ad() > viewPagerLayoutManager.f24799N) {
                i3 = 1;
            }
            ScrollHelper.m11803a(this.f24837d, viewPagerLayoutManager, viewPagerLayoutManager.mo11852l() ? (-ar) - i3 : ar + i3);
            return true;
        } else if (viewPagerLayoutManager.f24794I != 0 || Math.abs(i) <= minFlingVelocity) {
            return true;
        } else {
            int ar2 = viewPagerLayoutManager.m11884ar();
            if (this.f24838e.getFinalX() * viewPagerLayoutManager.mo11895ad() > viewPagerLayoutManager.f24799N) {
                i3 = 1;
            }
            ScrollHelper.m11803a(this.f24837d, viewPagerLayoutManager, viewPagerLayoutManager.mo11852l() ? (-ar2) - i3 : ar2 + i3);
            return true;
        }
    }
}
