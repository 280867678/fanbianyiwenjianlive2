package com.slzhibo.library.p095ui.view.widget;

import android.content.Context;
import android.support.p002v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* renamed from: com.slzhibo.library.ui.view.widget.NoTouchViewPager */
public class NoTouchViewPager extends ViewPager {
    @Override // android.support.p002v4.view.ViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.support.p002v4.view.ViewPager
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public NoTouchViewPager(Context context) {
        super(context);
    }

    public NoTouchViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
