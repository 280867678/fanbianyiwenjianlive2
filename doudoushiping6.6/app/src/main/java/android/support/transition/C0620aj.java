package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;

/* renamed from: android.support.transition.aj */
/* loaded from: classes3.dex */
class C0620aj {
    C0620aj() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Animator m70626a(View view, C0618ah ahVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) ahVar.f2643b.getTag(C0568R.C0570id.transition_position);
        if (iArr != null) {
            f5 = (iArr[0] - i) + translationX;
            f6 = (iArr[1] - i2) + translationY;
        } else {
            f5 = f;
            f6 = f2;
        }
        int round = i + Math.round(f5 - translationX);
        int round2 = i2 + Math.round(f6 - translationY);
        view.setTranslationX(f5);
        view.setTranslationY(f6);
        if (f5 == f3 && f6 == f4) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat(View.TRANSLATION_X, f5, f3), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, f6, f4));
        C0622a aVar = new C0622a(view, ahVar.f2643b, round, round2, translationX, translationY);
        ofPropertyValuesHolder.addListener(aVar);
        C0596a.m70664a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    /* renamed from: android.support.transition.aj$a */
    /* loaded from: classes3.dex */
    private static class C0622a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f2649a;

        /* renamed from: b */
        private final View f2650b;

        /* renamed from: c */
        private final int f2651c;

        /* renamed from: d */
        private final int f2652d;

        /* renamed from: e */
        private int[] f2653e;

        /* renamed from: f */
        private float f2654f;

        /* renamed from: g */
        private float f2655g;

        /* renamed from: h */
        private final float f2656h;

        /* renamed from: i */
        private final float f2657i;

        private C0622a(View view, View view2, int i, int i2, float f, float f2) {
            this.f2650b = view;
            this.f2649a = view2;
            this.f2651c = i - Math.round(this.f2650b.getTranslationX());
            this.f2652d = i2 - Math.round(this.f2650b.getTranslationY());
            this.f2656h = f;
            this.f2657i = f2;
            this.f2653e = (int[]) this.f2649a.getTag(C0568R.C0570id.transition_position);
            if (this.f2653e != null) {
                this.f2649a.setTag(C0568R.C0570id.transition_position, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f2653e == null) {
                this.f2653e = new int[2];
            }
            this.f2653e[0] = Math.round(this.f2651c + this.f2650b.getTranslationX());
            this.f2653e[1] = Math.round(this.f2652d + this.f2650b.getTranslationY());
            this.f2649a.setTag(C0568R.C0570id.transition_position, this.f2653e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2650b.setTranslationX(this.f2656h);
            this.f2650b.setTranslationY(this.f2657i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f2654f = this.f2650b.getTranslationX();
            this.f2655g = this.f2650b.getTranslationY();
            this.f2650b.setTranslationX(this.f2656h);
            this.f2650b.setTranslationY(this.f2657i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f2650b.setTranslationX(this.f2654f);
            this.f2650b.setTranslationY(this.f2655g);
        }
    }
}
