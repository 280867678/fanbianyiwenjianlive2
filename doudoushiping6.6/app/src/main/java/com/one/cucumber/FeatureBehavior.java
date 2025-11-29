package com.one.cucumber;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes4.dex */
public class FeatureBehavior extends AppBarLayout.ScrollingViewBehavior {

    /* renamed from: c */
    private float f27748c;

    public FeatureBehavior() {
    }

    public FeatureBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.AppBarLayout.ScrollingViewBehavior, android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo42042a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof AppBarLayout;
    }

    @Override // android.support.design.widget.AppBarLayout.ScrollingViewBehavior, android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo42039b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (this.f27748c == 0.0f) {
            this.f27748c = view2.getY() - view.getHeight();
        }
        float y = view2.getY() - view.getHeight();
        if (y < 0.0f) {
            y = 0.0f;
        }
        view.setTranslationY((-(y / this.f27748c)) * view.getHeight());
        return true;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo42041a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af View view, @AbstractC0208af View view2, int i, int i2, int i3, int i4, int i5) {
        super.mo42041a(coordinatorLayout, view, view2, i, i2, i3, i4, i5);
    }

    @Override // android.support.design.widget.AppBarLayout.ScrollingViewBehavior, android.support.design.widget.HeaderScrollingViewBehavior, android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo42043a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        return super.mo42043a(coordinatorLayout, view, i, i2, i3, i4);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo35610a(@AbstractC0208af CoordinatorLayout coordinatorLayout, @AbstractC0208af View view, @AbstractC0208af View view2, @AbstractC0208af View view3, int i, int i2) {
        return super.mo35610a(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i, i2);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo42040b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo42040b(coordinatorLayout, (CoordinatorLayout) view, motionEvent);
    }
}
