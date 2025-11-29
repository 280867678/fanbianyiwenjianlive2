package com.one.cucumber.recyclerview;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* loaded from: classes4.dex */
public class VideoRecyclerView extends RecyclerView {
    public VideoRecyclerView(Context context) {
        super(context);
    }

    public VideoRecyclerView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VideoRecyclerView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.support.p022v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.p022v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
