package com.androidkun.xtablayout;

import android.support.p019v4.view.animation.FastOutLinearInInterpolator;
import android.support.p019v4.view.animation.FastOutSlowInInterpolator;
import android.support.p019v4.view.animation.LinearOutSlowInInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: com.androidkun.xtablayout.a */
/* loaded from: classes2.dex */
class C3167a {

    /* renamed from: a */
    static final Interpolator f9540a = new LinearInterpolator();

    /* renamed from: b */
    static final Interpolator f9541b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    static final Interpolator f9542c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    static final Interpolator f9543d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    static final Interpolator f9544e = new DecelerateInterpolator();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float m61471a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    C3167a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m61470a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }

    /* renamed from: com.androidkun.xtablayout.a$a  reason: invalid class name */
    /* loaded from: classes2.dex */
    static class animationAnimation$AnimationListenerC3168a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        animationAnimation$AnimationListenerC3168a() {
        }
    }
}
