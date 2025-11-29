package android.support.p019v4.view;

import android.support.annotation.AbstractC0208af;
import android.view.View;

/* renamed from: android.support.v4.view.NestedScrollingParent2 */
/* loaded from: classes3.dex */
public interface NestedScrollingParent2 extends NestedScrollingParent {
    void onNestedPreScroll(@AbstractC0208af View view, int i, int i2, @AbstractC0208af int[] iArr, int i3);

    void onNestedScroll(@AbstractC0208af View view, int i, int i2, int i3, int i4, int i5);

    void onNestedScrollAccepted(@AbstractC0208af View view, @AbstractC0208af View view2, int i, int i2);

    boolean onStartNestedScroll(@AbstractC0208af View view, @AbstractC0208af View view2, int i, int i2);

    void onStopNestedScroll(@AbstractC0208af View view, int i);
}
