package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.p026f.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: a */
    final Rect f21790a = new Rect();

    /* renamed from: b */
    final Rect f21791b = new Rect();

    /* renamed from: c */
    private int f21792c = 0;

    /* renamed from: d */
    private int f21793d;

    /* renamed from: d */
    private static int m15400d(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    /* renamed from: b */
    float mo15405b(View view) {
        return 1.0f;
    }

    /* renamed from: b */
    abstract View mo15404b(List<View> list);

    public HeaderScrollingViewBehavior() {
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo15407a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View b;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (b = mo15404b(coordinatorLayout.m36575c(view))) == null) {
            return false;
        }
        if (ViewCompat.m35329U(b) && !ViewCompat.m35329U(view)) {
            ViewCompat.m35242b(view, true);
            if (ViewCompat.m35329U(view)) {
                view.requestLayout();
                return true;
            }
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size == 0) {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.m36596a(view, i, i2, View.MeasureSpec.makeMeasureSpec((size - b.getMeasuredHeight()) + mo15401c(b), i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    /* renamed from: b */
    public void mo15396b(CoordinatorLayout coordinatorLayout, View view, int i) {
        View b = mo15404b(coordinatorLayout.m36575c(view));
        if (b != null) {
            CoordinatorLayout.C0324c cVar = (CoordinatorLayout.C0324c) view.getLayoutParams();
            Rect rect = this.f21790a;
            rect.set(coordinatorLayout.getPaddingLeft() + cVar.leftMargin, b.getBottom() + cVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - cVar.rightMargin, ((coordinatorLayout.getHeight() + b.getBottom()) - coordinatorLayout.getPaddingBottom()) - cVar.bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.m35329U(coordinatorLayout) && !ViewCompat.m35329U(view)) {
                rect.left += lastWindowInsets.m34790a();
                rect.right -= lastWindowInsets.m34784c();
            }
            Rect rect2 = this.f21791b;
            GravityCompat.m34700a(m15400d(cVar.f2705c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int d = m15399d(b);
            view.layout(rect2.left, rect2.top - d, rect2.right, rect2.bottom - d);
            this.f21792c = rect2.top - b.getBottom();
            return;
        }
        super.mo15396b(coordinatorLayout, (CoordinatorLayout) view, i);
        this.f21792c = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final int m15399d(View view) {
        if (this.f21793d == 0) {
            return 0;
        }
        float b = mo15405b(view);
        int i = this.f21793d;
        return MathUtils.m35774a((int) (b * i), 0, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo15401c(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m15406b() {
        return this.f21792c;
    }

    /* renamed from: c */
    public final void m15402c(int i) {
        this.f21793d = i;
    }

    /* renamed from: c */
    public final int m15403c() {
        return this.f21793d;
    }
}
