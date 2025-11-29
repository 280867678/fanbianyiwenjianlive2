package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: d  reason: collision with root package name */
    protected static final int f6798d = 225;
    protected static final int e = 175;
    private static final int f = 1;
    private static final int g = 2;

    /* renamed from: a  reason: collision with root package name */
    private int f6799a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f6800b = 2;

    /* renamed from: c  reason: collision with root package name */
    private ViewPropertyAnimator f6801c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f6801c = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f6801c;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f6800b = 1;
        a((HideBottomViewOnScrollBehavior<V>) v, this.f6799a, 175L, com.google.android.material.a.a.f6758c);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        return i == 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f6801c;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f6800b = 2;
        a((HideBottomViewOnScrollBehavior<V>) v, 0, 225L, com.google.android.material.a.a.f6759d);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f6799a = v.getMeasuredHeight();
        return super.a(coordinatorLayout, (CoordinatorLayout) v, i);
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        if (this.f6800b != 1 && i2 > 0) {
            b(v);
        } else if (this.f6800b != 2 && i2 < 0) {
            c(v);
        }
    }

    private void a(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f6801c = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new a());
    }
}
