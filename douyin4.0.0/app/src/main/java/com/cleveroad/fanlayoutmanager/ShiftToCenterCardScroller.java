package com.cleveroad.fanlayoutmanager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.cleveroad.fanlayoutmanager.g */
/* loaded from: classes.dex */
class ShiftToCenterCardScroller extends BaseSmoothScroller {

    /* renamed from: a */
    private static final float f14649a = 400.0f;

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    protected int getHorizontalSnapPreference() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ShiftToCenterCardScroller(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public int calculateDxToMakeVisible(View view, int i) {
        RecyclerView.AbstractC0938f layoutManager = getLayoutManager();
        if (layoutManager != null) {
            return (super.calculateDxToMakeVisible(view, i) + (layoutManager.getWidth() / 2)) - (view.getWidth() / 2);
        }
        return super.calculateDxToMakeVisible(view, i);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return f14649a / displayMetrics.densityDpi;
    }
}
