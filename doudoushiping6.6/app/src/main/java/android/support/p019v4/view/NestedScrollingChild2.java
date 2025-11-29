package android.support.p019v4.view;

import android.support.annotation.AbstractC0209ag;

/* renamed from: android.support.v4.view.NestedScrollingChild2 */
/* loaded from: classes3.dex */
public interface NestedScrollingChild2 extends NestedScrollingChild {
    boolean dispatchNestedPreScroll(int i, int i2, @AbstractC0209ag int[] iArr, @AbstractC0209ag int[] iArr2, int i3);

    boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @AbstractC0209ag int[] iArr, int i5);

    boolean hasNestedScrollingParent(int i);

    boolean startNestedScroll(int i, int i2);

    void stopNestedScroll(int i);
}
