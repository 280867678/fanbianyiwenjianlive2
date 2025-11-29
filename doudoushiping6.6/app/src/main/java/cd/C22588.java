package cd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.support.p022v7.widget.ScrollingTabContainerView;
import android.view.ViewPropertyAnimator;

/* renamed from: cd.̖̙̗̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22588 extends AnimatorListenerAdapter {

    /* renamed from: ̗̖̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68459 = false;

    /* renamed from: ̗̗̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ScrollingTabContainerView f68460;

    /* renamed from: ̗̙̗̖̖̖̙  reason: not valid java name and contains not printable characters */
    private int f68461;

    public C22588(ScrollingTabContainerView scrollingTabContainerView) {
        this.f68460 = scrollingTabContainerView;
    }

    /* renamed from: ̗ */
    public C22588 m69303(ViewPropertyAnimator viewPropertyAnimator, int i) {
        this.f68461 = i;
        this.f68460.̗̗̗̙̗̙̗ = viewPropertyAnimator;
        return this;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f68460.setVisibility(0);
        this.f68459 = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.f68459) {
            ScrollingTabContainerView scrollingTabContainerView = this.f68460;
            scrollingTabContainerView.̗̗̗̙̗̙̗ = null;
            scrollingTabContainerView.setVisibility(this.f68461);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f68459 = true;
    }
}
