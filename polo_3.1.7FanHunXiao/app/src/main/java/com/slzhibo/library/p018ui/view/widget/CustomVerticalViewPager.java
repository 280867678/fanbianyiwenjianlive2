package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* renamed from: com.slzhibo.library.ui.view.widget.CustomVerticalViewPager */
/* loaded from: classes2.dex */
public class CustomVerticalViewPager extends VerticalViewPager {

    /* renamed from: j0 */
    public boolean f8090j0 = true;

    /* renamed from: k0 */
    public boolean f8091k0 = false;

    public CustomVerticalViewPager(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.VerticalViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.f8091k0 && this.f8090j0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.VerticalViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f8090j0 && super.onTouchEvent(motionEvent);
    }

    public void setScroll(boolean z) {
        this.f8090j0 = z;
    }

    public CustomVerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
