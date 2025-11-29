package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;

/* compiled from: TranslationAnimationCreator.java */
/* loaded from: classes.dex */
class y {

    /* compiled from: TranslationAnimationCreator.java */
    /* loaded from: classes.dex */
    private static class a extends AnimatorListenerAdapter {
        private final View o0;
        private final View p0;
        private final int q0;
        private final int r0;
        private int[] s0;
        private float t0;
        private float u0;
        private final float v0;
        private final float w0;

        a(View view, View view2, int i, int i2, float f, float f2) {
            this.p0 = view;
            this.o0 = view2;
            this.q0 = i - Math.round(this.p0.getTranslationX());
            this.r0 = i2 - Math.round(this.p0.getTranslationY());
            this.v0 = f;
            this.w0 = f2;
            this.s0 = (int[]) this.o0.getTag(R.id.transition_position);
            if (this.s0 != null) {
                this.o0.setTag(R.id.transition_position, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.s0 == null) {
                this.s0 = new int[2];
            }
            this.s0[0] = Math.round(this.q0 + this.p0.getTranslationX());
            this.s0[1] = Math.round(this.r0 + this.p0.getTranslationY());
            this.o0.setTag(R.id.transition_position, this.s0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.p0.setTranslationX(this.v0);
            this.p0.setTranslationY(this.w0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.t0 = this.p0.getTranslationX();
            this.u0 = this.p0.getTranslationY();
            this.p0.setTranslationX(this.v0);
            this.p0.setTranslationY(this.w0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.p0.setTranslationX(this.t0);
            this.p0.setTranslationY(this.u0);
        }
    }

    private y() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Animator a(View view, w wVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) wVar.f2070b.getTag(R.id.transition_position);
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
        a aVar = new a(view, wVar.f2070b, round, round2, translationX, translationY);
        ofPropertyValuesHolder.addListener(aVar);
        androidx.transition.a.a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }
}
