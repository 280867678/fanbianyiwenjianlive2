package com.slzhibo.library.ui.view.gift;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.graphics.drawable.AnimationDrawable;
import android.view.View;
import android.widget.ImageView;

public class GiftAnimationUtil {
    public static ObjectAnimator createFlyFromLtoR(View view, float f, float f2, int i, TimeInterpolator timeInterpolator) {
        view = ObjectAnimator.ofFloat(view, "translationX", new float[]{f, f2});
        view.setInterpolator(timeInterpolator);
        view.setDuration((long) i);
        return view;
    }

    public static ObjectAnimator createFlyFromRtoL(View view, float f, float f2, int i, TimeInterpolator timeInterpolator) {
        view = ObjectAnimator.ofFloat(view, "translationX", new float[]{f, f2});
        view.setInterpolator(timeInterpolator);
        view.setDuration((long) i);
        return view;
    }

    public static AnimationDrawable startAnimationDrawable(ImageView imageView) {
        AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
        if (animationDrawable != null) {
            imageView.setVisibility(0);
            animationDrawable.start();
        }
        return animationDrawable;
    }

    public static void setAnimationDrawable(ImageView imageView, AnimationDrawable animationDrawable) {
        imageView.setBackground(animationDrawable);
    }

    public static ObjectAnimator scaleGiftNum(View view) {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("scaleX", new float[]{1.4f, 0.7f, 1.0f});
        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("scaleY", new float[]{1.4f, 0.7f, 1.0f});
        PropertyValuesHolder ofFloat3 = PropertyValuesHolder.ofFloat("alpha", new float[]{1.0f, 0.0f, 1.0f});
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{ofFloat, ofFloat2, ofFloat3}).setDuration(200);
    }

    public static ObjectAnimator createFadeAnimator(View view, float f, float f2, int i, int i2) {
        f2 = PropertyValuesHolder.ofFloat("translationY", new float[]{f, f2});
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("alpha", new float[]{1.0f, 0.0f});
        view = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{f2, ofFloat});
        view.setStartDelay((long) i2);
        view.setDuration((long) i);
        return view;
    }

    public static AnimatorSet startAnimation(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimator).before(objectAnimator2);
        animatorSet.start();
        return animatorSet;
    }

    public static AnimatorSet startAnimation(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2, ObjectAnimator objectAnimator3, ObjectAnimator objectAnimator4, ObjectAnimator objectAnimator5) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimator).before(objectAnimator2);
        animatorSet.play(objectAnimator3).after(objectAnimator2);
        animatorSet.play(objectAnimator4).after(objectAnimator3);
        animatorSet.play(objectAnimator5).after(objectAnimator4);
        animatorSet.start();
        return animatorSet;
    }
}
