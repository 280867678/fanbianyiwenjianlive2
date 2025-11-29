package com.seven.movie.player.mvp.ui.widget.listener;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import android.widget.RelativeLayout.LayoutParams;

public class MiniSizeUpdate implements AnimatorUpdateListener {
    public float fromHeight;
    public float fromMarginHeight;
    public float fromMarginWidth;
    public float fromWidth;
    private View targetView;
    public float toHeight;
    public float toMarginHeight;
    public float toMarginWidth;
    public float toWidth;

    public MiniSizeUpdate(View view) {
        this.targetView = view;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        LayoutParams layoutParams = (LayoutParams) this.targetView.getLayoutParams();
        float f = 1.0f - valueAnimator;
        layoutParams.width = (int) ((this.fromWidth * f) + (this.toWidth * valueAnimator));
        layoutParams.height = (int) ((this.fromHeight * f) + (this.toHeight * valueAnimator));
        int i = (int) ((this.fromMarginWidth * f) + (this.toMarginWidth * valueAnimator));
        layoutParams.rightMargin = i;
        layoutParams.leftMargin = i;
        valueAnimator = (int) ((this.fromMarginHeight * f) + (this.toMarginHeight * valueAnimator));
        layoutParams.bottomMargin = valueAnimator;
        layoutParams.topMargin = valueAnimator;
        this.targetView.setLayoutParams(layoutParams);
    }
}
