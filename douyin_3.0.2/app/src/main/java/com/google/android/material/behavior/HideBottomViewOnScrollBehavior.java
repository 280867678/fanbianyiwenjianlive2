package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.p202a.C3850a;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    protected static final int f21803a = 225;

    /* renamed from: b */
    protected static final int f21804b = 175;

    /* renamed from: c */
    private static final int f21805c = 1;

    /* renamed from: d */
    private static final int f21806d = 2;

    /* renamed from: e */
    private int f21807e = 0;

    /* renamed from: f */
    private int f21808f = 2;

    /* renamed from: g */
    private ViewPropertyAnimator f21809g;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6154a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6159a(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f21807e = v.getMeasuredHeight();
        return super.mo6159a(coordinatorLayout, (CoordinatorLayout) v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo6156a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        if (this.f21808f != 1 && i2 > 0) {
            mo15325c(v);
        } else if (this.f21808f != 2 && i2 < 0) {
            mo15327b(v);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo15327b(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f21809g;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f21808f = 2;
        m15380a((HideBottomViewOnScrollBehavior<V>) v, 0, 225L, C3850a.f21680d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo15325c(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f21809g;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f21808f = 1;
        m15380a((HideBottomViewOnScrollBehavior<V>) v, this.f21807e, 175L, C3850a.f21679c);
    }

    /* renamed from: a */
    private void m15380a(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f21809g = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.behavior.HideBottomViewOnScrollBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                HideBottomViewOnScrollBehavior.this.f21809g = null;
            }
        });
    }
}
