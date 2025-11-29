package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import android.os.Build;
import android.view.View;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C6889a;
import com.transitionseverywhere.utils.PointFProperty;

/* compiled from: TranslationAnimationCreator.java */
@TargetApi(11)
/* renamed from: com.transitionseverywhere.p */
/* loaded from: classes2.dex */
public class C6885p {

    /* renamed from: a */
    public static final PointFProperty<View> f34733a;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f34733a = new PointFProperty<View>() { // from class: com.transitionseverywhere.p.1
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    view.setTranslationX(pointF.x);
                    view.setTranslationY(pointF.y);
                }
            };
        } else {
            f34733a = null;
        }
    }

    /* renamed from: a */
    public static Animator m4502a(View view, C6883n nVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) nVar.f34726a.getTag(C6833R.C6834id.transitionPosition);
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
        Animator a = C6889a.m4479a(view, f34733a, f6, f5, f3, f4);
        if (a != null) {
            C6887a aVar = new C6887a(view, nVar.f34726a, round, round2, translationX, translationY);
            transition.mo4652a(aVar);
            a.addListener(aVar);
            C6889a.m4482a(a, aVar);
            a.setInterpolator(timeInterpolator);
        }
        return a;
    }

    /* compiled from: TranslationAnimationCreator.java */
    /* renamed from: com.transitionseverywhere.p$a */
    /* loaded from: classes2.dex */
    private static class C6887a extends AnimatorListenerAdapter implements Transition.AbstractC6851d {

        /* renamed from: a */
        private final View f34734a;

        /* renamed from: b */
        private final View f34735b;

        /* renamed from: c */
        private final int f34736c;

        /* renamed from: d */
        private final int f34737d;

        /* renamed from: e */
        private int[] f34738e;

        /* renamed from: f */
        private float f34739f;

        /* renamed from: g */
        private float f34740g;

        /* renamed from: h */
        private final float f34741h;

        /* renamed from: i */
        private final float f34742i;

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: a */
        public void mo4500a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: c */
        public void mo4498c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: d */
        public void mo4497d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: e */
        public void mo4496e(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        private C6887a(View view, View view2, int i, int i2, float f, float f2) {
            this.f34735b = view;
            this.f34734a = view2;
            this.f34736c = i - Math.round(this.f34735b.getTranslationX());
            this.f34737d = i2 - Math.round(this.f34735b.getTranslationY());
            this.f34741h = f;
            this.f34742i = f2;
            this.f34738e = (int[]) this.f34734a.getTag(C6833R.C6834id.transitionPosition);
            if (this.f34738e != null) {
                this.f34734a.setTag(C6833R.C6834id.transitionPosition, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f34738e == null) {
                this.f34738e = new int[2];
            }
            this.f34738e[0] = Math.round(this.f34736c + this.f34735b.getTranslationX());
            this.f34738e[1] = Math.round(this.f34737d + this.f34735b.getTranslationY());
            this.f34734a.setTag(C6833R.C6834id.transitionPosition, this.f34738e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f34739f = this.f34735b.getTranslationX();
            this.f34740g = this.f34735b.getTranslationY();
            this.f34735b.setTranslationX(this.f34741h);
            this.f34735b.setTranslationY(this.f34742i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f34735b.setTranslationX(this.f34739f);
            this.f34735b.setTranslationY(this.f34740g);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: b */
        public void mo4499b(Transition transition) {
            this.f34735b.setTranslationX(this.f34741h);
            this.f34735b.setTranslationY(this.f34742i);
        }
    }
}
