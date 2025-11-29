package tencent.p311j8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: tencent.j8.d */
/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f11622a;

    /* renamed from: b */
    public final /* synthetic */ MotionStrategy f11623b;

    public ExtendedFloatingActionButton(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton extendedFloatingActionButton, MotionStrategy lVar) {
        this.f11623b = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f11622a = true;
        this.f11623b.mo7767b();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f11623b.mo7768a();
        if (!this.f11622a) {
            this.f11623b.mo7763f(null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f11623b.onAnimationStart(animator);
        this.f11622a = false;
    }
}
