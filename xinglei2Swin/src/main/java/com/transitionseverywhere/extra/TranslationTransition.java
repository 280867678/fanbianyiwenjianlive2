package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.PathMotion;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.TransitionValues;
import com.transitionseverywhere.utils.AnimatorUtils;
import com.transitionseverywhere.utils.PointFProperty;

@TargetApi(14)
public class TranslationTransition extends Transition {
    private static final PointFProperty<View> TRANSLATION_PROPERTY;
    private static final String TRANSLATION_X = "TranslationTransition:translationX";
    private static final String TRANSLATION_Y = "TranslationTransition:translationY";

    static {
        if (VERSION.SDK_INT >= 14) {
            TRANSLATION_PROPERTY = new PointFProperty<View>() {
                public void set(View view, PointF pointF) {
                    view.setTranslationX(pointF.x);
                    view.setTranslationY(pointF.y);
                }

                public PointF get(View view) {
                    return new PointF(view.getTranslationX(), view.getTranslationY());
                }
            };
        } else {
            TRANSLATION_PROPERTY = null;
        }
    }

    public TranslationTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (view != null) {
            transitionValues.values.put(TRANSLATION_X, Float.valueOf(view.getTranslationX()));
            transitionValues.values.put(TRANSLATION_Y, Float.valueOf(transitionValues.view.getTranslationY()));
        }
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (!(transitionValues == null || transitionValues2 == null)) {
            PointFProperty pointFProperty = TRANSLATION_PROPERTY;
            if (pointFProperty != null) {
                View view = transitionValues2.view;
                PathMotion pathMotion = getPathMotion();
                viewGroup = transitionValues.values;
                String str = TRANSLATION_X;
                viewGroup = ((Float) viewGroup.get(str)).floatValue();
                transitionValues = transitionValues.values;
                String str2 = TRANSLATION_Y;
                return AnimatorUtils.ofPointF(view, pointFProperty, pathMotion, viewGroup, ((Float) transitionValues.get(str2)).floatValue(), ((Float) transitionValues2.values.get(str)).floatValue(), ((Float) transitionValues2.values.get(str2)).floatValue());
            }
        }
        return null;
    }
}
