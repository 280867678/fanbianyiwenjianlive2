package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* renamed from: com.one.cucumber.ui.video.CustomScrollViewPager */
/* loaded from: classes4.dex */
public class CustomScrollViewPager extends ViewPager {

    /* renamed from: a */
    private float f34804a;

    /* renamed from: b */
    private boolean f34805b = true;

    public CustomScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomScrollViewPager(Context context) {
        super(context);
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f34805b) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f34805b) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: a */
    public boolean m37552a() {
        return this.f34805b;
    }

    public void setScrollble(boolean z) {
        this.f34805b = z;
    }
}
