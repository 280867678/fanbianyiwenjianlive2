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
    public static Animator m31389a(View view, TransitionValues xVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) xVar.f7500b.getTag(C0984R.C0986id.transition_position);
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
        C1038a aVar = new C1038a(view, xVar.f7500b, round, round2, translationX, translationY);
        ofPropertyValuesHolder.addListener(aVar);
        AnimatorUtils.m31540a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    /* compiled from: TranslationAnimationCreator.java */
    /* renamed from: androidx.transition.z$a */
    /* loaded from: classes.dex */
    private static class C1038a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f7506a;

        /* renamed from: b */
        private final View f7507b;

        /* renamed from: c */
        private final int f7508c;

        /* renamed from: d */
        private final int f7509d;

        /* renamed from: e */
        private int[] f7510e;

        /* renamed from: f */
        private float f7511f;

        /* renamed from: g */
        private float f7512g;

        /* renamed from: h */
        private final float f7513h;

        /* renamed from: i */
        private final float f7514i;

        C1038a(View view, View view2, int i, int i2, float f, float f2) {
            this.f7507b = view;
            this.f7506a = view2;
            this.f7508c = i - Math.round(this.f7507b.getTranslationX());
            this.f7509d = i2 - Math.round(this.f7507b.getTranslationY());
            this.f7513h = f;
            this.f7514i = f2;
            this.f7510e = (int[]) this.f7506a.getTag(C0984R.C0986id.transition_position);
            if (this.f7510e != null) {
                this.f7506a.setTag(C0984R.C0986id.transition_position, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f7510e == null) {
                this.f7510e = new int[2];
            }
            this.f7510e[0] = Math.round(this.f7508c + this.f7507b.getTranslationX());
            this.f7510e[1] = Math.round(this.f7509d + this.f7507b.getTranslationY());
            this.f7506a.setTag(C0984R.C0986id.transition_position, this.f7510e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7507b.setTranslationX(this.f7513h);
            this.f7507b.setTranslationY(this.f7514i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f7511f = this.f7507b.getTranslationX();
            this.f7512g = this.f7507b.getTranslationY();
            this.f7507b.setTranslationX(this.f7513h);
            this.f7507b.setTranslationY(this.f7514i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f7507b.setTranslationX(this.f7511f);
            this.f7507b.setTranslationY(this.f7512g);
        }
    }

    private TranslationAnimationCreator() {
    }
}
