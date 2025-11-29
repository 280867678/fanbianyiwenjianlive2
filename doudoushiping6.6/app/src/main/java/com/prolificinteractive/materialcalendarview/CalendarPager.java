package com.prolificinteractive.materialcalendarview;

import android.content.Context;
import android.support.p019v4.view.ViewPager;
import android.view.MotionEvent;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class CalendarPager extends ViewPager {

    /* renamed from: a */
    private boolean f38723a = true;

    public CalendarPager(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m33935a(boolean z) {
        this.f38723a = z;
    }

    /* renamed from: a */
    public boolean m33936a() {
        return this.f38723a;
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f38723a && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f38723a && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.f38723a && super.canScrollVertically(i);
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.f38723a && super.canScrollHorizontally(i);
    }
}
