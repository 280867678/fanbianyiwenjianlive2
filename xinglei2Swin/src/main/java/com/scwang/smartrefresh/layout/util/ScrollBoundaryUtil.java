package com.scwang.smartrefresh.layout.util;

import android.graphics.PointF;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.annotation.NonNull;

public class ScrollBoundaryUtil {
    public static boolean canRefresh(@NonNull View view, PointF pointF) {
        if (canScrollUp(view) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (isTransformedTouchPointInView(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) != null) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    view = canRefresh(childAt, pointF);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return view;
                }
            }
        }
        return true;
    }

    public static boolean canLoadMore(@NonNull View view, PointF pointF, boolean z) {
        boolean z2 = false;
        if (canScrollDown(view) && view.getVisibility() == 0) {
            return false;
        }
        if (!(!(view instanceof ViewGroup) || pointF == null || SmartUtil.isScrollableView(view))) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (isTransformedTouchPointInView(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(childAt.getTag()) != null) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    view = canLoadMore(childAt, pointF, z);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return view;
                }
            }
        }
        if (z || canScrollUp(view) != null) {
            z2 = true;
        }
        return z2;
    }

    public static boolean canScrollUp(@NonNull View view) {
        if (VERSION.SDK_INT >= 14) {
            return view.canScrollVertically(-1);
        }
        boolean z = true;
        if (view instanceof AbsListView) {
            ViewGroup viewGroup = (ViewGroup) view;
            AbsListView absListView = (AbsListView) view;
            if (viewGroup.getChildCount() > 0) {
                if (absListView.getFirstVisiblePosition() <= 0) {
                    if (viewGroup.getChildAt(0).getTop() < view.getPaddingTop()) {
                    }
                }
                return z;
            }
            z = false;
            return z;
        }
        if (view.getScrollY() <= null) {
            z = false;
        }
        return z;
    }

    public static boolean canScrollDown(@NonNull View view) {
        boolean z = true;
        if (VERSION.SDK_INT >= 14) {
            return view.canScrollVertically(1);
        }
        if (view instanceof AbsListView) {
            ViewGroup viewGroup = (ViewGroup) view;
            AbsListView absListView = (AbsListView) view;
            int childCount = viewGroup.getChildCount();
            if (childCount > 0) {
                childCount--;
                if (absListView.getLastVisiblePosition() >= childCount) {
                    if (viewGroup.getChildAt(childCount).getBottom() > view.getPaddingBottom()) {
                    }
                }
                return z;
            }
            z = false;
            return z;
        }
        if (view.getScrollY() >= null) {
            z = false;
        }
        return z;
    }

    public static boolean isTransformedTouchPointInView(@NonNull View view, @NonNull View view2, float f, float f2, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = new float[]{f, f2};
        fArr[0] = fArr[0] + ((float) (view.getScrollX() - view2.getLeft()));
        fArr[1] = fArr[1] + ((float) (view.getScrollY() - view2.getTop()));
        view = (fArr[0] < null || fArr[1] < null || fArr[0] >= ((float) view2.getWidth()) || fArr[1] >= ((float) view2.getHeight())) ? null : true;
        if (!(view == null || pointF == null)) {
            pointF.set(fArr[0] - f, fArr[1] - f2);
        }
        return view;
    }
}
