package com.seven.movie.player.mvp.ui.fragment;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;

class HPlayerFragment$3 implements AnimatorUpdateListener {
    final /* synthetic */ HPlayerFragment this$0;
    final /* synthetic */ View val$layout;

    HPlayerFragment$3(HPlayerFragment hPlayerFragment, View view) {
        this.this$0 = hPlayerFragment;
        this.val$layout = view;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.val$layout.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.val$layout.requestLayout();
    }
}
