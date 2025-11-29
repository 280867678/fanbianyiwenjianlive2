package com.slzhibo.library.p115ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationHelper */
/* loaded from: classes11.dex */
public class AnimationHelper {

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationHelper$OnAnimationCreateListener */
    /* loaded from: classes11.dex */
    public static abstract class OnAnimationCreateListener {
        public void onAnimationCreateFinish(@NonNull AnimationSet animationSet) {
        }

        public abstract void onAnimationCreated(@NonNull Animation animation);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationHelper$OnAnimatorCreateListener */
    /* loaded from: classes11.dex */
    public static abstract class OnAnimatorCreateListener {
        public void onAnimatorCreateFinish(@NonNull AnimatorSet animatorSet) {
        }

        public abstract void onAnimatorCreated(@NonNull Animator animator);
    }

    private AnimationHelper() {
    }

    public static AnimationBuilder asAnimation() {
        return new AnimationBuilder();
    }

    public static AnimatorBuilder asAnimator() {
        return new AnimatorBuilder();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationHelper$AnimationBuilder */
    /* loaded from: classes11.dex */
    public static class AnimationBuilder extends AnimationApi<AnimationBuilder> {
        public Animation toShow() {
            return toShow(null);
        }

        public Animation toShow(@Nullable OnAnimationCreateListener onAnimationCreateListener) {
            AnimationSet animationSet = new AnimationSet(false);
            if (this.configs != null) {
                for (int i = 0; i < this.configs.size(); i++) {
                    Animation $buildAnimation = this.configs.valueAt(i).$buildAnimation(false);
                    if ($buildAnimation.isFillEnabled()) {
                        animationSet.setFillEnabled(true);
                    }
                    if ($buildAnimation.getFillBefore()) {
                        animationSet.setFillBefore(true);
                    }
                    if ($buildAnimation.getFillAfter()) {
                        animationSet.setFillAfter(true);
                    }
                    if (onAnimationCreateListener != null) {
                        onAnimationCreateListener.onAnimationCreated($buildAnimation);
                    }
                    animationSet.addAnimation($buildAnimation);
                }
                if (onAnimationCreateListener != null) {
                    onAnimationCreateListener.onAnimationCreateFinish(animationSet);
                }
            }
            return animationSet;
        }

        public Animation toDismiss() {
            return toDismiss(null);
        }

        public Animation toDismiss(@Nullable OnAnimationCreateListener onAnimationCreateListener) {
            AnimationSet animationSet = new AnimationSet(false);
            if (this.configs != null) {
                for (int i = 0; i < this.configs.size(); i++) {
                    Animation $buildAnimation = this.configs.valueAt(i).$buildAnimation(true);
                    if ($buildAnimation.isFillEnabled()) {
                        animationSet.setFillEnabled(true);
                    }
                    if ($buildAnimation.getFillBefore()) {
                        animationSet.setFillBefore(true);
                    }
                    if ($buildAnimation.getFillAfter()) {
                        animationSet.setFillAfter(true);
                    }
                    if (onAnimationCreateListener != null) {
                        onAnimationCreateListener.onAnimationCreated($buildAnimation);
                    }
                    animationSet.addAnimation($buildAnimation);
                }
                if (onAnimationCreateListener != null) {
                    onAnimationCreateListener.onAnimationCreateFinish(animationSet);
                }
            }
            return animationSet;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationHelper$AnimatorBuilder */
    /* loaded from: classes11.dex */
    public static class AnimatorBuilder extends AnimationApi<AnimatorBuilder> {
        public Animator toShow() {
            return toShow(null);
        }

        public Animator toShow(@Nullable OnAnimatorCreateListener onAnimatorCreateListener) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (this.configs != null) {
                for (int i = 0; i < this.configs.size(); i++) {
                    Animator $buildAnimator = this.configs.valueAt(i).$buildAnimator(false);
                    if (onAnimatorCreateListener != null) {
                        onAnimatorCreateListener.onAnimatorCreated($buildAnimator);
                    }
                    animatorSet.playTogether($buildAnimator);
                }
                if (onAnimatorCreateListener != null) {
                    onAnimatorCreateListener.onAnimatorCreateFinish(animatorSet);
                }
            }
            return animatorSet;
        }

        public Animator toDismiss() {
            return toDismiss(null);
        }

        public Animator toDismiss(@Nullable OnAnimatorCreateListener onAnimatorCreateListener) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (this.configs != null) {
                for (int i = 0; i < this.configs.size(); i++) {
                    Animator $buildAnimator = this.configs.valueAt(i).$buildAnimator(true);
                    if (onAnimatorCreateListener != null) {
                        onAnimatorCreateListener.onAnimatorCreated($buildAnimator);
                    }
                    animatorSet.playTogether($buildAnimator);
                }
                if (onAnimatorCreateListener != null) {
                    onAnimatorCreateListener.onAnimatorCreateFinish(animatorSet);
                }
            }
            return animatorSet;
        }
    }
}
