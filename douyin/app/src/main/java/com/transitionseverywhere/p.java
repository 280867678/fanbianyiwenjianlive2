package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import android.os.Build;
import android.view.View;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.h;

/* compiled from: TranslationAnimationCreator.java */
@TargetApi(11)
/* loaded from: classes2.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static final h<View> f9686a;

    /* compiled from: TranslationAnimationCreator.java */
    /* loaded from: classes2.dex */
    static class a extends h<View> {
        a() {
        }

        /* renamed from: a */
        public void set(View view, PointF pointF) {
            view.setTranslationX(pointF.x);
            view.setTranslationY(pointF.y);
        }
    }

    /* compiled from: TranslationAnimationCreator.java */
    /* loaded from: classes2.dex */
    private static class b extends AnimatorListenerAdapter implements Transition.f {
        private final View o0;
        private final View p0;
        private final int q0;
        private final int r0;
        private int[] s0;
        private float t0;
        private float u0;
        private final float v0;
        private final float w0;

        /* synthetic */ b(View view, View view2, int i, int i2, float f, float f2, a aVar) {
            this(view, view2, i, i2, f, f2);
        }

        @Override // com.transitionseverywhere.Transition.f
        public void a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            this.p0.setTranslationX(this.v0);
            this.p0.setTranslationY(this.w0);
        }

        @Override // com.transitionseverywhere.Transition.f
        public void c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void e(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.s0 == null) {
                this.s0 = new int[2];
            }
            this.s0[0] = Math.round(this.q0 + this.p0.getTranslationX());
            this.s0[1] = Math.round(this.r0 + this.p0.getTranslationY());
            this.o0.setTag(R.id.transitionPosition, this.s0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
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

        private b(View view, View view2, int i, int i2, float f, float f2) {
            this.p0 = view;
            this.o0 = view2;
            this.q0 = i - Math.round(this.p0.getTranslationX());
            this.r0 = i2 - Math.round(this.p0.getTranslationY());
            this.v0 = f;
            this.w0 = f2;
            this.s0 = (int[]) this.o0.getTag(R.id.transitionPosition);
            if (this.s0 != null) {
                this.o0.setTag(R.id.transitionPosition, null);
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f9686a = new a();
        } else {
            f9686a = null;
        }
    }

    public static Animator a(View view, n nVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) nVar.f9679a.getTag(R.id.transitionPosition);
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
        Animator a2 = com.transitionseverywhere.utils.a.a(view, f9686a, f6, f5, f3, f4);
        if (a2 != null) {
            b bVar = new b(view, nVar.f9679a, round, round2, translationX, translationY, null);
            transition.a(bVar);
            a2.addListener(bVar);
            com.transitionseverywhere.utils.a.a(a2, bVar);
            a2.setInterpolator(timeInterpolator);
        }
        return a2;
    }
}
