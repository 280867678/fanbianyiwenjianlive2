package com.seven.movie.commonres.widget.tablayout;

import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;

final class Utils {
    static int getMeasuredWidth(View view) {
        return view == null ? null : view.getMeasuredWidth();
    }

    static int getWidth(View view) {
        return view == null ? null : view.getWidth();
    }

    static int getWidthWithMargin(View view) {
        return getWidth(view) + getMarginHorizontally(view);
    }

    static int getStart(View view) {
        return getStart(view, false);
    }

    static int getStart(View view, boolean z) {
        if (view == null) {
            return null;
        }
        if (isLayoutRtl(view)) {
            return z ? view.getRight() - getPaddingStart(view) : view.getRight();
        }
        return z ? view.getLeft() + getPaddingStart(view) : view.getLeft();
    }

    static int getEnd(View view) {
        return getEnd(view, false);
    }

    static int getEnd(View view, boolean z) {
        if (view == null) {
            return null;
        }
        if (isLayoutRtl(view)) {
            return z ? view.getLeft() + getPaddingEnd(view) : view.getLeft();
        }
        return z ? view.getRight() - getPaddingEnd(view) : view.getRight();
    }

    static int getPaddingStart(View view) {
        return view == null ? null : ViewCompat.getPaddingStart(view);
    }

    static int getPaddingEnd(View view) {
        return view == null ? null : ViewCompat.getPaddingEnd(view);
    }

    static int getPaddingHorizontally(View view) {
        return view == null ? null : view.getPaddingLeft() + view.getPaddingRight();
    }

    static int getMarginStart(View view) {
        if (view == null) {
            return null;
        }
        return MarginLayoutParamsCompat.getMarginStart((MarginLayoutParams) view.getLayoutParams());
    }

    static int getMarginEnd(View view) {
        if (view == null) {
            return null;
        }
        return MarginLayoutParamsCompat.getMarginEnd((MarginLayoutParams) view.getLayoutParams());
    }

    static int getMarginHorizontally(View view) {
        if (view == null) {
            return null;
        }
        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.getMarginStart(marginLayoutParams) + MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams);
    }

    static boolean isLayoutRtl(View view) {
        return ViewCompat.getLayoutDirection(view) == 1;
    }

    private Utils() {
    }
}
