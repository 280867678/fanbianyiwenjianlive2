package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import android.os.Build;
import android.view.View;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C5817a;
import com.transitionseverywhere.utils.PointFProperty;

/* compiled from: TranslationAnimationCreator.java */
@TargetApi(11)
/* renamed from: com.transitionseverywhere.p */
/* loaded from: classes2.dex */
public class C5813p {

    /* renamed from: a */
    public static final PointFProperty<View> f31100a;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f31100a = new PointFProperty<View>() { // from class: com.transitionseverywhere.p.1
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    view.setTranslationX(pointF.x);
                    view.setTranslationY(pointF.y);
                }
            };
        } else {
            f31100a = null;
        }
    }

    /* renamed from: a */
    public static Animator m4586a(View view, C5811n nVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) nVar.f31093a.getTag(C5761R.C5762id.transitionPosition);
        if (iArr != null) {
            f6 = (iArr[0] - i) + translationX;
            f5 = (iArr[1] - i2) + translationY;
        } else {
            f6 = f;
            f5 = f2;
        }
        int round = i + Math.round(f6 - translationX);
        int round2 = i2 + Math.round(f5 - translationY);
        view.setTranslationX(f6);
        view.setTranslationY(f5);
        Animator a = C5817a.m4563a(view, f31100a, f6, f5, f3, f4);
        if (a != null) {
            C5815a aVar = new C5815a(view, nVar.f31093a, round, round2, translationX, translationY);
            transition.mo4736a(aVar);
            a.addListener(aVar);
            C5817a.m4566a(a, aVar);
            a.setInterpolator(timeInterpolator);
        }
        return a;
    }

    /* compiled from: TranslationAnimationCreator.java */
    /* renamed from: com.transitionseverywhere.p$a */
    /* loaded from: classes2.dex */
    private static class C5815a extends AnimatorListenerAdapter implements Transition.AbstractC5779d {

        /* renamed from: a */
        private final View f31101a;

        /* renamed from: b */
        private final View f31102b;

        /* renamed from: c */
        private final int f31103c;

        /* renamed from: d */
        private final int f31104d;

        /* renamed from: e */
        private int[] f31105e;

        /* renamed from: f */
        private float f31106f;

        /* renamed from: g */
        private float f31107g;

        /* renamed from: h */
        private final float f31108h;

        /* renamed from: i */
        private final float f31109i;

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: a */
        public void mo4584a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: c */
        public void mo4582c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: d */
        public void mo4581d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: e */
        public void mo4580e(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        private C5815a(View view, View view2, int i, int i2, float f, float f2) {
            this.f31102b = view;
            this.f31101a = view2;
            this.f31103c = i - Math.round(this.f31102b.getTranslationX());
            this.f31104d = i2 - Math.round(this.f31102b.getTranslationY());
            this.f31108h = f;
            this.f31109i = f2;
            this.f31105e = (int[]) this.f31101a.getTag(C5761R.C5762id.transitionPosition);
            if (this.f31105e != null) {
                this.f31101a.setTag(C5761R.C5762id.transitionPosition, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f31105e == null) {
                this.f31105e = new int[2];
            }
            this.f31105e[0] = Math.round(this.f31103c + this.f31102b.getTranslationX());
            this.f31105e[1] = Math.round(this.f31104d + this.f31102b.getTranslationY());
            this.f31101a.setTag(C5761R.C5762id.transitionPosition, this.f31105e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f31106f = this.f31102b.getTranslationX();
            this.f31107g = this.f31102b.getTranslationY();
            this.f31102b.setTranslationX(this.f31108h);
            this.f31102b.setTranslationY(this.f31109i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f31102b.setTranslationX(this.f31106f);
            this.f31102b.setTranslationY(this.f31107g);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: b */
        public void mo4583b(Transition transition) {
            this.f31102b.setTranslationX(this.f31108h);
            this.f31102b.setTranslationY(this.f31109i);
        }
    }
}
