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

    /* renamed from: c */
    private float f33074c;

    /* renamed from: d */
    private float f33075d;

    /* renamed from: e */
    private int f33076e;

    /* renamed from: f */
    private int f33077f;

    /* renamed from: g */
    private float f33078g;

    /* renamed from: b */
    private final String f33073b = "toolbar";

    /* renamed from: a */
    float f33072a = 0.0f;

    public CircleImageInUsercBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6087a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof DisInterceptNestedScrollView;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo6079b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        m6095e(coordinatorLayout, view, view2);
        if (view.getY() <= 0.0f) {
            return false;
        }
        float y = view.getY();
        int i = this.f33077f;
        float f = (y - i) / (this.f33074c - i);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.f33072a == f || f > 1.0f) {
            return true;
        }
        this.f33072a = f;
        ViewCompat.m38974i(view, f);
        ViewCompat.m38970j(view, f);
        return false;
    }

    /* renamed from: e */
    private void m6095e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (this.f33074c == 0.0f) {
            this.f33074c = view.getY();
        }
        if (this.f33078g == 0.0f) {
            this.f33078g = view2.getY();
        }
        if (this.f33075d == 0.0f) {
            this.f33075d = view.getX();
        }
        if (this.f33076e == 0) {
            this.f33076e = view.getHeight();
        }
        if (this.f33077f == 0) {
            this.f33077f = ((Toolbar) coordinatorLayout.findViewWithTag("toolbar")).getHeight();
        }
    }
}
