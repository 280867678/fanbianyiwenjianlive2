package com.seven.movie.player.mvp.ui.playercontroller.page;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayerPageManager$TgWahRcqzrGuqA4sxyt1R6ZNo34 implements AnimatorUpdateListener {
    private final /* synthetic */ float f$0;

    public /* synthetic */ -$$Lambda$PlayerPageManager$TgWahRcqzrGuqA4sxyt1R6ZNo34(float f) {
        this.f$0 = f;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        PlayerPageManager.lambda$onFinishScroll$1(this.f$0, valueAnimator);
    }
}
