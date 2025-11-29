package android.support.p019v4.view;

import android.support.annotation.AbstractC0209ag;

/* renamed from: android.support.v4.view.NestedScrollingChild */
/* loaded from: classes3.dex */
public interface NestedScrollingChild {
    boolean dispatchNestedFling(float f, float f2, boolean z);

    boolean dispatchNestedPreFling(float f, float f2);

    boolean dispatchNestedPreScroll(int i, int i2, @AbstractC0209ag int[] iArr, @AbstractC0209ag int[] iArr2);

    boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @AbstractC0209ag int[] iArr);

    boolean hasNestedScrollingParent();

    boolean isNestedScrollingEnabled();

    void setNestedScrollingEnabled(boolean z);

    boolean startNestedScroll(int i);

    void stopNestedScroll();
}
