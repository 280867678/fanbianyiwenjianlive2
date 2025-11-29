package com.slzhibo.library.utils;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import com.slzhibo.library.R;
import com.wj.rebound.SimpleSpringListener;
import com.wj.rebound.Spring;
import com.wj.rebound.SpringConfig;
import com.wj.rebound.SpringSystem;

public class AnimUtils {

    public static class BezierEvaluator implements TypeEvaluator<Point> {
        private Point controllPoint;

        public BezierEvaluator(Point point) {
            this.controllPoint = point;
        }

        public Point evaluate(float f, Point point, Point point2) {
            float f2 = 1.0f - f;
            float f3 = f2 * f2;
            float f4 = ((float) point.x) * f3;
            float f5 = (2.0f * f) * f2;
            Point point3 = this.controllPoint;
            f *= f;
            return new Point((int) ((f4 + (((float) point3.x) * f5)) + (((float) point2.x) * f)), (int) (((f3 * ((float) point.y)) + (f5 * ((float) point3.y))) + (f * ((float) point2.y))));
        }
    }

    public static void playHideAnimation(View view) {
        playHideAnimation(view, 300);
    }

    public static void playHideAnimation(final View view, long j) {
        if (view != null && view.getVisibility() == 0) {
            Animation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(j);
            alphaAnimation.setFillAfter(0);
            alphaAnimation.setAnimationListener(new AnimationListener() {
                public void onAnimationRepeat(Animation animation) {
                }

                public void onAnimationStart(Animation animation) {
                }

                public void onAnimationEnd(Animation animation) {
                    view.setVisibility(4);
                }
            });
            view.startAnimation(alphaAnimation);
        }
    }

    public static void playScaleAnim(final View view) {
        Spring createSpring = SpringSystem.create().createSpring();
        createSpring.setCurrentValue(1.100000023841858d);
        createSpring.setSpringConfig(new SpringConfig(40.0d, 7.0d));
        createSpring.addListener(new SimpleSpringListener() {
            public void onSpringUpdate(Spring spring) {
                super.onSpringUpdate(spring);
                spring = (float) spring.getCurrentValue();
                view.setScaleX(spring);
                view.setScaleY(spring);
            }
        });
        createSpring.setEndValue(1.0d);
    }

    public static void playLiveScaleAnim(final View view) {
        Spring createSpring = SpringSystem.create().createSpring();
        createSpring.setCurrentValue(1.5d);
        createSpring.setSpringConfig(new SpringConfig(50.0d, 3.0d));
        createSpring.addListener(new SimpleSpringListener() {
            public void onSpringUpdate(Spring spring) {
                super.onSpringUpdate(spring);
                spring = (float) spring.getCurrentValue();
                view.setScaleX(spring);
                view.setScaleY(spring);
            }
        });
        createSpring.setEndValue(1.0d);
    }

    public static void playShakeAnim(View view) {
        tada(view).start();
    }

    public static ObjectAnimator tada(View view) {
        return tada(view, 1.0f);
    }

    public static ObjectAnimator tada(View view, float f) {
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(View.SCALE_X, new Keyframe[]{Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 0.9f), Keyframe.ofFloat(0.2f, 0.9f), Keyframe.ofFloat(0.3f, 1.1f), Keyframe.ofFloat(0.4f, 1.1f), Keyframe.ofFloat(0.5f, 1.1f), Keyframe.ofFloat(0.6f, 1.1f), Keyframe.ofFloat(0.7f, 1.1f), Keyframe.ofFloat(0.8f, 1.1f), Keyframe.ofFloat(0.9f, 1.1f), Keyframe.ofFloat(1.0f, 1.0f)});
        PropertyValuesHolder ofKeyframe2 = PropertyValuesHolder.ofKeyframe(View.SCALE_Y, new Keyframe[]{Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 0.9f), Keyframe.ofFloat(0.2f, 0.9f), Keyframe.ofFloat(0.3f, 1.1f), Keyframe.ofFloat(0.4f, 1.1f), Keyframe.ofFloat(0.5f, 1.1f), Keyframe.ofFloat(0.6f, 1.1f), Keyframe.ofFloat(0.7f, 1.1f), Keyframe.ofFloat(0.8f, 1.1f), Keyframe.ofFloat(0.9f, 1.1f), Keyframe.ofFloat(1.0f, 1.0f)});
        Property property = View.ROTATION;
        r1 = new Keyframe[11];
        float f2 = -3.0f * f;
        r1[1] = Keyframe.ofFloat(0.1f, f2);
        r1[2] = Keyframe.ofFloat(0.2f, f2);
        float f3 = 3.0f * f;
        r1[3] = Keyframe.ofFloat(0.3f, f3);
        r1[4] = Keyframe.ofFloat(0.4f, f2);
        r1[5] = Keyframe.ofFloat(0.5f, f3);
        r1[6] = Keyframe.ofFloat(0.6f, f2);
        r1[7] = Keyframe.ofFloat(0.7f, f3);
        r1[8] = Keyframe.ofFloat(0.8f, f2);
        r1[9] = Keyframe.ofFloat(0.9f, f3);
        r1[10] = Keyframe.ofFloat(1.0f, 0.0f);
        PropertyValuesHolder ofKeyframe3 = PropertyValuesHolder.ofKeyframe(property, r1);
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{ofKeyframe, ofKeyframe2, ofKeyframe3}).setDuration(1000);
    }

    public static ObjectAnimator nope(View view) {
        int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(R.dimen.spacing_medium);
        Property property = View.TRANSLATION_X;
        r2 = new Keyframe[8];
        float f = (float) (-dimensionPixelOffset);
        r2[1] = Keyframe.ofFloat(0.1f, f);
        float f2 = (float) dimensionPixelOffset;
        r2[2] = Keyframe.ofFloat(0.26f, f2);
        r2[3] = Keyframe.ofFloat(0.42f, f);
        r2[4] = Keyframe.ofFloat(0.58f, f2);
        r2[5] = Keyframe.ofFloat(0.74f, f);
        r2[6] = Keyframe.ofFloat(0.9f, f2);
        r2[7] = Keyframe.ofFloat(1.0f, 0.0f);
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(property, r2);
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{ofKeyframe}).setDuration(500);
    }

    public static void showBezier(Activity activity, View view, View view2, String str, ViewGroup viewGroup) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr);
        view2.getLocationInWindow(iArr2);
        final ImageView imageView = new ImageView(activity);
        imageView.setLayoutParams(new LayoutParams(60, 60));
        GlideUtils.loadImage((Context) activity, imageView, str, R.drawable.fq_ic_gift_default);
        viewGroup.addView(imageView);
        imageView.setX((float) iArr[0]);
        imageView.setY((float) iArr[1]);
        str = new Point(iArr[0], iArr[1]);
        viewGroup = new Point(iArr2[0], iArr2[1]);
        activity = ValueAnimator.ofObject(new BezierEvaluator(new Point((str.x + viewGroup.x) / 2, (int) (((float) (str.y + viewGroup.y)) * 0.8f))), new Object[]{str, viewGroup});
        activity.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Point point = (Point) valueAnimator.getAnimatedValue();
                imageView.setX((float) point.x);
                imageView.setY((float) point.y);
            }
        });
        activity.setDuration(4000);
        activity.setInterpolator(new AccelerateDecelerateInterpolator());
        activity.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                ViewGroup viewGroup = (ViewGroup) imageView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(imageView);
                }
            }
        });
        activity.start();
    }

    public static ObjectAnimator startShakeByPropertyAnim(View view, float f, long j) {
        if (view == null) {
            return null;
        }
        Property property = View.ROTATION;
        r1 = new Keyframe[11];
        float f2 = -f;
        r1[1] = Keyframe.ofFloat(0.1f, f2);
        r1[2] = Keyframe.ofFloat(0.2f, f);
        r1[3] = Keyframe.ofFloat(0.3f, f2);
        r1[4] = Keyframe.ofFloat(0.4f, f);
        r1[5] = Keyframe.ofFloat(0.5f, f2);
        r1[6] = Keyframe.ofFloat(0.6f, f);
        r1[7] = Keyframe.ofFloat(0.7f, f2);
        r1[8] = Keyframe.ofFloat(0.8f, f);
        r1[9] = Keyframe.ofFloat(0.9f, f2);
        r1[10] = Keyframe.ofFloat(1.0f, 0.0f);
        f = PropertyValuesHolder.ofKeyframe(property, r1);
        view = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{f});
        view.setDuration(j);
        view.setRepeatCount(Float.NaN);
        return view;
    }

    public static void stopAnim(ObjectAnimator objectAnimator, View view) {
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(null);
    }
}
