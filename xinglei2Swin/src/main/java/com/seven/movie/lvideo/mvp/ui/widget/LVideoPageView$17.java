package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.seven.movie.lvideo.R;

class LVideoPageView$17 extends AnimatorListenerAdapter {
    final /* synthetic */ LVideoPageView this$0;

    LVideoPageView$17(LVideoPageView lVideoPageView) {
        this.this$0 = lVideoPageView;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.imgNotice.setRotation(0.0f);
        this.this$0.imgNotice.setImageResource(R.mipmap.iv_ic_followed);
        LVideoPageView lVideoPageView = this.this$0;
        LVideoPageView.access$500(lVideoPageView, lVideoPageView.imgNotice, 0.0f, 1.0f, 500, 0.4f).addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
    }
}
