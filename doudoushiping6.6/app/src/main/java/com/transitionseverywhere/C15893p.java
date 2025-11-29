package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import android.os.Build;
import android.view.View;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.AbstractC15913h;
import com.transitionseverywhere.utils.C15897a;

@TargetApi(11)
/* renamed from: com.transitionseverywhere.p */
/* loaded from: classes5.dex */
public class C15893p {

    /* renamed from: a */
    public static final AbstractC15913h<View> f49404a;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f49404a = new AbstractC15913h<View>() { // from class: com.transitionseverywhere.p.1
                /* renamed from: a */
                public void set(View view, PointF pointF) {
                    view.setTranslationX(pointF.x);
                    view.setTranslationY(pointF.y);
                }
            };
        } else {
            f49404a = null;
        }
    }

    /* renamed from: a */
    public static Animator m24904a(View view, C15891n nVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) nVar.f49397a.getTag(C15837R.C15838id.transitionPosition);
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
        Animator a = C15897a.m24881a(view, f49404a, f6, f5, f3, f4);
        if (a != null) {
            C15895a aVar = new C15895a(view, nVar.f49397a, round, round2, translationX, translationY);
            transition.mo25053a(aVar);
            a.addListener(aVar);
            C15897a.m24884a(a, aVar);
            a.setInterpolator(timeInterpolator);
        }
        return a;
    }

    /* renamed from: com.transitionseverywhere.p$a */
    /* loaded from: classes5.dex */
    private static class C15895a extends AnimatorListenerAdapter implements Transition.AbstractC15856d {

        /* renamed from: a */
        private final View f49405a;

        /* renamed from: b */
        private final View f49406b;

        /* renamed from: c */
        private final int f49407c;

        /* renamed from: d */
        private final int f49408d;

        /* renamed from: e */
        private int[] f49409e;

        /* renamed from: f */
        private float f49410f;

        /* renamed from: g */
        private float f49411g;

        /* renamed from: h */
        private final float f49412h;

        /* renamed from: i */
        private final float f49413i;

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: a */
        public void mo24902a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: c */
        public void mo24900c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: d */
        public void mo24899d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: e */
        public void mo24898e(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        private C15895a(View view, View view2, int i, int i2, float f, float f2) {
            this.f49406b = view;
            this.f49405a = view2;
            this.f49407c = i - Math.round(this.f49406b.getTranslationX());
            this.f49408d = i2 - Math.round(this.f49406b.getTranslationY());
            this.f49412h = f;
            this.f49413i = f2;
            this.f49409e = (int[]) this.f49405a.getTag(C15837R.C15838id.transitionPosition);
            if (this.f49409e != null) {
                this.f49405a.setTag(C15837R.C15838id.transitionPosition, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f49409e == null) {
                this.f49409e = new int[2];
            }
            this.f49409e[0] = Math.round(this.f49407c + this.f49406b.getTranslationX());
            this.f49409e[1] = Math.round(this.f49408d + this.f49406b.getTranslationY());
            this.f49405a.setTag(C15837R.C15838id.transitionPosition, this.f49409e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f49410f = this.f49406b.getTranslationX();
            this.f49411g = this.f49406b.getTranslationY();
            this.f49406b.setTranslationX(this.f49412h);
            this.f49406b.setTranslationY(this.f49413i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f49406b.setTranslationX(this.f49410f);
            this.f49406b.setTranslationY(this.f49411g);
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: b */
        public void mo24901b(Transition transition) {
            this.f49406b.setTranslationX(this.f49412h);
            this.f49406b.setTranslationY(this.f49413i);
        }
    }
}
