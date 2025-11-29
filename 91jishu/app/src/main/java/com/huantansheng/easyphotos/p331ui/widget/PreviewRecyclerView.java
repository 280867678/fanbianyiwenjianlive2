package com.huantansheng.easyphotos.p331ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.huantansheng.easyphotos.ui.widget.PreviewRecyclerView */
/* loaded from: classes.dex */
public class PreviewRecyclerView extends RecyclerView {

    /* renamed from: N0 */
    private boolean f20237N0;

    public PreviewRecyclerView(Context context) {
        super(context);
    }

    public PreviewRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreviewRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            this.f20237N0 = false;
        } else if (actionMasked == 5) {
            this.f20237N0 = true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            this.f20237N0 = false;
        } else if (actionMasked == 5) {
            this.f20237N0 = true;
        }
        if (this.f20237N0) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
