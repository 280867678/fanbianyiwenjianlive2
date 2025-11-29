package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

final class AnimateLayoutChangeDetector {
    private static final MarginLayoutParams ZERO_MARGIN_LAYOUT_PARAMS = new MarginLayoutParams(-1, -1);
    private LinearLayoutManager mLayoutManager;

    static {
        ZERO_MARGIN_LAYOUT_PARAMS.setMargins(0, 0, 0, 0);
    }

    AnimateLayoutChangeDetector(@NonNull LinearLayoutManager linearLayoutManager) {
        this.mLayoutManager = linearLayoutManager;
    }

    boolean mayHaveInterferingAnimations() {
        if ((!arePagesLaidOutContiguously() || this.mLayoutManager.getChildCount() <= 1) && hasRunningChangingLayoutTransition()) {
            return true;
        }
        return false;
    }

    private boolean arePagesLaidOutContiguously() {
        int childCount = this.mLayoutManager.getChildCount();
        if (childCount == 0) {
            return true;
        }
        int i;
        Object obj = this.mLayoutManager.getOrientation() == 0 ? 1 : null;
        int[][] iArr = (int[][]) Array.newInstance(int.class, new int[]{childCount, 2});
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.mLayoutManager.getChildAt(i2);
            if (childAt != null) {
                MarginLayoutParams marginLayoutParams;
                int left;
                int i3;
                int right;
                int i4;
                LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof MarginLayoutParams) {
                    marginLayoutParams = (MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = ZERO_MARGIN_LAYOUT_PARAMS;
                }
                int[] iArr2 = iArr[i2];
                if (obj != null) {
                    left = childAt.getLeft();
                    i3 = marginLayoutParams.leftMargin;
                } else {
                    left = childAt.getTop();
                    i3 = marginLayoutParams.topMargin;
                }
                iArr2[0] = left - i3;
                iArr2 = iArr[i2];
                if (obj != null) {
                    right = childAt.getRight();
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    right = childAt.getBottom();
                    i4 = marginLayoutParams.bottomMargin;
                }
                iArr2[1] = right + i4;
                i2++;
            } else {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
        }
        Arrays.sort(iArr, new Comparator<int[]>() {
            public int compare(int[] iArr, int[] iArr2) {
                return iArr[0] - iArr2[0];
            }
        });
        for (i = 1; i < childCount; i++) {
            if (iArr[i - 1][1] != iArr[i][0]) {
                return false;
            }
        }
        i = iArr[0][1] - iArr[0][0];
        if (iArr[0][0] <= 0) {
            if (iArr[childCount - 1][1] >= i) {
                return true;
            }
        }
        return false;
    }

    private boolean hasRunningChangingLayoutTransition() {
        int childCount = this.mLayoutManager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (hasRunningChangingLayoutTransition(this.mLayoutManager.getChildAt(i))) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasRunningChangingLayoutTransition(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (hasRunningChangingLayoutTransition(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
