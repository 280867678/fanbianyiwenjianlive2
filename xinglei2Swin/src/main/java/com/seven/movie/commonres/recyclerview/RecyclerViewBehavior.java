package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;

public class RecyclerViewBehavior extends Behavior<PullToRefreshRecyclerView> {
    public RecyclerViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, PullToRefreshRecyclerView pullToRefreshRecyclerView, View view) {
        return view instanceof LinearLayout;
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, PullToRefreshRecyclerView pullToRefreshRecyclerView, View view) {
        coordinatorLayout = ((float) view.getHeight()) + view.getTranslationY();
        if (coordinatorLayout < null) {
            coordinatorLayout = null;
        }
        pullToRefreshRecyclerView.setY(coordinatorLayout);
        return true;
    }
}
