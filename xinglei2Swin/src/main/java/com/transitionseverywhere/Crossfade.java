package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build.VERSION;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.RectEvaluator;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;
import java.util.Map;

@TargetApi(14)
public class Crossfade extends Transition {
    public static final int FADE_BEHAVIOR_CROSSFADE = 0;
    public static final int FADE_BEHAVIOR_OUT_IN = 2;
    public static final int FADE_BEHAVIOR_REVEAL = 1;
    private static final String LOG_TAG = "Crossfade";
    private static final String PROPNAME_BITMAP = "android:crossfade:bitmap";
    private static final String PROPNAME_BOUNDS = "android:crossfade:bounds";
    private static final String PROPNAME_DRAWABLE = "android:crossfade:drawable";
    public static final int RESIZE_BEHAVIOR_NONE = 0;
    public static final int RESIZE_BEHAVIOR_SCALE = 1;
    private static RectEvaluator sRectEvaluator;
    private int mFadeBehavior = 1;
    private int mResizeBehavior = 1;

    public Crossfade setFadeBehavior(int i) {
        if (i >= 0 && i <= 2) {
            this.mFadeBehavior = i;
        }
        return this;
    }

    public int getFadeBehavior() {
        return this.mFadeBehavior;
    }

    public Crossfade setResizeBehavior(int i) {
        if (i >= 0 && i <= 1) {
            this.mResizeBehavior = i;
        }
        return this;
    }

    public int getResizeBehavior() {
        return this.mResizeBehavior;
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        Crossfade crossfade = this;
        TransitionValues transitionValues3 = transitionValues;
        TransitionValues transitionValues4 = transitionValues2;
        Animator animator = null;
        if (!(transitionValues3 == null || transitionValues4 == null)) {
            if (VERSION.SDK_INT >= 14) {
                if (sRectEvaluator == null) {
                    sRectEvaluator = new RectEvaluator();
                }
                boolean z = crossfade.mFadeBehavior != 1;
                final View view = transitionValues4.view;
                Map map = transitionValues3.values;
                Map map2 = transitionValues4.values;
                String str = PROPNAME_BOUNDS;
                Rect rect = (Rect) map.get(str);
                Rect rect2 = (Rect) map2.get(str);
                str = PROPNAME_BITMAP;
                Bitmap bitmap = (Bitmap) map.get(str);
                Bitmap bitmap2 = (Bitmap) map2.get(str);
                String str2 = PROPNAME_DRAWABLE;
                final BitmapDrawable bitmapDrawable = (BitmapDrawable) map.get(str2);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) map2.get(str2);
                if (!(bitmapDrawable == null || bitmapDrawable2 == null || bitmap.sameAs(bitmap2))) {
                    ObjectAnimator ofInt;
                    ViewGroupOverlayUtils.addCrossfadeOverlay(z, view, crossfade.mFadeBehavior, bitmapDrawable, bitmapDrawable2);
                    str = "alpha";
                    if (crossfade.mFadeBehavior == 2) {
                        ofInt = ObjectAnimator.ofInt(bitmapDrawable, str, new int[]{255, 0, 0});
                    } else {
                        ofInt = ObjectAnimator.ofInt(bitmapDrawable, str, new int[]{0});
                    }
                    ObjectAnimator objectAnimator = ofInt;
                    objectAnimator.addUpdateListener(new AnimatorUpdateListener() {
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            view.invalidate(bitmapDrawable.getBounds());
                        }
                    });
                    int i = crossfade.mFadeBehavior;
                    if (i == 2) {
                        animator = ObjectAnimator.ofFloat(view, View.ALPHA, new float[]{0.0f, 0.0f, 1.0f});
                    } else if (i == 0) {
                        animator = ObjectAnimator.ofFloat(view, View.ALPHA, new float[]{0.0f, 1.0f});
                    }
                    Animator animator2 = animator;
                    final boolean z2 = z;
                    final View view2 = view;
                    final BitmapDrawable bitmapDrawable3 = bitmapDrawable;
                    AnonymousClass2 anonymousClass2 = r0;
                    final BitmapDrawable bitmapDrawable4 = bitmapDrawable2;
                    AnonymousClass2 anonymousClass22 = new AnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            ViewGroupOverlayUtils.removeCrossfadeOverlay(z2, view2, Crossfade.this.mFadeBehavior, bitmapDrawable3, bitmapDrawable4);
                        }
                    };
                    objectAnimator.addListener(anonymousClass2);
                    Animator animatorSet = new AnimatorSet();
                    animatorSet.playTogether(new Animator[]{objectAnimator});
                    if (animator2 != null) {
                        animatorSet.playTogether(new Animator[]{animator2});
                    }
                    if (crossfade.mResizeBehavior == 1 && !rect.equals(rect2)) {
                        String str3 = "bounds";
                        ObjectAnimator ofObject = ObjectAnimator.ofObject(bitmapDrawable, str3, sRectEvaluator, new Object[]{rect, rect2});
                        animatorSet.playTogether(new Animator[]{ofObject});
                        if (crossfade.mResizeBehavior == 1) {
                            ofObject = ObjectAnimator.ofObject(bitmapDrawable2, str3, sRectEvaluator, new Object[]{rect, rect2});
                            animatorSet.playTogether(new Animator[]{ofObject});
                        }
                    }
                    return animatorSet;
                }
            }
        }
        return null;
    }

    private void captureValues(TransitionValues transitionValues) {
        if (VERSION.SDK_INT >= 14) {
            View view = transitionValues.view;
            Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            if (this.mFadeBehavior != 1) {
                rect.offset(view.getLeft(), view.getTop());
            }
            transitionValues.values.put(PROPNAME_BOUNDS, rect);
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Config.ARGB_8888);
            if (view instanceof TextureView) {
                createBitmap = ((TextureView) view).getBitmap();
            } else {
                view.draw(new Canvas(createBitmap));
            }
            transitionValues.values.put(PROPNAME_BITMAP, createBitmap);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(view.getResources(), createBitmap);
            bitmapDrawable.setBounds(rect);
            transitionValues.values.put(PROPNAME_DRAWABLE, bitmapDrawable);
        }
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }
}
