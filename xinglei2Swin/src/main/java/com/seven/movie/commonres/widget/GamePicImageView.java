package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.exoplayer2.DefaultRenderersFactory;

public class GamePicImageView extends AppCompatImageView {
    private AnimatorListenerAdapter mAnimatorListenerAdapter;
    private AnimatorSet mAnimatorSet;

    public GamePicImageView(Context context) {
        this(context, null);
    }

    public GamePicImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GamePicImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        animation1();
    }

    public void animation1() {
        AnimatorSet animatorSet = this.mAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
            AnimatorListener animatorListener = this.mAnimatorListenerAdapter;
            if (animatorListener != null) {
                this.mAnimatorSet.removeListener(animatorListener);
            }
        }
        initAnimationListener();
        animation();
    }

    public void animation() {
        Animator ofFloat = ObjectAnimator.ofFloat(this, "alpha", new float[]{1.0f, 1.0f});
        ofFloat.setDuration(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Animator animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat);
        Animator ofFloat2 = ObjectAnimator.ofFloat(this, "scaleX", new float[]{1.0f, 1.1f, 0.8f, 1.0f});
        ofFloat2.setDuration(1000);
        ofFloat = ObjectAnimator.ofFloat(this, "scaleY", new float[]{1.0f, 1.1f, 0.8f, 1.0f});
        ofFloat.setDuration(1000);
        this.mAnimatorSet = new AnimatorSet();
        this.mAnimatorSet.play(ofFloat2).with(ofFloat);
        this.mAnimatorSet.play(animatorSet).after(ofFloat2);
        this.mAnimatorSet.setStartDelay(1000);
        this.mAnimatorSet.start();
        this.mAnimatorSet.addListener(this.mAnimatorListenerAdapter);
    }

    public void initAnimationListener() {
        this.mAnimatorListenerAdapter = new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                GamePicImageView.this.animation();
            }
        };
    }
}
