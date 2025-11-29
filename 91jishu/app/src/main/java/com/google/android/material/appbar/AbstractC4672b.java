package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p006b.p028g.p032f.C1036a;
import p006b.p028g.p038l.C1101e;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.appbar.b */
/* loaded from: classes.dex */
public abstract class AbstractC4672b extends C4673c<View> {

    /* renamed from: d */
    final Rect f18049d = new Rect();

    /* renamed from: e */
    final Rect f18050e = new Rect();

    /* renamed from: f */
    private int f18051f = 0;

    /* renamed from: g */
    private int f18052g;

    public AbstractC4672b() {
    }

    public AbstractC4672b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: N */
    private static int m10424N(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.appbar.C4673c
    /* renamed from: F */
    public void mo10419F(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2;
        View mo10430H = mo10430H(coordinatorLayout.m24789v(view));
        if (mo10430H != null) {
            CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) view.getLayoutParams();
            Rect rect = this.f18049d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0425f).leftMargin, mo10430H.getBottom() + ((ViewGroup.MarginLayoutParams) c0425f).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0425f).rightMargin, ((coordinatorLayout.getHeight() + mo10430H.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin);
            C1102e0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && C1150w.m21508y(coordinatorLayout) && !C1150w.m21508y(view)) {
                rect.left += lastWindowInsets.m21791f();
                rect.right -= lastWindowInsets.m21790g();
            }
            Rect rect2 = this.f18050e;
            C1101e.m21798a(m10424N(c0425f.f2652c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int m10429I = m10429I(mo10430H);
            view.layout(rect2.left, rect2.top - m10429I, rect2.right, rect2.bottom - m10429I);
            i2 = rect2.top - mo10430H.getBottom();
        } else {
            super.mo10419F(coordinatorLayout, view, i);
            i2 = 0;
        }
        this.f18051f = i2;
    }

    /* renamed from: H */
    abstract View mo10430H(List<View> list);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public final int m10429I(View view) {
        if (this.f18052g == 0) {
            return 0;
        }
        float mo10428J = mo10428J(view);
        int i = this.f18052g;
        return C1036a.m21947b((int) (mo10428J * i), 0, i);
    }

    /* renamed from: J */
    abstract float mo10428J(View view);

    /* renamed from: K */
    public final int m10427K() {
        return this.f18052g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public int mo10426L(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public final int m10425M() {
        return this.f18051f;
    }

    /* renamed from: O */
    public final void m10423O(int i) {
        this.f18052g = i;
    }

    /* renamed from: P */
    protected boolean m10422P() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: m */
    public boolean mo10421m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View mo10430H;
        C1102e0 lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 == -1 || i5 == -2) && (mo10430H = mo10430H(coordinatorLayout.m24789v(view))) != null) {
            int size = View.MeasureSpec.getSize(i3);
            if (size <= 0) {
                size = coordinatorLayout.getHeight();
            } else if (C1150w.m21508y(mo10430H) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.m21789h() + lastWindowInsets.m21792e();
            }
            int mo10426L = size + mo10426L(mo10430H);
            int measuredHeight = mo10430H.getMeasuredHeight();
            if (m10422P()) {
                view.setTranslationY(-measuredHeight);
            } else {
                mo10426L -= measuredHeight;
            }
            coordinatorLayout.m24815N(view, i, i2, View.MeasureSpec.makeMeasureSpec(mo10426L, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
            return true;
        }
        return false;
    }
}
