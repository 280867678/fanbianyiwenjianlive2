package com.scwang.smartrefresh.layout.util;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener;
import com.scwang.smartrefresh.layout.listener.CoordinatorLayoutListener;

class DesignUtil$1 implements OnOffsetChangedListener {
    final /* synthetic */ CoordinatorLayoutListener val$listener;

    DesignUtil$1(CoordinatorLayoutListener coordinatorLayoutListener) {
        this.val$listener = coordinatorLayoutListener;
    }

    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        CoordinatorLayoutListener coordinatorLayoutListener = this.val$listener;
        boolean z = true;
        boolean z2 = i >= 0;
        if (appBarLayout.getTotalScrollRange() + i > null) {
            z = false;
        }
        coordinatorLayoutListener.onCoordinatorUpdate(z2, z);
    }
}
