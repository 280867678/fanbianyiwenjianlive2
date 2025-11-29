package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;

@TargetApi(14)
public class CircularPropagation extends VisibilityPropagation {
    private static final String TAG = "CircularPropagation";
    private float mPropagationSpeed = 3.0f;

    public void setPropagationSpeed(float f) {
        if (f != 0.0f) {
            this.mPropagationSpeed = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    public long getStartDelay(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null && transitionValues2 == null) {
            return 0;
        }
        int viewX;
        Rect epicenter;
        int centerX;
        int centerY;
        double distance;
        if (transitionValues2 != null) {
            if (getViewVisibility(transitionValues) != 0) {
                transitionValues = transitionValues2;
                transitionValues2 = true;
                viewX = getViewX(transitionValues);
                transitionValues = getViewY(transitionValues);
                epicenter = transition.getEpicenter();
                if (epicenter == null) {
                    centerX = epicenter.centerX();
                    centerY = epicenter.centerY();
                } else {
                    int[] iArr = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    int round = Math.round(((float) (iArr[0] + (viewGroup.getWidth() / 2))) + viewGroup.getTranslationX());
                    centerY = Math.round(((float) (iArr[1] + (viewGroup.getHeight() / 2))) + viewGroup.getTranslationY());
                    centerX = round;
                }
                distance = distance((float) viewX, (float) transitionValues, (float) centerX, (float) centerY) / distance(0.0f, 0.0f, (float) viewGroup.getWidth(), (float) viewGroup.getHeight());
                viewGroup = transition.getDuration();
                if (viewGroup < null) {
                    viewGroup = 300;
                }
                viewGroup = (double) (((float) (viewGroup * ((long) transitionValues2))) / this.mPropagationSpeed);
                Double.isNaN(viewGroup);
                return Math.round(viewGroup * distance);
            }
        }
        transitionValues2 = -1;
        viewX = getViewX(transitionValues);
        transitionValues = getViewY(transitionValues);
        epicenter = transition.getEpicenter();
        if (epicenter == null) {
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            int round2 = Math.round(((float) (iArr2[0] + (viewGroup.getWidth() / 2))) + viewGroup.getTranslationX());
            centerY = Math.round(((float) (iArr2[1] + (viewGroup.getHeight() / 2))) + viewGroup.getTranslationY());
            centerX = round2;
        } else {
            centerX = epicenter.centerX();
            centerY = epicenter.centerY();
        }
        distance = distance((float) viewX, (float) transitionValues, (float) centerX, (float) centerY) / distance(0.0f, 0.0f, (float) viewGroup.getWidth(), (float) viewGroup.getHeight());
        viewGroup = transition.getDuration();
        if (viewGroup < null) {
            viewGroup = 300;
        }
        viewGroup = (double) (((float) (viewGroup * ((long) transitionValues2))) / this.mPropagationSpeed);
        Double.isNaN(viewGroup);
        return Math.round(viewGroup * distance);
    }

    private static double distance(float f, float f2, float f3, float f4) {
        return Math.hypot((double) (f3 - f), (double) (f4 - f2));
    }
}
