package com.seven.movie.player.mvp.ui.playercontroller;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayerSizeAnimationImpl$8CNTqS_bRGERROxviBXzjxoVjXI implements AnimatorUpdateListener {
    private final /* synthetic */ IVideoViewController f$0;

    public /* synthetic */ -$$Lambda$PlayerSizeAnimationImpl$8CNTqS_bRGERROxviBXzjxoVjXI(IVideoViewController iVideoViewController) {
        this.f$0 = iVideoViewController;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.provideContent().setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
