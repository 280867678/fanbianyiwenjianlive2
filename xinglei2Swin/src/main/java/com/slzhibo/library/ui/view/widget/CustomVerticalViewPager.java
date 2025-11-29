package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

public class CustomVerticalViewPager extends VerticalViewPager {
    private boolean disallowIntercept = null;
    private boolean isScroll = true;

    public CustomVerticalViewPager(Context context) {
        super(context);
    }

    public CustomVerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return (!this.isScroll || super.onTouchEvent(motionEvent) == null) ? null : true;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (this.disallowIntercept) {
            return false;
        }
        if (this.isScroll && super.onInterceptTouchEvent(motionEvent) != null) {
            z = true;
        }
        return z;
    }

    public boolean isScroll() {
        return this.isScroll;
    }

    public void setScroll(boolean z) {
        this.isScroll = z;
    }

    public void disallowInterceptTouchEvent(boolean z) {
        this.disallowIntercept = z;
    }
}
