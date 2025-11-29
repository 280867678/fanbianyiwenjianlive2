package com.seven.movie.player.mvp.p099ui.widget.listener;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.RelativeLayout;

/* renamed from: com.seven.movie.player.mvp.ui.widget.listener.MiniSizeUpdate */
/* loaded from: classes3.dex */
public class MiniSizeUpdate implements ValueAnimator.AnimatorUpdateListener {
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

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.targetView.getLayoutParams();
        float f = 1.0f - floatValue;
        layoutParams.width = (int) ((this.fromWidth * f) + (this.toWidth * floatValue));
        layoutParams.height = (int) ((this.fromHeight * f) + (this.toHeight * floatValue));
        int i = (int) ((this.fromMarginWidth * f) + (this.toMarginWidth * floatValue));
        layoutParams.rightMargin = i;
        layoutParams.leftMargin = i;
        int i2 = (int) ((this.fromMarginHeight * f) + (this.toMarginHeight * floatValue));
        layoutParams.bottomMargin = i2;
        layoutParams.topMargin = i2;
        this.targetView.setLayoutParams(layoutParams);
    }
}
