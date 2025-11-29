package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.exoplayer2.DefaultRenderersFactory;

/* loaded from: classes10.dex */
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
            AnimatorListenerAdapter animatorListenerAdapter = this.mAnimatorListenerAdapter;
            if (animatorListenerAdapter != null) {
                this.mAnimatorSet.removeListener(animatorListenerAdapter);
            }
        }
        initAnimationListener();
        animation();
    }

    public void animation() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 1.0f);
        ofFloat.setDuration(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 1.1f, 0.8f, 1.0f);
        ofFloat2.setDuration(1000L);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 1.1f, 0.8f, 1.0f);
        ofFloat3.setDuration(1000L);
        this.mAnimatorSet = new AnimatorSet();
        this.mAnimatorSet.play(ofFloat2).with(ofFloat3);
        this.mAnimatorSet.play(animatorSet).after(ofFloat2);
        this.mAnimatorSet.setStartDelay(1000L);
        this.mAnimatorSet.start();
        this.mAnimatorSet.addListener(this.mAnimatorListenerAdapter);
    }

    public void initAnimationListener() {
        this.mAnimatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.seven.movie.commonres.widget.GamePicImageView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                GamePicImageView.this.animation();
            }
        };
    }
}
