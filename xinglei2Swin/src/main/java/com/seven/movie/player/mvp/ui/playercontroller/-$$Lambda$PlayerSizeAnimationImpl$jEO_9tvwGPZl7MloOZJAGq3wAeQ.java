package com.seven.movie.player.mvp.ui.playercontroller;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayerSizeAnimationImpl$jEO_9tvwGPZl7MloOZJAGq3wAeQ implements AnimatorUpdateListener {
    private final /* synthetic */ IVideoViewController f$0;
    private final /* synthetic */ View f$1;

    public /* synthetic */ -$$Lambda$PlayerSizeAnimationImpl$jEO_9tvwGPZl7MloOZJAGq3wAeQ(IVideoViewController iVideoViewController, View view) {
        this.f$0 = iVideoViewController;
        this.f$1 = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.showStatusView((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * ((float) this.f$0.provideStatusHeight(this.f$1.getContext()))));
    }
}
