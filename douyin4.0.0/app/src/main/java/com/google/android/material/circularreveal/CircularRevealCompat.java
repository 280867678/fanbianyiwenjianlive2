package com.google.android.material.circularreveal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import com.google.android.material.circularreveal.CircularRevealWidget;

/* renamed from: com.google.android.material.circularreveal.a */
/* loaded from: classes.dex */
public final class CircularRevealCompat {
    private CircularRevealCompat() {
    }

    /* renamed from: a */
    public static Animator m17584a(CircularRevealWidget bVar, float f, float f2, float f3) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(bVar, (Property<CircularRevealWidget, V>) CircularRevealWidget.C4266b.f24166a, (TypeEvaluator) CircularRevealWidget.C4265a.f24164a, (Object[]) new CircularRevealWidget.C4268d[]{new CircularRevealWidget.C4268d(f, f2, f3)});
        if (Build.VERSION.SDK_INT < 21) {
            return ofObject;
        }
        CircularRevealWidget.C4268d revealInfo = bVar.getRevealInfo();
        if (revealInfo != null) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) bVar, (int) f, (int) f2, revealInfo.f24171d, f3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, createCircularReveal);
            return animatorSet;
        }
        throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
    }

    /* renamed from: a */
    public static Animator m17583a(CircularRevealWidget bVar, float f, float f2, float f3, float f4) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(bVar, (Property<CircularRevealWidget, V>) CircularRevealWidget.C4266b.f24166a, (TypeEvaluator) CircularRevealWidget.C4265a.f24164a, (Object[]) new CircularRevealWidget.C4268d[]{new CircularRevealWidget.C4268d(f, f2, f3), new CircularRevealWidget.C4268d(f, f2, f4)});
        if (Build.VERSION.SDK_INT < 21) {
            return ofObject;
        }
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) bVar, (int) f, (int) f2, f3, f4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofObject, createCircularReveal);
        return animatorSet;
    }

    /* renamed from: a */
    public static Animator.AnimatorListener m17585a(final CircularRevealWidget bVar) {
        return new AnimatorListenerAdapter() { // from class: com.google.android.material.circularreveal.a.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CircularRevealWidget.this.mo17573a();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                CircularRevealWidget.this.mo17574K_();
            }
        };
    }
}
