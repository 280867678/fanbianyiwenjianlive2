package com.seven.movie.player.mvp.ui.widget.listener;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;

public class PlayerMiniSizeUpdate implements AnimatorUpdateListener {
    public float fromHeight;
    public float fromWidth;
    public float toHeight;
    public float toWidth;
    private View videoContainer;
    private View videoElement;

    public PlayerMiniSizeUpdate(View view, View view2) {
        this.videoContainer = view;
        this.videoElement = view2;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        LayoutParams layoutParams = this.videoContainer.getLayoutParams();
        float f = 1.0f - valueAnimator;
        layoutParams.height = (int) ((this.toHeight * valueAnimator) + (this.fromHeight * f));
        layoutParams.width = (int) ((this.toWidth * valueAnimator) + (this.fromWidth * f));
        this.videoContainer.setLayoutParams(layoutParams);
        layoutParams = this.videoElement.getLayoutParams();
        layoutParams.height = (int) ((valueAnimator * this.toHeight) + (f * this.fromHeight));
        this.videoElement.setLayoutParams(layoutParams);
    }
}
