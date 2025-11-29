package com;

import android.os.Build;
import android.view.View;
import android.view.animation.Animation;

/* compiled from: ۢۢۖۢۢۖۖۖۖۖۖۖۖۢۖۖۖۖۖۖۖۖۖۖۖۖۖۢۢۢ */
/* renamed from: com.ti */
/* loaded from: classes6.dex */
public class C13448ti extends animationAnimation$AnimationListenerC8513n {

    /* renamed from: b */
    public View f47026b;

    public C13448ti(View view, Animation.AnimationListener animationListener) {
        super(animationListener);
        this.f47026b = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (C7558hJ.m44572h(this.f47026b) || Build.VERSION.SDK_INT >= 24) {
            this.f47026b.post(new RunnableC13447th(this));
        } else {
            this.f47026b.setLayerType(0, null);
        }
        Animation.AnimationListener animationListener = this.f27495a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(animation);
        }
    }
}
