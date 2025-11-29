package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.p029f.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: a */
    final Rect f23816a = new Rect();

    /* renamed from: b */
    final Rect f23817b = new Rect();

    /* renamed from: c */
    private int f23818c = 0;

    /* renamed from: d */
    private int f23819d;

    /* renamed from: d */
    private static int m17985d(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    /* renamed from: b */
    float mo17990b(View view) {
        return 1.0f;
    }

    /* renamed from: b */
    abstract View mo17989b(List<View> list);

    public HeaderScrollingViewBehavior() {
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo17992a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View b;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (b = mo17989b(coordinatorLayout.m40410c(view))) == null) {
            return false;
        }
        if (ViewCompat.m39097U(b) && !ViewCompat.m39097U(view)) {
            ViewCompat.m39004b(view, true);
            if (ViewCompat.m39097U(view)) {
                view.requestLayout();
                return true;
            }
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size == 0) {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.m40431a(view, i, i2, View.MeasureSpec.makeMeasureSpec((size - b.getMeasuredHeight()) + mo17986c(b), i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    /* renamed from: b */
    public void mo17981b(CoordinatorLayout coordinatorLayout, View view, int i) {
        View b = mo17989b(coordinatorLayout.m40410c(view));
        if (b != null) {
            CoordinatorLayout.C0437c cVar = (CoordinatorLayout.C0437c) view.getLayoutParams();
            Rect rect = this.f23816a;
            rect.set(coordinatorLayout.getPaddingLeft() + cVar.leftMargin, b.getBottom() + cVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - cVar.rightMargin, ((coordinatorLayout.getHeight() + b.getBottom()) - coordinatorLayout.getPaddingBottom()) - cVar.bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.m39097U(coordinatorLayout) && !ViewCompat.m39097U(view)) {
                rect.left += lastWindowInsets.m38542a();
                rect.right -= lastWindowInsets.m38534c();
            }
            Rect rect2 = this.f23817b;
            GravityCompat.m38404a(m17985d(cVar.f4033c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int d = m17984d(b);
            view.layout(rect2.left, rect2.top - d, rect2.right, rect2.bottom - d);
            this.f23818c = rect2.top - b.getBottom();
            return;
        }
        super.mo17981b(coordinatorLayout, (CoordinatorLayout) view, i);
        this.f23818c = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final int m17984d(View view) {
        if (this.f23819d == 0) {
            return 0;
        }
        float b = mo17990b(view);
        int i = this.f23819d;
        return MathUtils.m39564a((int) (b * i), 0, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo17986c(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m17991b() {
        return this.f23818c;
    }

    /* renamed from: c */
    public final void m17987c(int i) {
        this.f23819d = i;
    }

    /* renamed from: c */
    public final int m17988c() {
        return this.f23819d;
    }
}
