package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Transition;

/* loaded from: classes.dex */
public class TranslationAnimationCreator {

    /* loaded from: classes.dex */
    private static class TransitionPositionListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* renamed from: a */
        public final View f6142a;

        /* renamed from: b */
        public final View f6143b;

        /* renamed from: c */
        public final int f6144c;

        /* renamed from: d */
        public final int f6145d;

        /* renamed from: e */
        public int[] f6146e;

        /* renamed from: f */
        public float f6147f;

        /* renamed from: g */
        public float f6148g;

        /* renamed from: h */
        public final float f6149h;

        /* renamed from: i */
        public final float f6150i;

        public TransitionPositionListener(View view, View view2, int i, int i2, float f, float f2) {
            this.f6143b = view;
            this.f6142a = view2;
            this.f6144c = i - Math.round(this.f6143b.getTranslationX());
            this.f6145d = i2 - Math.round(this.f6143b.getTranslationY());
            this.f6149h = f;
            this.f6150i = f2;
            this.f6146e = (int[]) this.f6142a.getTag(C0661R.C0664id.transition_position);
            if (this.f6146e != null) {
                this.f6142a.setTag(C0661R.C0664id.transition_position, null);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: a */
        public void mo7465a(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: b */
        public void mo19290b(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: c */
        public void mo7464c(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: d */
        public void mo7452d(@NonNull Transition transition) {
            this.f6143b.setTranslationX(this.f6149h);
            this.f6143b.setTranslationY(this.f6150i);
            transition.mo36476b(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* renamed from: e */
        public void mo19289e(@NonNull Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f6146e == null) {
                this.f6146e = new int[2];
            }
            this.f6146e[0] = Math.round(this.f6144c + this.f6143b.getTranslationX());
            this.f6146e[1] = Math.round(this.f6145d + this.f6143b.getTranslationY());
            this.f6142a.setTag(C0661R.C0664id.transition_position, this.f6146e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f6147f = this.f6143b.getTranslationX();
            this.f6148g = this.f6143b.getTranslationY();
            this.f6143b.setTranslationX(this.f6149h);
            this.f6143b.setTranslationY(this.f6150i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f6143b.setTranslationX(this.f6147f);
            this.f6143b.setTranslationY(this.f6148g);
        }
    }

    @Nullable
    /* renamed from: a */
    public static Animator m36461a(@NonNull View view, @NonNull TransitionValues transitionValues, int i, int i2, float f, float f2, float f3, float f4, @Nullable TimeInterpolator timeInterpolator, @NonNull Transition transition) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.f6136b.getTag(C0661R.C0664id.transition_position);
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
        TransitionPositionListener transitionPositionListener = new TransitionPositionListener(view, transitionValues.f6136b, round, round2, translationX, translationY);
        transition.mo36481a(transitionPositionListener);
        ofPropertyValuesHolder.addListener(transitionPositionListener);
        AnimatorUtils.m36651a(ofPropertyValuesHolder, transitionPositionListener);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }
}
