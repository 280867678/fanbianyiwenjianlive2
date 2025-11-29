package android.support.design.p017c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.os.Build;
import android.support.design.p017c.CircularRevealWidget;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;

/* renamed from: android.support.design.c.a */
/* loaded from: classes.dex */
public final class CircularRevealCompat {
    /* renamed from: a */
    public static Animator m25549a(CircularRevealWidget dVar, float f, float f2, float f3) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(dVar, (Property<CircularRevealWidget, V>) CircularRevealWidget.C0122b.f920a, (TypeEvaluator) CircularRevealWidget.C0121a.f918a, (Object[]) new CircularRevealWidget.C0124d[]{new CircularRevealWidget.C0124d(f, f2, f3)});
        if (Build.VERSION.SDK_INT < 21) {
            return ofObject;
        }
        CircularRevealWidget.C0124d revealInfo = dVar.getRevealInfo();
        if (revealInfo != null) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) dVar, (int) f, (int) f2, revealInfo.f924c, f3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, createCircularReveal);
            return animatorSet;
        }
        throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
    }

    /* renamed from: a */
    public static Animator.AnimatorListener m25550a(final CircularRevealWidget dVar) {
        return new AnimatorListenerAdapter() { // from class: android.support.design.c.a.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CircularRevealWidget.this.mo25530a();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                CircularRevealWidget.this.mo25529b();
            }
        };
    }
}
