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
    private float f29448c;

    /* renamed from: d */
    private float f29449d;

    /* renamed from: e */
    private int f29450e;

    /* renamed from: f */
    private int f29451f;

    /* renamed from: g */
    private float f29452g;

    /* renamed from: b */
    private final String f29447b = "toolbar";

    /* renamed from: a */
    float f29446a = 0.0f;

    public CircleImageInUsercBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6158a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof DisInterceptNestedScrollView;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo6150b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        m6166e(coordinatorLayout, view, view2);
        if (view.getY() <= 0.0f) {
            return false;
        }
        float y = view.getY();
        int i = this.f29451f;
        float f = (y - i) / (this.f29448c - i);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (this.f29446a == f || f > 1.0f) {
            return true;
        }
        this.f29446a = f;
        ViewCompat.m35212i(view, f);
        ViewCompat.m35208j(view, f);
        return false;
    }

    /* renamed from: e */
    private void m6166e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (this.f29448c == 0.0f) {
            this.f29448c = view.getY();
        }
        if (this.f29452g == 0.0f) {
            this.f29452g = view2.getY();
        }
        if (this.f29449d == 0.0f) {
            this.f29449d = view.getX();
        }
        if (this.f29450e == 0) {
            this.f29450e = view.getHeight();
        }
        if (this.f29451f == 0) {
            this.f29451f = ((Toolbar) coordinatorLayout.findViewWithTag("toolbar")).getHeight();
        }
    }
}
