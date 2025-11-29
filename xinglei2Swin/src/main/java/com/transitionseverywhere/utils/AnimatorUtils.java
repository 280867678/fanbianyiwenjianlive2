package com.transitionseverywhere.utils;

import android.animation.Animator;
import android.animation.Animator.AnimatorPauseListener;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build.VERSION;
import android.util.Property;
import android.view.View;
import com.transitionseverywhere.PathMotion;

public class AnimatorUtils {
    private static final BaseAnimatorCompat IMPL;

    static class BaseAnimatorCompat {
        public void addPauseListener(Animator animator, AnimatorPauseListener animatorPauseListener) {
        }

        public boolean hasOverlappingRendering(View view) {
            return true;
        }

        public boolean isAnimatorStarted(Animator animator) {
            return false;
        }

        public ObjectAnimator ofFloat(View view, Property<View, Float> property, float f, float f2) {
            return null;
        }

        public ObjectAnimator ofInt(View view, Property<View, Integer> property, float f, float f2) {
            return null;
        }

        public <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, float f, float f2, float f3, float f4) {
            return null;
        }

        public <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, Path path) {
            return null;
        }

        public void pause(Animator animator) {
        }

        public void resume(Animator animator) {
        }

        BaseAnimatorCompat() {
        }
    }

    @TargetApi(14)
    static class IceCreamSandwichAnimatorCompat extends BaseAnimatorCompat {
        IceCreamSandwichAnimatorCompat() {
        }

        public void pause(Animator animator) {
            animator.cancel();
        }

        public <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, float f, float f2, float f3, float f4) {
            return PointFAnimator.ofPointF(t, pointFProperty, f, f2, f3, f4);
        }

        public <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, Path path) {
            return PathAnimatorCompat.ofPointF(t, pointFProperty, path);
        }

        public boolean isAnimatorStarted(Animator animator) {
            return animator.isStarted();
        }

        public ObjectAnimator ofFloat(View view, Property<View, Float> property, float f, float f2) {
            float floatValue = ((Float) property.get(view)).floatValue() * f;
            if (floatValue == ((Float) property.get(view)).floatValue() * f2) {
                return null;
            }
            property.set(view, Float.valueOf(floatValue));
            return ObjectAnimator.ofFloat(view, property, new float[]{f});
        }

        public ObjectAnimator ofInt(View view, Property<View, Integer> property, float f, float f2) {
            f = (int) (((float) ((Integer) property.get(view)).intValue()) * f);
            if (f == ((int) (((float) ((Integer) property.get(view)).intValue()) * f2))) {
                return null;
            }
            property.set(view, Integer.valueOf(f));
            return ObjectAnimator.ofInt(view, property, new int[]{f2});
        }
    }

    @TargetApi(16)
    static class JellyBeanCompat extends IceCreamSandwichAnimatorCompat {
        JellyBeanCompat() {
        }

        public boolean hasOverlappingRendering(View view) {
            return view.hasOverlappingRendering();
        }
    }

    @TargetApi(19)
    static class KitKatAnimatorCompat extends JellyBeanCompat {
        KitKatAnimatorCompat() {
        }

        public void addPauseListener(Animator animator, AnimatorPauseListener animatorPauseListener) {
            animator.addPauseListener(animatorPauseListener);
        }

        public void pause(Animator animator) {
            animator.pause();
        }

        public void resume(Animator animator) {
            animator.resume();
        }
    }

    @TargetApi(21)
    static class LollipopAnimatorCompat extends KitKatAnimatorCompat {
        LollipopAnimatorCompat() {
        }

        public <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, Path path) {
            return ObjectAnimator.ofObject(t, pointFProperty, null, path);
        }
    }

    static {
        int i = VERSION.SDK_INT;
        if (i >= 21) {
            IMPL = new LollipopAnimatorCompat();
        } else if (i >= 19) {
            IMPL = new KitKatAnimatorCompat();
        } else if (i >= 16) {
            IMPL = new JellyBeanCompat();
        } else if (i >= 14) {
            IMPL = new IceCreamSandwichAnimatorCompat();
        } else {
            IMPL = new BaseAnimatorCompat();
        }
    }

    public static void addPauseListener(Animator animator, AnimatorPauseListener animatorPauseListener) {
        IMPL.addPauseListener(animator, animatorPauseListener);
    }

    public static void pause(Animator animator) {
        IMPL.pause(animator);
    }

    public static void resume(Animator animator) {
        IMPL.resume(animator);
    }

    public static <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, float f, float f2, float f3, float f4) {
        return IMPL.ofPointF(t, pointFProperty, f, f2, f3, f4);
    }

    public static <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, Path path) {
        return path != null ? IMPL.ofPointF(t, pointFProperty, path) : null;
    }

    public static <T> Animator ofPointF(T t, PointFProperty<T> pointFProperty, PathMotion pathMotion, float f, float f2, float f3, float f4) {
        if (f == f3) {
            if (f2 == f4) {
                return null;
            }
        }
        if (pathMotion != null) {
            if (!pathMotion.equals(PathMotion.STRAIGHT_PATH_MOTION)) {
                return ofPointF(t, pointFProperty, pathMotion.getPath(f, f2, f3, f4));
            }
        }
        return ofPointF(t, pointFProperty, f, f2, f3, f4);
    }

    public static boolean isAnimatorStarted(Animator animator) {
        return IMPL.isAnimatorStarted(animator);
    }

    public static boolean hasOverlappingRendering(View view) {
        return IMPL.hasOverlappingRendering(view);
    }

    public static ObjectAnimator ofFloat(View view, Property<View, Float> property, float f, float f2) {
        return IMPL.ofFloat(view, property, f, f2);
    }

    public static ObjectAnimator ofInt(View view, Property<View, Integer> property, float f, float f2) {
        return IMPL.ofInt(view, property, f, f2);
    }
}
