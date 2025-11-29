package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.analytics.pro.C6520d;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.widget.NoTouchRecyclerView */
/* loaded from: classes.dex */
public final class NoTouchRecyclerView extends RecyclerView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoTouchRecyclerView(Context context) {
        this(context, null, 0, 6, null);
        C7234l.m30617e(context, C6520d.f24300R);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoTouchRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C7234l.m30617e(context, C6520d.f24300R);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoTouchRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C7234l.m30617e(context, C6520d.f24300R);
    }

    public /* synthetic */ NoTouchRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, C7229g c7229g) {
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
