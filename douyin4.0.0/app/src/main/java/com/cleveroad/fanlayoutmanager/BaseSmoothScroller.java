package com.cleveroad.fanlayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.cleveroad.fanlayoutmanager.c */
/* loaded from: classes.dex */
abstract class BaseSmoothScroller extends LinearSmoothScroller {
    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseSmoothScroller(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0953p
    public PointF computeScrollVectorForPosition(int i) {
        RecyclerView.AbstractC0938f layoutManager = getLayoutManager();
        if (layoutManager == null || !(layoutManager instanceof FanLayoutManager)) {
            return new PointF();
        }
        if (getChildCount() == 0) {
            return null;
        }
        return new PointF(i < layoutManager.getPosition(layoutManager.getChildAt(0)) ? -1 : 1, 0.0f);
    }
}
