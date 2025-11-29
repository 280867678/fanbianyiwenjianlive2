package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import com.seven.movie.lvideo.R;

class LVideoPageView$18 extends AnimatorListenerAdapter {
    final /* synthetic */ LVideoPageView this$0;
    final /* synthetic */ ImageView val$img;

    LVideoPageView$18(LVideoPageView lVideoPageView, ImageView imageView) {
        this.this$0 = lVideoPageView;
        this.val$img = imageView;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.imgLike.setAlpha(1.0f);
        this.this$0.imgLike.setImageResource(R.mipmap.iv_ic_like_red);
        this.this$0.layoutOperate.removeView(this.val$img);
    }
}
