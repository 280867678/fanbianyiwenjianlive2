package com.seven.movie.player.mvp.p099ui.widget.listener;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.seven.movie.player.mvp.ui.widget.listener.PlayerMiniSizeUpdate */
/* loaded from: classes2.dex */
public class PlayerMiniSizeUpdate implements ValueAnimator.AnimatorUpdateListener {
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

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ViewGroup.LayoutParams layoutParams = this.videoContainer.getLayoutParams();
        float f = 1.0f - floatValue;
        layoutParams.height = (int) ((this.toHeight * floatValue) + (this.fromHeight * f));
        layoutParams.width = (int) ((this.toWidth * floatValue) + (this.fromWidth * f));
        this.videoContainer.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.videoElement.getLayoutParams();
        layoutParams2.height = (int) ((floatValue * this.toHeight) + (f * this.fromHeight));
        this.videoElement.setLayoutParams(layoutParams2);
    }
}
