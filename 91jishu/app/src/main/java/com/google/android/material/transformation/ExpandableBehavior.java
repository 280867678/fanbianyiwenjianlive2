package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.p175t.AbstractC2581a;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0422c<View> {

    /* renamed from: a */
    private int f19625a = 0;

    /* renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    /* loaded from: classes.dex */
    class ViewTreeObserver$OnPreDrawListenerC5069a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        final /* synthetic */ View f19626a;

        /* renamed from: b */
        final /* synthetic */ int f19627b;

        /* renamed from: c */
        final /* synthetic */ AbstractC2581a f19628c;

        ViewTreeObserver$OnPreDrawListenerC5069a(View view, int i, AbstractC2581a abstractC2581a) {
            ExpandableBehavior.this = r1;
            this.f19626a = view;
            this.f19627b = i;
            this.f19628c = abstractC2581a;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f19626a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f19625a == this.f19627b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                AbstractC2581a abstractC2581a = this.f19628c;
                expandableBehavior.mo8486H((View) abstractC2581a, this.f19626a, abstractC2581a.isExpanded(), false);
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
    private boolean m8517F(boolean z) {
        if (!z) {
            return this.f19625a == 1;
        }
        int i = this.f19625a;
        return i == 0 || i == 2;
    }

    /* renamed from: G */
    protected AbstractC2581a m8516G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> m24789v = coordinatorLayout.m24789v(view);
        int size = m24789v.size();
        for (int i = 0; i < size; i++) {
            View view2 = m24789v.get(i);
            if (mo8487e(coordinatorLayout, view, view2)) {
                return (AbstractC2581a) view2;
            }
        }
        return null;
    }

    /* renamed from: H */
    protected abstract boolean mo8486H(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: h */
    public boolean mo8515h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC2581a abstractC2581a = (AbstractC2581a) view2;
        if (m8517F(abstractC2581a.isExpanded())) {
            this.f19625a = abstractC2581a.isExpanded() ? 1 : 2;
            return mo8486H((View) abstractC2581a, view, abstractC2581a.isExpanded(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo8514l(CoordinatorLayout coordinatorLayout, View view, int i) {
        AbstractC2581a m8516G;
        if (C1150w.m21565S(view) || (m8516G = m8516G(coordinatorLayout, view)) == null || !m8517F(m8516G.isExpanded())) {
            return false;
        }
        int i2 = m8516G.isExpanded() ? 1 : 2;
        this.f19625a = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC5069a(view, i2, m8516G));
        return false;
    }
}
