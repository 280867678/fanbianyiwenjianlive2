package com.niming.weipa.widget.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.niming.weipa.widget.DisInterceptNestedScrollView;

/* loaded from: classes2.dex */
public class CircleImageInUsercBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: b  reason: collision with root package name */
    private float f9372b;

    /* renamed from: c  reason: collision with root package name */
    private float f9373c;

    /* renamed from: d  reason: collision with root package name */
    private int f9374d;
    private int e;
    private float f;

    /* renamed from: a  reason: collision with root package name */
    private final String f9371a = "toolbar";
    float g = 0.0f;

    public CircleImageInUsercBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (this.f9372b == 0.0f) {
            this.f9372b = view.getY();
        }
        if (this.f == 0.0f) {
            this.f = view2.getY();
        }
        if (this.f9373c == 0.0f) {
            this.f9373c = view.getX();
        }
        if (this.f9374d == 0) {
            this.f9374d = view.getHeight();
        }
        if (this.e == 0) {
            this.e = ((Toolbar) coordinatorLayout.findViewWithTag("toolbar")).getHeight();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof DisInterceptNestedScrollView;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        e(coordinatorLayout, view, view2);
        if (view.getY() <= 0.0f) {
            return false;
        }
        float y = view.getY();
        int i = this.e;
        float f = (y - i) / (this.f9372b - i);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.g == f || f > 1.0f) {
            return true;
        }
        this.g = f;
        ViewCompat.h(view, f);
        ViewCompat.i(view, f);
        return false;
    }
}
