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
import com.google.android.material.circularreveal.AbstractC4825c;

/* renamed from: com.google.android.material.circularreveal.a */
/* loaded from: classes.dex */
public final class C4821a {

    /* renamed from: com.google.android.material.circularreveal.a$a */
    /* loaded from: classes.dex */
    static class C4822a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4825c f18646a;

        C4822a(AbstractC4825c abstractC4825c) {
            this.f18646a = abstractC4825c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18646a.mo10723b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18646a.mo10724a();
        }
    }

    /* renamed from: a */
    public static Animator m10751a(AbstractC4825c abstractC4825c, float f, float f2, float f3) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(abstractC4825c, (Property<AbstractC4825c, V>) AbstractC4825c.C4828c.f18659a, (TypeEvaluator) AbstractC4825c.C4827b.f18657a, (Object[]) new AbstractC4825c.C4830e[]{new AbstractC4825c.C4830e(f, f2, f3)});
        if (Build.VERSION.SDK_INT >= 21) {
            AbstractC4825c.C4830e revealInfo = abstractC4825c.getRevealInfo();
            if (revealInfo == null) {
                throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
            }
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) abstractC4825c, (int) f, (int) f2, revealInfo.f18663c, f3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, createCircularReveal);
            return animatorSet;
        }
        return ofObject;
    }

    /* renamed from: b */
    public static Animator.AnimatorListener m10750b(AbstractC4825c abstractC4825c) {
        return new C4822a(abstractC4825c);
    }
}
