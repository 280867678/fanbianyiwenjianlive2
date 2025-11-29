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
import p063c.p118i.p119a.p166b.p168m.C2542a;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC0411c<V> {

    /* renamed from: a */
    private int f18051a = 0;

    /* renamed from: b */
    private int f18052b = 2;

    /* renamed from: c */
    private int f18053c = 0;

    /* renamed from: d */
    private ViewPropertyAnimator f18054d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    /* loaded from: classes.dex */
    public class C4654a extends AnimatorListenerAdapter {
        C4654a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f18054d = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: F */
    private void m20476F(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f18054d = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new C4654a());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: A */
    public boolean mo2543A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        return i == 2;
    }

    /* renamed from: G */
    public void mo16286G(V v, int i) {
        this.f18053c = i;
        if (this.f18052b == 1) {
            v.setTranslationY(this.f18051a + i);
        }
    }

    /* renamed from: H */
    public void mo16287H(V v) {
        if (this.f18052b == 1) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f18054d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f18052b = 1;
        m20476F(v, this.f18051a + this.f18053c, 175L, C2542a.f11726c);
    }

    /* renamed from: I */
    public void mo16288I(V v) {
        if (this.f18052b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f18054d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f18052b = 2;
        m20476F(v, 0, 225L, C2542a.f11727d);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: l */
    public boolean mo2558l(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f18051a = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return super.mo2558l(coordinatorLayout, v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: t */
    public void mo2566t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            mo16287H(v);
        } else if (i2 >= 0) {
        } else {
            mo16288I(v);
        }
    }
}
