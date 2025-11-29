package com.seven.movie.player.mvp.ui.playercontroller;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayerSizeAnimationImpl$KT4dtOztdefumHF-OKF2vfBo504 implements AnimatorUpdateListener {
    private final /* synthetic */ boolean f$0;
    private final /* synthetic */ IVideoViewController f$1;
    private final /* synthetic */ View f$2;

    public /* synthetic */ -$$Lambda$PlayerSizeAnimationImpl$KT4dtOztdefumHF-OKF2vfBo504(boolean z, IVideoViewController iVideoViewController, View view) {
        this.f$0 = z;
        this.f$1 = iVideoViewController;
        this.f$2 = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        PlayerSizeAnimationImpl.lambda$playerMiniSize$1(this.f$0, this.f$1, this.f$2, valueAnimator);
    }
}
