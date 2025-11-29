package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;

@TargetApi(14)
public class Rotate extends Transition {
    private static final String PROPNAME_ROTATION = "android:rotate:rotation";

    public void captureStartValues(TransitionValues transitionValues) {
        transitionValues.values.put(PROPNAME_ROTATION, Float.valueOf(transitionValues.view.getRotation()));
    }

    public void captureEndValues(TransitionValues transitionValues) {
        transitionValues.values.put(PROPNAME_ROTATION, Float.valueOf(transitionValues.view.getRotation()));
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        if (transitionValues2 == null) {
            return null;
        }
        View view = transitionValues2.view;
        transitionValues = transitionValues.values;
        String str = PROPNAME_ROTATION;
        transitionValues = ((Float) transitionValues.get(str)).floatValue();
        if (transitionValues == ((Float) transitionValues2.values.get(str)).floatValue()) {
            return null;
        }
        view.setRotation(transitionValues);
        return ObjectAnimator.ofFloat(view, View.ROTATION, new float[]{transitionValues, transitionValues2});
    }
}
