package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

@TargetApi(14)
public class Explode extends Visibility {
    private static final String PROPNAME_SCREEN_BOUNDS = "android:explode:screenBounds";
    private static final String TAG = "Explode";
    private static final TimeInterpolator sAccelerate = new AccelerateInterpolator();
    private static final TimeInterpolator sDecelerate = new DecelerateInterpolator();
    private int[] mTempLoc;

    public Explode() {
        this.mTempLoc = new int[2];
        setPropagation(new CircularPropagation());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTempLoc = new int[2];
        setPropagation(new CircularPropagation());
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        view.getLocationOnScreen(this.mTempLoc);
        int[] iArr = this.mTempLoc;
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth() + i;
        int height = view.getHeight() + i2;
        transitionValues.values.put(PROPNAME_SCREEN_BOUNDS, new Rect(i, i2, width, height));
    }

    public void captureStartValues(TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        captureValues(transitionValues);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        super.captureEndValues(transitionValues);
        captureValues(transitionValues);
    }

    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues2.values.get(PROPNAME_SCREEN_BOUNDS);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        calculateOut(viewGroup, rect, this.mTempLoc);
        viewGroup = this.mTempLoc;
        return TranslationAnimationCreator.createAnimation(view, transitionValues2, rect.left, rect.top, translationX + ((float) viewGroup[0]), translationY + ((float) viewGroup[1]), translationX, translationY, sDecelerate, this);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        float f;
        float f2;
        Rect rect = (Rect) transitionValues.values.get(PROPNAME_SCREEN_BOUNDS);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.view.getTag(R.id.transitionPosition);
        if (iArr != null) {
            f = ((float) (iArr[0] - rect.left)) + translationX;
            f2 = ((float) (iArr[1] - rect.top)) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f = translationX;
            f2 = translationY;
        }
        calculateOut(viewGroup, rect, this.mTempLoc);
        viewGroup = this.mTempLoc;
        return TranslationAnimationCreator.createAnimation(view, transitionValues, i, i2, translationX, translationY, f + ((float) viewGroup[0]), f2 + ((float) viewGroup[1]), sAccelerate, this);
    }

    private void calculateOut(View view, Rect rect, int[] iArr) {
        int width;
        int height;
        View view2 = view;
        view2.getLocationOnScreen(this.mTempLoc);
        int[] iArr2 = this.mTempLoc;
        int i = iArr2[0];
        int i2 = iArr2[1];
        Rect epicenter = getEpicenter();
        if (epicenter == null) {
            width = ((view.getWidth() / 2) + i) + Math.round(view.getTranslationX());
            height = ((view.getHeight() / 2) + i2) + Math.round(view.getTranslationY());
        } else {
            int centerX = epicenter.centerX();
            height = epicenter.centerY();
            width = centerX;
        }
        double centerX2 = (double) (rect.centerX() - width);
        double centerY = (double) (rect.centerY() - height);
        if (centerX2 == 0.0d && centerY == 0.0d) {
            centerY = (Math.random() * 2.0d) - 1.0d;
            centerX2 = (Math.random() * 2.0d) - 1.0d;
        } else {
            double d = centerY;
            centerY = centerX2;
            centerX2 = d;
        }
        double hypot = Math.hypot(centerY, centerX2);
        centerY /= hypot;
        centerX2 /= hypot;
        double calculateMaxDistance = calculateMaxDistance(view2, width - i, height - i2);
        iArr[0] = (int) Math.round(centerY * calculateMaxDistance);
        iArr[1] = (int) Math.round(calculateMaxDistance * centerX2);
    }

    private static double calculateMaxDistance(View view, int i, int i2) {
        return Math.hypot((double) Math.max(i, view.getWidth() - i), (double) Math.max(i2, view.getHeight() - i2));
    }
}
