package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;

@RestrictTo({Scope.LIBRARY_GROUP})
public class TextScale extends Transition {
    private static final String PROPNAME_SCALE = "android:textscale:scale";

    public void captureStartValues(@NonNull TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(@NonNull TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    private void captureValues(@NonNull TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            transitionValues.values.put(PROPNAME_SCALE, Float.valueOf(textView.getScaleX()));
        }
    }

    public Animator createAnimator(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        viewGroup = null;
        if (!(transitionValues == null || transitionValues2 == null || !(transitionValues.view instanceof TextView))) {
            View view = transitionValues2.view;
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                transitionValues = transitionValues.values;
                transitionValues2 = transitionValues2.values;
                String str = PROPNAME_SCALE;
                float f = 1.0f;
                transitionValues = transitionValues.get(str) != null ? ((Float) transitionValues.get(str)).floatValue() : 1065353216;
                if (transitionValues2.get(str) != null) {
                    f = ((Float) transitionValues2.get(str)).floatValue();
                }
                if (transitionValues == f) {
                    return null;
                }
                viewGroup = ValueAnimator.ofFloat(new float[]{transitionValues, f});
                viewGroup.addUpdateListener(new TextScale$1(this, textView));
            }
        }
        return viewGroup;
    }
}
