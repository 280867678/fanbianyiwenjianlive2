package com.cleveroad.fanlayoutmanager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.cleveroad.fanlayoutmanager.g */
/* loaded from: classes.dex */
class ShiftToCenterCardScroller extends BaseSmoothScroller {

    /* renamed from: i */
    private static final float f12711i = 400.0f;

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    /* renamed from: c */
    protected int mo24073c() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ShiftToCenterCardScroller(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    /* renamed from: b */
    public int mo24074b(View view, int i) {
        RecyclerView.AbstractC0811g e = m32647e();
        if (e != null) {
            return (super.mo24074b(view, i) + (e.m32822J() / 2)) - (view.getWidth() / 2);
        }
        return super.mo24074b(view, i);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    /* renamed from: a */
    protected float mo24075a(DisplayMetrics displayMetrics) {
        return f12711i / displayMetrics.densityDpi;
    }
}
