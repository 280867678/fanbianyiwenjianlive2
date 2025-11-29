package com.one.cucumber.widget;

import android.content.Context;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* loaded from: classes4.dex */
public class NoScrollViewPager extends ViewPager {

    /* renamed from: a */
    private boolean f37429a = true;

    public NoScrollViewPager(Context context) {
        super(context);
    }

    public NoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setCanScroll(boolean z) {
        this.f37429a = z;
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f37429a && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f37429a && super.onTouchEvent(motionEvent);
    }
}
