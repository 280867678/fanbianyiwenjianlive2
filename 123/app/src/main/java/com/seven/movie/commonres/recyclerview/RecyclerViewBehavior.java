package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes10.dex */
public class RecyclerViewBehavior extends CoordinatorLayout.Behavior<PullToRefreshRecyclerView> {
    public RecyclerViewBehavior() {
    }

    public RecyclerViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, PullToRefreshRecyclerView pullToRefreshRecyclerView, View view) {
        return view instanceof LinearLayout;
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, PullToRefreshRecyclerView pullToRefreshRecyclerView, View view) {
        float height = view.getHeight() + view.getTranslationY();
        if (height < 0.0f) {
            height = 0.0f;
        }
        pullToRefreshRecyclerView.setY(height);
        return true;
    }
}
