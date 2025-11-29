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
import com.google.android.material.circularreveal.AbstractC4730c;

/* renamed from: com.google.android.material.circularreveal.a */
/* loaded from: classes.dex */
public final class C4726a {

    /* renamed from: com.google.android.material.circularreveal.a$a */
    /* loaded from: classes.dex */
    static class C4727a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ AbstractC4730c f18460a;

        C4727a(AbstractC4730c abstractC4730c) {
            this.f18460a = abstractC4730c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18460a.mo16993b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18460a.mo16992a();
        }
    }

    /* renamed from: a */
    public static Animator m21104a(AbstractC4730c abstractC4730c, float f, float f2, float f3) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(abstractC4730c, (Property<AbstractC4730c, V>) AbstractC4730c.C4733c.f18473a, (TypeEvaluator) AbstractC4730c.C4732b.f18471a, (Object[]) new AbstractC4730c.C4735e[]{new AbstractC4730c.C4735e(f, f2, f3)});
        if (Build.VERSION.SDK_INT >= 21) {
            AbstractC4730c.C4735e revealInfo = abstractC4730c.getRevealInfo();
            if (revealInfo == null) {
                throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
            }
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) abstractC4730c, (int) f, (int) f2, revealInfo.f18477c, f3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, createCircularReveal);
            return animatorSet;
        }
        return ofObject;
    }

    /* renamed from: b */
    public static Animator.AnimatorListener m21105b(AbstractC4730c abstractC4730c) {
        return new C4727a(abstractC4730c);
    }
}
