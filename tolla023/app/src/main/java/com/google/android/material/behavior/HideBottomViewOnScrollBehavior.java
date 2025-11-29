package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p063c.p120j.p121a.p168b.p170m.C2584a;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC0422c<V> {

    /* renamed from: a */
    private int f18237a = 0;

    /* renamed from: b */
    private int f18238b = 2;

    /* renamed from: c */
    private int f18239c = 0;

    /* renamed from: d */
    private ViewPropertyAnimator f18240d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    /* loaded from: classes.dex */
    public class C4749a extends AnimatorListenerAdapter {
        C4749a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f18240d = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: F */
    private void m11317F(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f18240d = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new C4749a());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: A */
    public boolean mo11175A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        return i == 2;
    }

    /* renamed from: G */
    public void m11316G(V v, int i) {
        this.f18239c = i;
        if (this.f18238b == 1) {
            v.setTranslationY(this.f18237a + i);
        }
    }

    /* renamed from: H */
    public void m11315H(V v) {
        if (this.f18238b == 1) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f18240d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f18238b = 1;
        m11317F(v, this.f18237a + this.f18239c, 175L, C2584a.f11760c);
    }

    /* renamed from: I */
    public void m11314I(V v) {
        if (this.f18238b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f18240d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f18238b = 2;
        m11317F(v, 0, 225L, C2584a.f11761d);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo9424l(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f18237a = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return super.mo9424l(coordinatorLayout, v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: t */
    public void mo11128t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            m11315H(v);
        } else if (i2 >= 0) {
        } else {
            m11314I(v);
        }
    }
}
