package com;

import android.view.animation.Animation;

/* compiled from: ۢۢۢۖۖۢۢۢۢۢۢۢۢۖۢۢۢۖۢۢۢۢۖۖۖۖۢۢۢۢ */
/* renamed from: com.n  reason: invalid class name */
/* loaded from: classes6.dex */
public class animationAnimation$AnimationListenerC8513n implements Animation.AnimationListener {

    /* renamed from: a */
    public final Animation.AnimationListener f27495a;

    public animationAnimation$AnimationListenerC8513n(Animation.AnimationListener animationListener) {
        this.f27495a = animationListener;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        Animation.AnimationListener animationListener = this.f27495a;
        if (animationListener != null) {
            animationListener.onAnimationRepeat(animation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        Animation.AnimationListener animationListener = this.f27495a;
        if (animationListener != null) {
            animationListener.onAnimationStart(animation);
        }
    }
}
