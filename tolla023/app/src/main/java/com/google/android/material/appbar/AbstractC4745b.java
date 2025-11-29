package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p006b.p028g.p032f.C1044a;
import p006b.p028g.p038l.C1109e;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.appbar.b */
/* loaded from: classes.dex */
public abstract class AbstractC4745b extends C4746c<View> {

    /* renamed from: d */
    final Rect f18222d = new Rect();

    /* renamed from: e */
    final Rect f18223e = new Rect();

    /* renamed from: f */
    private int f18224f = 0;

    /* renamed from: g */
    private int f18225g;

    public AbstractC4745b() {
    }

    public AbstractC4745b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: N */
    private static int m11334N(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.appbar.C4746c
    /* renamed from: F */
    public void mo11329F(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2;
        View mo11340H = mo11340H(coordinatorLayout.m25824v(view));
        if (mo11340H != null) {
            CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) view.getLayoutParams();
            Rect rect = this.f18222d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0425f).leftMargin, mo11340H.getBottom() + ((ViewGroup.MarginLayoutParams) c0425f).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0425f).rightMargin, ((coordinatorLayout.getHeight() + mo11340H.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin);
            C1110e0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && C1158w.m22553y(coordinatorLayout) && !C1158w.m22553y(view)) {
                rect.left += lastWindowInsets.m22836f();
                rect.right -= lastWindowInsets.m22835g();
            }
            Rect rect2 = this.f18223e;
            C1109e.m22843a(m11334N(c0425f.f2652c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int m11339I = m11339I(mo11340H);
            view.layout(rect2.left, rect2.top - m11339I, rect2.right, rect2.bottom - m11339I);
            i2 = rect2.top - mo11340H.getBottom();
        } else {
            super.mo11329F(coordinatorLayout, view, i);
            i2 = 0;
        }
        this.f18224f = i2;
    }

    /* renamed from: H */
    abstract View mo11340H(List<View> list);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public final int m11339I(View view) {
        if (this.f18225g == 0) {
            return 0;
        }
        float mo11338J = mo11338J(view);
        int i = this.f18225g;
        return C1044a.m22992b((int) (mo11338J * i), 0, i);
    }

    /* renamed from: J */
    abstract float mo11338J(View view);

    /* renamed from: K */
    public final int m11337K() {
        return this.f18225g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public int mo11336L(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public final int m11335M() {
        return this.f18224f;
    }

    /* renamed from: O */
    public final void m11333O(int i) {
        this.f18225g = i;
    }

    /* renamed from: P */
    protected boolean m11332P() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: m */
    public boolean mo11331m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View mo11340H;
        C1110e0 lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 == -1 || i5 == -2) && (mo11340H = mo11340H(coordinatorLayout.m25824v(view))) != null) {
            int size = View.MeasureSpec.getSize(i3);
            if (size <= 0) {
                size = coordinatorLayout.getHeight();
            } else if (C1158w.m22553y(mo11340H) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.m22834h() + lastWindowInsets.m22837e();
            }
            int mo11336L = size + mo11336L(mo11340H);
            int measuredHeight = mo11340H.getMeasuredHeight();
            if (m11332P()) {
                view.setTranslationY(-measuredHeight);
            } else {
                mo11336L -= measuredHeight;
            }
            coordinatorLayout.m25850N(view, i, i2, View.MeasureSpec.makeMeasureSpec(mo11336L, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
            return true;
        }
        return false;
    }
}
