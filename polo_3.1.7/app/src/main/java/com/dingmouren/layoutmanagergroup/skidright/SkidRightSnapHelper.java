package com.dingmouren.layoutmanagergroup.skidright;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SnapHelper;
import android.view.View;

/* loaded from: classes.dex */
public class SkidRightSnapHelper extends SnapHelper {

    /* renamed from: a  reason: collision with root package name */
    public int f1254a;

    @Override // android.support.v7.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        if (!(layoutManager instanceof SkidRightLayoutManager)) {
            return null;
        }
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = ((SkidRightLayoutManager) layoutManager).c(layoutManager.getPosition(view));
            iArr[1] = 0;
        } else {
            iArr[0] = 0;
            iArr[1] = ((SkidRightLayoutManager) layoutManager).c(layoutManager.getPosition(view));
        }
        return iArr;
    }

    @Override // android.support.v7.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof SkidRightLayoutManager)) {
            return null;
        }
        SkidRightLayoutManager skidRightLayoutManager = (SkidRightLayoutManager) layoutManager;
        int i2 = this.f1254a;
        int a2 = skidRightLayoutManager.a(i2, i2 != 0 ? 0.8f : 0.5f);
        this.f1254a = 0;
        if (a2 != -1) {
            return layoutManager.findViewByPosition(a2);
        }
        return null;
    }

    @Override // android.support.v7.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i2, int i3) {
        if (layoutManager.canScrollHorizontally()) {
            this.f1254a = i2;
            return -1;
        }
        this.f1254a = i3;
        return -1;
    }
}
