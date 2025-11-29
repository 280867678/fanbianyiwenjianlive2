package android.support.p019v4.view;

import android.support.annotation.AbstractC0208af;
import android.view.View;

/* renamed from: android.support.v4.view.NestedScrollingParent */
/* loaded from: classes3.dex */
public interface NestedScrollingParent {
    int getNestedScrollAxes();

    boolean onNestedFling(@AbstractC0208af View view, float f, float f2, boolean z);

    boolean onNestedPreFling(@AbstractC0208af View view, float f, float f2);

    void onNestedPreScroll(@AbstractC0208af View view, int i, int i2, @AbstractC0208af int[] iArr);

    void onNestedScroll(@AbstractC0208af View view, int i, int i2, int i3, int i4);

    void onNestedScrollAccepted(@AbstractC0208af View view, @AbstractC0208af View view2, int i);

    boolean onStartNestedScroll(@AbstractC0208af View view, @AbstractC0208af View view2, int i);

    void onStopNestedScroll(@AbstractC0208af View view);
}
