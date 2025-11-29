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
import com.google.android.material.circularreveal.AbstractC4752c;

/* renamed from: com.google.android.material.circularreveal.a */
/* loaded from: classes.dex */
public final class C4748a {

    /* renamed from: com.google.android.material.circularreveal.a$a */
    /* loaded from: classes.dex */
    static class C4749a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4752c f18473a;

        C4749a(AbstractC4752c abstractC4752c) {
            this.f18473a = abstractC4752c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18473a.mo9813b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18473a.mo9814a();
        }
    }

    /* renamed from: a */
    public static Animator m9841a(AbstractC4752c abstractC4752c, float f, float f2, float f3) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(abstractC4752c, (Property<AbstractC4752c, V>) AbstractC4752c.C4755c.f18486a, (TypeEvaluator) AbstractC4752c.C4754b.f18484a, (Object[]) new AbstractC4752c.C4757e[]{new AbstractC4752c.C4757e(f, f2, f3)});
        if (Build.VERSION.SDK_INT >= 21) {
            AbstractC4752c.C4757e revealInfo = abstractC4752c.getRevealInfo();
            if (revealInfo == null) {
                throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
            }
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) abstractC4752c, (int) f, (int) f2, revealInfo.f18490c, f3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, createCircularReveal);
            return animatorSet;
        }
        return ofObject;
    }

    /* renamed from: b */
    public static Animator.AnimatorListener m9840b(AbstractC4752c abstractC4752c) {
        return new C4749a(abstractC4752c);
    }
}
