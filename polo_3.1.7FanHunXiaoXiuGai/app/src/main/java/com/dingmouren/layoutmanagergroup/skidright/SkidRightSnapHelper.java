package com.dingmouren.layoutmanagergroup.skidright;

import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.SnapHelper;
import android.view.View;

/* loaded from: classes.dex */
public class SkidRightSnapHelper extends SnapHelper {

    /* renamed from: a */
    public int f2002a;

    @Override // android.support.p004v7.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        if (!(layoutManager instanceof SkidRightLayoutManager)) {
            return null;
        }
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = ((SkidRightLayoutManager) layoutManager).m19920c(layoutManager.getPosition(view));
            iArr[1] = 0;
        } else {
            iArr[0] = 0;
            iArr[1] = ((SkidRightLayoutManager) layoutManager).m19920c(layoutManager.getPosition(view));
        }
        return iArr;
    }

    @Override // android.support.p004v7.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof SkidRightLayoutManager)) {
            return null;
        }
        SkidRightLayoutManager skidRightLayoutManager = (SkidRightLayoutManager) layoutManager;
        int i = this.f2002a;
        int a = skidRightLayoutManager.m19926a(i, i != 0 ? 0.8f : 0.5f);
        this.f2002a = 0;
        if (a != -1) {
            return layoutManager.findViewByPosition(a);
        }
        return null;
    }

    @Override // android.support.p004v7.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        if (layoutManager.canScrollHorizontally()) {
            this.f2002a = i;
            return -1;
        }
        this.f2002a = i2;
        return -1;
    }
}
