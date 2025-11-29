package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.p175t.AbstractC2563a;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0411c<View> {

    /* renamed from: a */
    private int f19612a = 0;

    /* renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnPreDrawListenerC5045a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        final /* synthetic */ View f19613a;

        /* renamed from: b */
        final /* synthetic */ int f19614b;

        /* renamed from: c */
        final /* synthetic */ AbstractC2563a f19615c;

        ViewTreeObserver$OnPreDrawListenerC5045a(View view, int i, AbstractC2563a abstractC2563a) {
            ExpandableBehavior.this = r1;
            this.f19613a = view;
            this.f19614b = i;
            this.f19615c = abstractC2563a;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f19613a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f19612a == this.f19614b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                AbstractC2563a abstractC2563a = this.f19615c;
                expandableBehavior.mo18387H((View) abstractC2563a, this.f19613a, abstractC2563a.isExpanded(), false);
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
    private boolean m22581F(boolean z) {
        if (!z) {
            return this.f19612a == 1;
        }
        int i = this.f19612a;
        return i == 0 || i == 2;
    }

    /* renamed from: G */
    protected AbstractC2563a mo18386G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> mo2537v = coordinatorLayout.mo2537v(view);
        int size = mo2537v.size();
        for (int i = 0; i < size; i++) {
            View view2 = mo2537v.get(i);
            if (mo2551e(coordinatorLayout, view, view2)) {
                return (AbstractC2563a) view2;
            }
        }
        return null;
    }

    /* renamed from: H */
    protected abstract boolean mo18387H(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: h */
    public boolean mo2554h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC2563a abstractC2563a = (AbstractC2563a) view2;
        if (m22581F(abstractC2563a.isExpanded())) {
            this.f19612a = abstractC2563a.isExpanded() ? 1 : 2;
            return mo18387H((View) abstractC2563a, view, abstractC2563a.isExpanded(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: l */
    public boolean mo2558l(CoordinatorLayout coordinatorLayout, View view, int i) {
        AbstractC2563a mo18386G;
        if (C1132w.m6283S(view) || (mo18386G = mo18386G(coordinatorLayout, view)) == null || !m22581F(mo18386G.isExpanded())) {
            return false;
        }
        int i2 = mo18386G.isExpanded() ? 1 : 2;
        this.f19612a = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC5045a(view, i2, mo18386G));
        return false;
    }
}
