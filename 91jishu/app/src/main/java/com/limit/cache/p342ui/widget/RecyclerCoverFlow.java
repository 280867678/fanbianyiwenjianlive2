package com.limit.cache.p342ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p342ui.widget.CoverFlowLayoutManger;

/* renamed from: com.limit.cache.ui.widget.RecyclerCoverFlow */
/* loaded from: classes.dex */
public class RecyclerCoverFlow extends RecyclerView {

    /* renamed from: N0 */
    private float f24585N0;

    /* renamed from: O0 */
    private CoverFlowLayoutManger.C6121c f24586O0;

    public RecyclerCoverFlow(Context context) {
        super(context);
        m5226C1();
    }

    public RecyclerCoverFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5226C1();
    }

    public RecyclerCoverFlow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m5226C1();
    }

    /* renamed from: B1 */
    private void m5227B1() {
        if (this.f24586O0 == null) {
            this.f24586O0 = new CoverFlowLayoutManger.C6121c();
        }
    }

    /* renamed from: C1 */
    private void m5226C1() {
        m5227B1();
        setLayoutManager(this.f24586O0.m5290a());
        setChildrenDrawingOrderEnabled(true);
        setOverScrollMode(2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action == 2) {
                if ((motionEvent.getX() > this.f24585N0 && getCoverFlowLayout().m5305i2() == 0) || (motionEvent.getX() < this.f24585N0 && getCoverFlowLayout().m5305i2() == getCoverFlowLayout().m23615j0() - 1)) {
                    parent = getParent();
                    z = false;
                    parent.requestDisallowInterceptTouchEvent(z);
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f24585N0 = motionEvent.getX();
        parent = getParent();
        parent.requestDisallowInterceptTouchEvent(z);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int m5304j2 = getCoverFlowLayout().m5304j2(i2) - getCoverFlowLayout().m5305i2();
        if (m5304j2 >= 0) {
            i2 = (i - 1) - m5304j2;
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
        return getCoverFlowLayout().m5299o2();
    }

    public void setAlphaItem(boolean z) {
        m5227B1();
        this.f24586O0.m5289b(z);
        setLayoutManager(this.f24586O0.m5290a());
    }

    public void setFlatFlow(boolean z) {
        m5227B1();
        this.f24586O0.m5288c(z);
        setLayoutManager(this.f24586O0.m5290a());
    }

    public void setGreyItem(boolean z) {
        m5227B1();
        this.f24586O0.m5287d(z);
        setLayoutManager(this.f24586O0.m5290a());
    }

    public void setIntervalRatio(float f) {
        m5227B1();
        this.f24586O0.m5286e(f);
        setLayoutManager(this.f24586O0.m5290a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof CoverFlowLayoutManger) {
            super.setLayoutManager(layoutManager);
            return;
        }
        throw new IllegalArgumentException("The layout manager must be CoverFlowLayoutManger");
    }

    public void setOnItemSelectedListener(CoverFlowLayoutManger.AbstractC6122d abstractC6122d) {
        getCoverFlowLayout().m5293u2(abstractC6122d);
    }
}
