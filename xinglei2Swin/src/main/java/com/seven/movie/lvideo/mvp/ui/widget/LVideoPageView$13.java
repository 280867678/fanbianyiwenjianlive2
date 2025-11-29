package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

class LVideoPageView$13 extends AnimatorListenerAdapter {
    final /* synthetic */ LVideoPageView this$0;
    final /* synthetic */ ImageView val$view;

    LVideoPageView$13(LVideoPageView lVideoPageView, ImageView imageView) {
        this.this$0 = lVideoPageView;
        this.val$view = imageView;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.layoutOperate.removeView(this.val$view);
    }
}
