package com.google.android.material.appbar;

import android.view.View;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener;
import com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams;

class CollapsingToolbarLayout$OffsetUpdateListener implements OnOffsetChangedListener {
    final /* synthetic */ CollapsingToolbarLayout this$0;

    CollapsingToolbarLayout$OffsetUpdateListener(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.this$0 = collapsingToolbarLayout;
    }

    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        appBarLayout = this.this$0;
        appBarLayout.currentOffset = i;
        appBarLayout = appBarLayout.lastInsets;
        appBarLayout = appBarLayout != null ? appBarLayout.getSystemWindowInsetTop() : null;
        int childCount = this.this$0.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.this$0.getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ViewOffsetHelper viewOffsetHelper = CollapsingToolbarLayout.getViewOffsetHelper(childAt);
            int i3 = layoutParams.collapseMode;
            if (i3 == 1) {
                viewOffsetHelper.setTopAndBottomOffset(MathUtils.clamp(-i, 0, this.this$0.getMaxOffsetForPinChild(childAt)));
            } else if (i3 == 2) {
                viewOffsetHelper.setTopAndBottomOffset(Math.round(((float) (-i)) * layoutParams.parallaxMult));
            }
        }
        this.this$0.updateScrimVisibility();
        View view = this.this$0;
        if (view.statusBarScrim != null && appBarLayout > null) {
            ViewCompat.postInvalidateOnAnimation(view);
        }
        this.this$0.collapsingTextHelper.setExpansionFraction(((float) Math.abs(i)) / ((float) ((this.this$0.getHeight() - ViewCompat.getMinimumHeight(this.this$0)) - appBarLayout)));
    }
}
