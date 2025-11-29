package com.seven.movie.commonres.utils;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R$anim;

public class AnimationUtil {
    private static final String TAG = "AnimationUtil";

    public static TranslateAnimation moveToViewBottom() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(500);
        return translateAnimation;
    }

    public static TranslateAnimation moveToViewLeft() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(500);
        return translateAnimation;
    }

    public static TranslateAnimation moveToViewRight() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(500);
        return translateAnimation;
    }

    public static TranslateAnimation moveRight2Self(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveSelf2Right(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveLeft2Self(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveSelf2Left(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveTop2Self(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveSelf2Top(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveSelf2Bottom(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveBottom2Self(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static TranslateAnimation moveToViewLocation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(500);
        return translateAnimation;
    }

    public static TranslateAnimation moveToView(long j, float f, long j2) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, f, 0, (float) j2);
        translateAnimation.setDuration(j);
        return translateAnimation;
    }

    public static TranslateAnimation moveToViewLocation(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration((long) i);
        return translateAnimation;
    }

    public static void doAction(View view, String str, float f, float f2, int i) {
        view = ObjectAnimator.ofFloat(view, str, new float[]{f, f2});
        view.setDuration((long) i);
        view.start();
    }

    public static void doActionListener(View view, String str, float f, float f2, int i, AnimatorListener animatorListener) {
        view = ObjectAnimator.ofFloat(view, str, new float[]{f, f2});
        if (view != null) {
            view.addListener(animatorListener);
        }
        view.setDuration((long) i);
        view.start();
    }

    public static void setStartAlphaAnimation(View view) {
        Animation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
        alphaAnimation.setDuration(300);
        view.setAnimation(alphaAnimation);
    }

    public static void setStopAlphaAnimation(View view) {
        Animation alphaAnimation = new AlphaAnimation(1.0f, 0.1f);
        alphaAnimation.setDuration(300);
        view.setAnimation(alphaAnimation);
    }

    public static void startLoginInAnimation(View view, View view2) {
        view.startAnimation(AnimationUtils.loadAnimation(AppManager.getAppManager().getTopActivity(), R$anim.push_left_out));
        view2.startAnimation(AnimationUtils.loadAnimation(AppManager.getAppManager().getTopActivity(), R$anim.push_left_in));
        view2.setVisibility(null);
    }

    public static void startLoginOutAnimation(View view, View view2) {
        view.startAnimation(AnimationUtils.loadAnimation(AppManager.getAppManager().getTopActivity(), R$anim.push_right_out));
        view2.startAnimation(AnimationUtils.loadAnimation(AppManager.getAppManager().getTopActivity(), R$anim.push_right_in));
        view2.setVisibility(null);
    }

    public static void startMoveToBottom(View view, int i) {
        view.setAnimation(moveToViewLocation(i));
    }

    public static void startBottomToGone(View view) {
        Animation alphaAnimation = new AlphaAnimation(1.0f, 0.1f);
        alphaAnimation.setDuration(200);
        view.setAnimation(alphaAnimation);
    }

    public static void startMoveToRight(final View view, int i, int i2) {
        int width = view.getWidth();
        i = ObjectAnimator.ofFloat(view, "translationX", new float[]{0.0f, (float) ((width * i) / 5)}).setDuration((long) i2);
        i.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setAlpha(0.4f);
            }
        });
        i.start();
    }

    public static void startMoveToLeft(final View view, int i, int i2, final AnimatorListenerAdapter animatorListenerAdapter) {
        i = ObjectAnimator.ofFloat(view, "translationX", new float[]{(float) ((view.getWidth() * i) / 5), 0.0f}).setDuration((long) i2);
        i.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator animator) {
                view.setAlpha(1.0f);
                animatorListenerAdapter.onAnimationStart(animator);
            }

            public void onAnimationEnd(Animator animator) {
                animatorListenerAdapter.onAnimationEnd(animator);
            }
        });
        i.start();
    }

    public static void startScaleAnimation(final Context context, final View view) {
        Animator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 1.0f});
        ofFloat.setDuration(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Animator animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat);
        Animator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 1.1f, 0.9f, 1.0f});
        ofFloat2.setDuration(450);
        ofFloat = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 1.1f, 0.9f, 1.0f});
        ofFloat.setDuration(450);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(ofFloat2).with(ofFloat);
        animatorSet2.play(animatorSet).after(ofFloat2);
        animatorSet2.setStartDelay(1000);
        animatorSet2.start();
        animatorSet2.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                AnimationUtil.startScaleAnimation(context, view);
            }
        });
    }
}
