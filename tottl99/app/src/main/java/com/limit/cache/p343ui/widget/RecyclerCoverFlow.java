package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.limit.cache.p343ui.widget.CoverFlowLayoutManger;

/* renamed from: com.limit.cache.ui.widget.RecyclerCoverFlow */
/* loaded from: classes.dex */
public class RecyclerCoverFlow extends RecyclerView {

    /* renamed from: N0 */
    private float f22433N0;

    /* renamed from: O0 */
    private CoverFlowLayoutManger.C6094c f22434O0;

    public RecyclerCoverFlow(Context context) {
        super(context);
        m26719C1();
    }

    public RecyclerCoverFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m26719C1();
    }

    public RecyclerCoverFlow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m26719C1();
    }

    /* renamed from: B1 */
    private void m26718B1() {
        if (this.f22434O0 == null) {
            this.f22434O0 = new CoverFlowLayoutManger.C6094c();
        }
    }

    /* renamed from: C1 */
    private void m26719C1() {
        m26718B1();
        setLayoutManager(this.f22434O0.mo21792a());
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
                if ((motionEvent.getX() > this.f22433N0 && getCoverFlowLayout().mo21783i2() == 0) || (motionEvent.getX() < this.f22433N0 && getCoverFlowLayout().mo21783i2() == getCoverFlowLayout().mo3983j0() - 1)) {
                    parent = getParent();
                    z = false;
                    parent.requestDisallowInterceptTouchEvent(z);
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f22433N0 = motionEvent.getX();
        parent = getParent();
        parent.requestDisallowInterceptTouchEvent(z);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int mo21784j2 = getCoverFlowLayout().mo21784j2(i2) - getCoverFlowLayout().mo21783i2();
        if (mo21784j2 >= 0) {
            i2 = (i - 1) - mo21784j2;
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
        return getCoverFlowLayout().mo21785o2();
    }

    public void setAlphaItem(boolean z) {
        m26718B1();
        this.f22434O0.mo21793b(z);
        setLayoutManager(this.f22434O0.mo21792a());
    }

    public void setFlatFlow(boolean z) {
        m26718B1();
        this.f22434O0.mo21794c(z);
        setLayoutManager(this.f22434O0.mo21792a());
    }

    public void setGreyItem(boolean z) {
        m26718B1();
        this.f22434O0.mo21795d(z);
        setLayoutManager(this.f22434O0.mo21792a());
    }

    public void setIntervalRatio(float f) {
        m26718B1();
        this.f22434O0.mo21796e(f);
        setLayoutManager(this.f22434O0.mo21792a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof CoverFlowLayoutManger) {
            super.setLayoutManager(layoutManager);
            return;
        }
        throw new IllegalArgumentException("The layout manager must be CoverFlowLayoutManger");
    }

    public void setOnItemSelectedListener(CoverFlowLayoutManger.AbstractC6095d abstractC6095d) {
        getCoverFlowLayout().mo21786u2(abstractC6095d);
    }
}
