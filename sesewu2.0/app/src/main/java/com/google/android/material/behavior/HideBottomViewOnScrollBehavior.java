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
import tencent.p682v7.AnimationUtils;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC0108c<V> {

    /* renamed from: a */
    public int f1999a = 0;

    /* renamed from: b */
    public int f2000b = 2;

    /* renamed from: c */
    public int f2001c = 0;

    /* renamed from: d */
    public ViewPropertyAnimator f2002d;

    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    /* loaded from: classes.dex */
    public class C0347a extends AnimatorListenerAdapter {
        public C0347a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f2002d = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
    }

    /* renamed from: B */
    public final void m11868B(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f2002d = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new C0347a());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: k */
    public boolean mo1832k(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f1999a = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: r */
    public void mo11826r(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            if (this.f2000b != 1) {
                ViewPropertyAnimator viewPropertyAnimator = this.f2002d;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    v.clearAnimation();
                }
                this.f2000b = 1;
                m11868B(v, this.f1999a + this.f2001c, 175L, AnimationUtils.f22477c);
            }
        } else if (i2 < 0 && this.f2000b != 2) {
            ViewPropertyAnimator viewPropertyAnimator2 = this.f2002d;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
                v.clearAnimation();
            }
            this.f2000b = 2;
            m11868B(v, 0, 225L, AnimationUtils.f22478d);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: x */
    public boolean mo11823x(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
