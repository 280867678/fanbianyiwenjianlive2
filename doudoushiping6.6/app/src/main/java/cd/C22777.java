package cd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.support.p022v7.widget.ActionBarOverlayLayout;

/* renamed from: cd.̗̖̙̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22777 extends AnimatorListenerAdapter {

    /* renamed from: ̗̙̗̖̗̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionBarOverlayLayout f68913;

    public C22777(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f68913 = actionBarOverlayLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f68913;
        actionBarOverlayLayout.̗̖̗̙̙̗̙ = null;
        actionBarOverlayLayout.̗̙̗̙̙̙̗ = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f68913;
        actionBarOverlayLayout.̗̖̗̙̙̗̙ = null;
        actionBarOverlayLayout.̗̙̗̙̙̙̗ = false;
    }
}
