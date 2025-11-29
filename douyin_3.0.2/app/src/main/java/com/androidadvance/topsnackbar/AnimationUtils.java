package com.androidadvance.topsnackbar;

import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;

/* renamed from: com.androidadvance.topsnackbar.a */
/* loaded from: classes.dex */
public class AnimationUtils {

    /* renamed from: a */
    public static final Interpolator f10153a = new LinearInterpolator();

    /* renamed from: b */
    public static final Interpolator f10154b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final Interpolator f10155c = new DecelerateInterpolator();

    /* compiled from: AnimationUtils.java */
    /* renamed from: com.androidadvance.topsnackbar.a$a  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationAnimation$AnimationListenerC1545a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: a */
    static float m28486a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    AnimationUtils() {
    }

    /* renamed from: a */
    static int m28485a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
