package com.limit.cache.p348ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p348ui.widget.CoverFlowLayoutManger;

/* renamed from: com.limit.cache.ui.widget.RecyclerCoverFlow */
/* loaded from: classes.dex */
public class RecyclerCoverFlow extends RecyclerView {

    /* renamed from: N0 */
    private float f25331N0;

    /* renamed from: O0 */
    private CoverFlowLayoutManger.C6462c f25332O0;

    public RecyclerCoverFlow(Context context) {
        super(context);
        m5356D1();
    }

    public RecyclerCoverFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5356D1();
    }

    public RecyclerCoverFlow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m5356D1();
    }

    /* renamed from: C1 */
    private void m5357C1() {
        if (this.f25332O0 == null) {
            this.f25332O0 = new CoverFlowLayoutManger.C6462c();
        }
    }

    /* renamed from: D1 */
    private void m5356D1() {
        m5357C1();
        setLayoutManager(this.f25332O0.m5421a());
        setChildrenDrawingOrderEnabled(true);
        setOverScrollMode(2);
    }

    /* renamed from: E1 */
    public void m5355E1() {
        m5357C1();
        this.f25332O0.m5420b();
        setLayoutManager(this.f25332O0.m5421a());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action == 2) {
                if ((motionEvent.getX() > this.f25331N0 && getCoverFlowLayout().m5436i2() == 0) || (motionEvent.getX() < this.f25331N0 && getCoverFlowLayout().m5436i2() == getCoverFlowLayout().m24649j0() - 1)) {
                    parent = getParent();
                    z = false;
                    parent.requestDisallowInterceptTouchEvent(z);
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f25331N0 = motionEvent.getX();
        parent = getParent();
        parent.requestDisallowInterceptTouchEvent(z);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int m5435j2 = getCoverFlowLayout().m5435j2(i2) - getCoverFlowLayout().m5436i2();
        if (m5435j2 >= 0) {
            i2 = (i - 1) - m5435j2;
        }
        if (i2 < 0) {
            return 0;
        }
        int i3 = i - 1;
        return i2 > i3 ? i3 : i2;
    }

    public CoverFlowLayoutManger getCoverFlowLayout() {
        return (CoverFlowLayoutManger) getLayoutManager();
    }

    public int getSelectedPos() {
        return getCoverFlowLayout().m5430o2();
    }

    public void setAlphaItem(boolean z) {
        m5357C1();
        this.f25332O0.m5419c(z);
        setLayoutManager(this.f25332O0.m5421a());
    }

    public void setFlatFlow(boolean z) {
        m5357C1();
        this.f25332O0.m5418d(z);
        setLayoutManager(this.f25332O0.m5421a());
    }

    public void setGreyItem(boolean z) {
        m5357C1();
        this.f25332O0.m5417e(z);
        setLayoutManager(this.f25332O0.m5421a());
    }

    public void setIntervalRatio(float f) {
        m5357C1();
        this.f25332O0.m5416f(f);
        setLayoutManager(this.f25332O0.m5421a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof CoverFlowLayoutManger) {
            super.setLayoutManager(layoutManager);
            return;
        }
        throw new IllegalArgumentException("The layout manager must be CoverFlowLayoutManger");
    }

    public void setOnItemSelectedListener(CoverFlowLayoutManger.AbstractC6463d abstractC6463d) {
        getCoverFlowLayout().m5424u2(abstractC6463d);
    }
}
