package android.support.p019v4.view;

import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v4.view.NestedScrollingParentHelper */
/* loaded from: classes3.dex */
public class NestedScrollingParentHelper {
    private int mNestedScrollAxes;
    private final ViewGroup mViewGroup;

    public NestedScrollingParentHelper(@AbstractC0208af ViewGroup viewGroup) {
        this.mViewGroup = viewGroup;
    }

    public void onNestedScrollAccepted(@AbstractC0208af View view, @AbstractC0208af View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    public void onNestedScrollAccepted(@AbstractC0208af View view, @AbstractC0208af View view2, int i, int i2) {
        this.mNestedScrollAxes = i;
    }

    public int getNestedScrollAxes() {
        return this.mNestedScrollAxes;
    }

    public void onStopNestedScroll(@AbstractC0208af View view) {
        onStopNestedScroll(view, 0);
    }

    public void onStopNestedScroll(@AbstractC0208af View view, int i) {
        this.mNestedScrollAxes = 0;
    }
}
