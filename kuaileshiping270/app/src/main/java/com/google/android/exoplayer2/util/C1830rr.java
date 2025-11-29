package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager;

/* renamed from: com.google.android.exoplayer2.util.rr */
/* loaded from: classes3.dex */
public class C1830rr extends LinearSmoothScroller {
    @NonNull
    public final PagerGridLayoutManager OooO00o;
    @NonNull
    public final RecyclerView OooO0O0;

    public C1830rr(@NonNull RecyclerView recyclerView, @NonNull PagerGridLayoutManager pagerGridLayoutManager) {
        super(recyclerView.getContext());
        this.OooO0O0 = recyclerView;
        this.OooO00o = pagerGridLayoutManager;
    }

    public static int OooO00o(PagerGridLayoutManager pagerGridLayoutManager, Rect rect, Rect rect2) {
        if (!pagerGridLayoutManager.canScrollHorizontally()) {
            return 0;
        }
        return rect2.left - rect.left;
    }

    public static int OooO0O0(PagerGridLayoutManager pagerGridLayoutManager, Rect rect, Rect rect2, boolean z) {
        int i;
        int i2;
        if (!pagerGridLayoutManager.canScrollHorizontally()) {
            return 0;
        }
        if (z) {
            i2 = rect2.left;
            i = rect.left;
        } else {
            i2 = rect2.right;
            i = rect.right;
        }
        return i2 - i;
    }

    public static int OooO0OO(PagerGridLayoutManager pagerGridLayoutManager, Rect rect, Rect rect2) {
        if (!pagerGridLayoutManager.canScrollVertically()) {
            return 0;
        }
        return rect2.top - rect.top;
    }

    public static int OooO0Oo(PagerGridLayoutManager pagerGridLayoutManager, Rect rect, Rect rect2, boolean z) {
        int i;
        int i2;
        if (!pagerGridLayoutManager.canScrollVertically()) {
            return 0;
        }
        if (z) {
            i2 = rect2.top;
            i = rect.top;
        } else {
            i2 = rect2.bottom;
            i = rect.bottom;
        }
        return i2 - i;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return this.OooO00o.OooOOO0() / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateTimeForScrolling(int i) {
        return Math.min(this.OooO00o.OooOO0o(), super.calculateTimeForScrolling(i));
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
        PagerGridLayoutManager pagerGridLayoutManager;
        int position;
        PointF computeScrollVectorForPosition;
        Rect rect;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if ((layoutManager instanceof PagerGridLayoutManager) && (computeScrollVectorForPosition = computeScrollVectorForPosition((position = (pagerGridLayoutManager = (PagerGridLayoutManager) layoutManager).getPosition(view)))) != null) {
            boolean z = computeScrollVectorForPosition.x > 0.0f || computeScrollVectorForPosition.y > 0.0f;
            if (z) {
                rect = pagerGridLayoutManager.OooOo00();
            } else {
                rect = pagerGridLayoutManager.OooO();
            }
            Rect rect2 = new Rect();
            layoutManager.getDecoratedBoundsWithMargins(view, rect2);
            int OooO0O0 = OooO0O0(pagerGridLayoutManager, rect, rect2, z);
            int OooO0Oo = OooO0Oo(pagerGridLayoutManager, rect, rect2, z);
            int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(OooO0O0), Math.abs(OooO0Oo)));
            if (PagerGridLayoutManager.OooOoo0) {
                String str = "onTargetFound-targetPosition:" + position + ", dx:" + OooO0O0 + ",dy:" + OooO0Oo + ",time:" + calculateTimeForDeceleration + ",snapRect:" + rect + ",targetRect:" + rect2;
            }
            if (calculateTimeForDeceleration > 0) {
                action.update(OooO0O0, OooO0Oo, calculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }
}
