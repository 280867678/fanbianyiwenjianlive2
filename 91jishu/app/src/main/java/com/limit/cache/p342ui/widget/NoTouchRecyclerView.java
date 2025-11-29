package com.limit.cache.p342ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.analytics.pro.C6547d;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.widget.NoTouchRecyclerView */
/* loaded from: classes.dex */
public final class NoTouchRecyclerView extends RecyclerView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoTouchRecyclerView(Context context) {
        this(context, null, 0, 6, null);
        C7261l.m1863e(context, C6547d.f26461R);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoTouchRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C7261l.m1863e(context, C6547d.f26461R);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoTouchRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C7261l.m1863e(context, C6547d.f26461R);
    }

    public /* synthetic */ NoTouchRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, C7256g c7256g) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
