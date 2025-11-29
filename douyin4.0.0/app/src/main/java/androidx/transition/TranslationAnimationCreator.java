package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;

/* renamed from: androidx.transition.z */
/* loaded from: classes.dex */
class TranslationAnimationCreator {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Animator m35375a(View view, TransitionValues xVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) xVar.f8886b.getTag(C1145R.C1147id.transition_position);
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
        C1199a aVar = new C1199a(view, xVar.f8886b, round, round2, translationX, translationY);
        ofPropertyValuesHolder.addListener(aVar);
        AnimatorUtils.m35526a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    /* compiled from: TranslationAnimationCreator.java */
    /* renamed from: androidx.transition.z$a */
    /* loaded from: classes.dex */
    private static class C1199a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f8892a;

        /* renamed from: b */
        private final View f8893b;

        /* renamed from: c */
        private final int f8894c;

        /* renamed from: d */
        private final int f8895d;

        /* renamed from: e */
        private int[] f8896e;

        /* renamed from: f */
        private float f8897f;

        /* renamed from: g */
        private float f8898g;

        /* renamed from: h */
        private final float f8899h;

        /* renamed from: i */
        private final float f8900i;

        C1199a(View view, View view2, int i, int i2, float f, float f2) {
            this.f8893b = view;
            this.f8892a = view2;
            this.f8894c = i - Math.round(this.f8893b.getTranslationX());
            this.f8895d = i2 - Math.round(this.f8893b.getTranslationY());
            this.f8899h = f;
            this.f8900i = f2;
            this.f8896e = (int[]) this.f8892a.getTag(C1145R.C1147id.transition_position);
            if (this.f8896e != null) {
                this.f8892a.setTag(C1145R.C1147id.transition_position, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f8896e == null) {
                this.f8896e = new int[2];
            }
            this.f8896e[0] = Math.round(this.f8894c + this.f8893b.getTranslationX());
            this.f8896e[1] = Math.round(this.f8895d + this.f8893b.getTranslationY());
            this.f8892a.setTag(C1145R.C1147id.transition_position, this.f8896e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8893b.setTranslationX(this.f8899h);
            this.f8893b.setTranslationY(this.f8900i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f8897f = this.f8893b.getTranslationX();
            this.f8898g = this.f8893b.getTranslationY();
            this.f8893b.setTranslationX(this.f8899h);
            this.f8893b.setTranslationY(this.f8900i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f8893b.setTranslationX(this.f8897f);
            this.f8893b.setTranslationY(this.f8898g);
        }
    }

    private TranslationAnimationCreator() {
    }
}
