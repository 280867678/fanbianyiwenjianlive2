package com.leochuan;

/* compiled from: PageSnapHelper.java */
/* loaded from: classes2.dex */
public class e extends c {
    @Override // com.leochuan.c, androidx.recyclerview.widget.RecyclerView.o
    public boolean onFling(int i, int i2) {
        ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) this.f7795a.getLayoutManager();
        int i3 = 0;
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
                if (this.f7796b.getFinalX() * viewPagerLayoutManager.h() > viewPagerLayoutManager.n) {
                    i3 = 1;
                }
                f.a(this.f7795a, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-g) - i3 : g + i3);
            }
            return true;
        }
        int g2 = viewPagerLayoutManager.g();
        if (this.f7796b.getFinalY() * viewPagerLayoutManager.h() > viewPagerLayoutManager.n) {
            i3 = 1;
        }
        f.a(this.f7795a, viewPagerLayoutManager, viewPagerLayoutManager.getReverseLayout() ? (-g2) - i3 : g2 + i3);
        return true;
    }
}
