package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.p177t.AbstractC2605a;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0422c<View> {

    /* renamed from: a */
    private int f19798a = 0;

    /* renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnPreDrawListenerC5142a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        final /* synthetic */ View f19799a;

        /* renamed from: b */
        final /* synthetic */ int f19800b;

        /* renamed from: c */
        final /* synthetic */ AbstractC2605a f19801c;

        ViewTreeObserver$OnPreDrawListenerC5142a(View view, int i, AbstractC2605a abstractC2605a) {
            ExpandableBehavior.this = r1;
            this.f19799a = view;
            this.f19800b = i;
            this.f19801c = abstractC2605a;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f19799a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f19798a == this.f19800b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                AbstractC2605a abstractC2605a = this.f19801c;
                expandableBehavior.mo9396H((View) abstractC2605a, this.f19799a, abstractC2605a.isExpanded(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: F */
    private boolean m9427F(boolean z) {
        if (!z) {
            return this.f19798a == 1;
        }
        int i = this.f19798a;
        return i == 0 || i == 2;
    }

    /* renamed from: G */
    protected AbstractC2605a m9426G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> m25824v = coordinatorLayout.m25824v(view);
        int size = m25824v.size();
        for (int i = 0; i < size; i++) {
            View view2 = m25824v.get(i);
            if (mo9397e(coordinatorLayout, view, view2)) {
                return (AbstractC2605a) view2;
            }
        }
        return null;
    }

    /* renamed from: H */
    protected abstract boolean mo9396H(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: h */
    public boolean mo9425h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC2605a abstractC2605a = (AbstractC2605a) view2;
        if (m9427F(abstractC2605a.isExpanded())) {
            this.f19798a = abstractC2605a.isExpanded() ? 1 : 2;
            return mo9396H((View) abstractC2605a, view, abstractC2605a.isExpanded(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo9424l(CoordinatorLayout coordinatorLayout, View view, int i) {
        AbstractC2605a m9426G;
        if (C1158w.m22610S(view) || (m9426G = m9426G(coordinatorLayout, view)) == null || !m9427F(m9426G.isExpanded())) {
            return false;
        }
        int i2 = m9426G.isExpanded() ? 1 : 2;
        this.f19798a = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC5142a(view, i2, m9426G));
        return false;
    }
}
