package com.leochuan;

/* renamed from: com.leochuan.e */
/* loaded from: classes2.dex */
public class PageSnapHelper extends CenterSnapHelper {
    @Override // com.leochuan.CenterSnapHelper, androidx.recyclerview.widget.RecyclerView.AbstractC0944h
    public boolean onFling(int i, int i2) {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.f27021d.getLayoutManager();
        int i3 = 0;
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
            if (this.f27022e.getFinalY() * viewPagerLayoutManager.mo14266e() > viewPagerLayoutManager.f26992s) {
                i3 = 1;
            }
            ScrollHelper.m14205a(this.f27021d, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-s) - i3 : s + i3);
            return true;
        } else if (viewPagerLayoutManager.f26987n != 0 || Math.abs(i) <= minFlingVelocity) {
            return true;
        } else {
            int s2 = viewPagerLayoutManager.m14251s();
            if (this.f27022e.getFinalX() * viewPagerLayoutManager.mo14266e() > viewPagerLayoutManager.f26992s) {
                i3 = 1;
            }
            ScrollHelper.m14205a(this.f27021d, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-s2) - i3 : s2 + i3);
            return true;
        }
    }
}
