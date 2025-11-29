package com.scwang.smartrefresh.layout.util;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.listener.CoordinatorLayoutListener;

public class DesignUtil {
    public static void checkCoordinatorLayout(android.view.View r1, com.scwang.smartrefresh.layout.api.RefreshKernel r2, com.scwang.smartrefresh.layout.listener.CoordinatorLayoutListener r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout;	 Catch:{ all -> 0x0011 }
        if (r0 == 0) goto L_0x0011;	 Catch:{ all -> 0x0011 }
    L_0x0004:
        r2 = r2.getRefreshLayout();	 Catch:{ all -> 0x0011 }
        r0 = 0;	 Catch:{ all -> 0x0011 }
        r2.setEnableNestedScroll(r0);	 Catch:{ all -> 0x0011 }
        r1 = (android.view.ViewGroup) r1;	 Catch:{ all -> 0x0011 }
        wrapperCoordinatorLayout(r1, r3);	 Catch:{ all -> 0x0011 }
    L_0x0011:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.util.DesignUtil.checkCoordinatorLayout(android.view.View, com.scwang.smartrefresh.layout.api.RefreshKernel, com.scwang.smartrefresh.layout.listener.CoordinatorLayoutListener):void");
    }

    private static void wrapperCoordinatorLayout(ViewGroup viewGroup, CoordinatorLayoutListener coordinatorLayoutListener) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof AppBarLayout) {
                ((AppBarLayout) childAt).addOnOffsetChangedListener(new DesignUtil$1(coordinatorLayoutListener));
            }
        }
    }
}
