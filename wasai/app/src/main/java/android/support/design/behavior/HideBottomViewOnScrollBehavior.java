package android.support.design.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.design.p015a.AnimationUtils;
import android.support.design.widget.CoordinatorLayout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC0176b<V> {

    /* renamed from: a */
    private int f875a = 0;

    /* renamed from: b */
    private int f876b = 2;

    /* renamed from: c */
    private ViewPropertyAnimator f877c;

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo25263a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo24943a(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f875a = v.getMeasuredHeight();
        return super.mo24943a(coordinatorLayout, (CoordinatorLayout) v, i);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public void mo25267a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4) {
        if (this.f876b != 1 && i2 > 0) {
            mo25564b(v);
        } else if (this.f876b != 2 && i2 < 0) {
            mo25566a((HideBottomViewOnScrollBehavior<V>) v);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo25566a(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f877c;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f876b = 2;
        m25596a((HideBottomViewOnScrollBehavior<V>) v, 0, 225L, AnimationUtils.f825d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo25564b(V v) {
        ViewPropertyAnimator viewPropertyAnimator = this.f877c;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        this.f876b = 1;
        m25596a((HideBottomViewOnScrollBehavior<V>) v, this.f875a, 175L, AnimationUtils.f824c);
    }

    /* renamed from: a */
    private void m25596a(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f877c = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.behavior.HideBottomViewOnScrollBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                HideBottomViewOnScrollBehavior.this.f877c = null;
            }
        });
    }
}
