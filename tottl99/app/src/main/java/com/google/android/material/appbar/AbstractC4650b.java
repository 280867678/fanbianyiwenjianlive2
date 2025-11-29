package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p006b.p028g.p032f.C1018a;
import p006b.p028g.p038l.C1083e;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.appbar.b */
/* loaded from: classes.dex */
public abstract class AbstractC4650b extends C4651c<View> {

    /* renamed from: d */
    final Rect f18036d = new Rect();

    /* renamed from: e */
    final Rect f18037e = new Rect();

    /* renamed from: f */
    private int f18038f = 0;

    /* renamed from: g */
    private int f18039g;

    public AbstractC4650b() {
    }

    public AbstractC4650b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: N */
    private static int m20451N(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.appbar.C4651c
    /* renamed from: F */
    public void mo16274F(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2;
        View mo16194H = mo16194H(coordinatorLayout.mo2537v(view));
        if (mo16194H != null) {
            CoordinatorLayout.C0414f c0414f = (CoordinatorLayout.C0414f) view.getLayoutParams();
            Rect rect = this.f18036d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0414f).leftMargin, mo16194H.getBottom() + ((ViewGroup.MarginLayoutParams) c0414f).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0414f).rightMargin, ((coordinatorLayout.getHeight() + mo16194H.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin);
            C1084e0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && C1132w.m6340y(coordinatorLayout) && !C1132w.m6340y(view)) {
                rect.left += lastWindowInsets.mo5957f();
                rect.right -= lastWindowInsets.mo5958g();
            }
            Rect rect2 = this.f18037e;
            C1083e.m6029a(m20451N(c0414f.f2652c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int mo16275I = mo16275I(mo16194H);
            view.layout(rect2.left, rect2.top - mo16275I, rect2.right, rect2.bottom - mo16275I);
            i2 = rect2.top - mo16194H.getBottom();
        } else {
            super.mo16274F(coordinatorLayout, view, i);
            i2 = 0;
        }
        this.f18038f = i2;
    }

    /* renamed from: H */
    abstract View mo16194H(List<View> list);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public final int mo16275I(View view) {
        if (this.f18039g == 0) {
            return 0;
        }
        float mo16195J = mo16195J(view);
        int i = this.f18039g;
        return C1018a.m5856b((int) (mo16195J * i), 0, i);
    }

    /* renamed from: J */
    abstract float mo16195J(View view);

    /* renamed from: K */
    public final int mo16276K() {
        return this.f18039g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public int mo16196L(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public final int mo16277M() {
        return this.f18038f;
    }

    /* renamed from: O */
    public final void mo16278O(int i) {
        this.f18039g = i;
    }

    /* renamed from: P */
    protected boolean mo16279P() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: m */
    public boolean mo2559m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View mo16194H;
        C1084e0 lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 == -1 || i5 == -2) && (mo16194H = mo16194H(coordinatorLayout.mo2537v(view))) != null) {
            int size = View.MeasureSpec.getSize(i3);
            if (size <= 0) {
                size = coordinatorLayout.getHeight();
            } else if (C1132w.m6340y(mo16194H) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.mo5959h() + lastWindowInsets.mo5955e();
            }
            int mo16196L = size + mo16196L(mo16194H);
            int measuredHeight = mo16194H.getMeasuredHeight();
            if (mo16279P()) {
                view.setTranslationY(-measuredHeight);
            } else {
                mo16196L -= measuredHeight;
            }
            coordinatorLayout.mo2497N(view, i, i2, View.MeasureSpec.makeMeasureSpec(mo16196L, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
            return true;
        }
        return false;
    }
}
