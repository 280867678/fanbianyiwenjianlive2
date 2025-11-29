package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.p222a.C4213a;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    protected static final int f23829a = 225;

    /* renamed from: b */
    protected static final int f23830b = 175;

    /* renamed from: c */
    private static final int f23831c = 1;

    /* renamed from: d */
    private static final int f23832d = 2;

    /* renamed from: e */
    private int f23833e = 0;

    /* renamed from: f */
    private int f23834f = 2;

    /* renamed from: g */
    private ViewPropertyAnimator f23835g;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6083a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6088a(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f23833e = v.getMeasuredHeight();
        return super.mo6088a(coordinatorLayout, (CoordinatorLayout) v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo6085a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        if (this.f23834f != 1 && i2 > 0) {
            mo17910c(v);
        } else if (this.f23834f != 2 && i2 < 0) {
            mo17912b(v);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo17912b(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f23835g;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f23834f = 2;
        m17965a((HideBottomViewOnScrollBehavior<V>) v, 0, 225L, C4213a.f23706d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo17910c(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f23835g;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f23834f = 1;
        m17965a((HideBottomViewOnScrollBehavior<V>) v, this.f23833e, 175L, C4213a.f23705c);
    }

    /* renamed from: a */
    private void m17965a(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f23835g = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.behavior.HideBottomViewOnScrollBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                HideBottomViewOnScrollBehavior.this.f23835g = null;
            }
        });
    }
}
