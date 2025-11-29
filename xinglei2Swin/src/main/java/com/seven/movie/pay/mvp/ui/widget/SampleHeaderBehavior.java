package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class SampleHeaderBehavior extends Behavior<NestedScrollView> {
    private boolean downReach;
    private int lastPosition = -1;
    private boolean upReach;

    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull NestedScrollView nestedScrollView, @NonNull View view, @NonNull View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    public SampleHeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, NestedScrollView nestedScrollView, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.downReach = false;
            this.upReach = false;
        }
        return super.onInterceptTouchEvent(coordinatorLayout, nestedScrollView, motionEvent);
    }

    public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull NestedScrollView nestedScrollView, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        super.onNestedPreScroll(coordinatorLayout, nestedScrollView, view, i, i2, iArr, i3);
        if ((view instanceof RecyclerView) != null) {
            coordinatorLayout = ((LinearLayoutManager) ((RecyclerView) view).getLayoutManager()).findFirstCompletelyVisibleItemPosition();
            if (coordinatorLayout == null && coordinatorLayout < this.lastPosition) {
                this.downReach = true;
            }
            i = (float) i2;
            if (canScroll(nestedScrollView, i) != 0 && coordinatorLayout == null) {
                i3 = nestedScrollView.getTranslationY() - i;
                if (i3 < ((float) (-nestedScrollView.getHeight()))) {
                    i3 = (float) (-nestedScrollView.getHeight());
                    this.upReach = true;
                } else if (i3 > 0) {
                    i3 = 0;
                }
                nestedScrollView.setTranslationY(i3);
                iArr[1] = i2;
            }
            this.lastPosition = coordinatorLayout;
        }
    }

    private boolean canScroll(View view, float f) {
        if ((f <= 0.0f || view.getTranslationY() != ((float) (-view.getHeight())) || this.upReach != null) && this.downReach == null) {
            return true;
        }
        return false;
    }
}
