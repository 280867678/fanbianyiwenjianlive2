package com.fanchen.imovie.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public class ScrollableViewPager extends ViewPagerFixed {

    /* renamed from: la */
    public boolean f12946la = true;

    public ScrollableViewPager(Context context) {
        super(context);
    }

    @Override // com.fanchen.imovie.view.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f12946la) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.fanchen.imovie.view.ViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f12946la) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setAllowUserScrollable(boolean z) {
        this.f12946la = z;
    }

    public ScrollableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
