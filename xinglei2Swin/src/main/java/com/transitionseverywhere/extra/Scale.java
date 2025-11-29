package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.transitionseverywhere.R;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.Transition.TransitionListenerAdapter;
import com.transitionseverywhere.TransitionUtils;
import com.transitionseverywhere.TransitionValues;
import com.transitionseverywhere.Visibility;

@TargetApi(14)
public class Scale extends Visibility {
    static final String PROPNAME_SCALE_X = "scale:scaleX";
    static final String PROPNAME_SCALE_Y = "scale:scaleY";
    private float mDisappearedScale = 0.0f;

    public Scale(float f) {
        setDisappearedScale(f);
    }

    public void captureStartValues(TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        View view = transitionValues.view;
        if (view != null) {
            transitionValues.values.put(PROPNAME_SCALE_X, Float.valueOf(view.getScaleX()));
            transitionValues.values.put(PROPNAME_SCALE_Y, Float.valueOf(transitionValues.view.getScaleY()));
        }
    }

    public Scale setDisappearedScale(float f) {
        if (f >= 0.0f) {
            this.mDisappearedScale = f;
            return this;
        }
        throw new IllegalArgumentException("disappearedScale cannot be negative!");
    }

    public Scale(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Scale);
        setDisappearedScale(context.getFloat(R.styleable.Scale_disappearedScale, this.mDisappearedScale));
        context.recycle();
    }

    @Nullable
    private Animator createAnimation(final View view, float f, float f2, TransitionValues transitionValues) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        float f3 = scaleX * f;
        float f4 = scaleX * f2;
        f *= scaleY;
        f2 *= scaleY;
        if (transitionValues != null) {
            Float f5 = (Float) transitionValues.values.get(PROPNAME_SCALE_X);
            Float f6 = (Float) transitionValues.values.get(PROPNAME_SCALE_Y);
            if (!(f5 == null || f5.floatValue() == scaleX)) {
                f3 = f5.floatValue();
            }
            if (!(f6 == null || f6.floatValue() == scaleY)) {
                f = f6.floatValue();
            }
        }
        view.setScaleX(f3);
        view.setScaleY(f);
        f = TransitionUtils.mergeAnimators(ObjectAnimator.ofFloat(view, View.SCALE_X, new float[]{f3, f4}), ObjectAnimator.ofFloat(view, View.SCALE_Y, new float[]{f, f2}));
        addListener(new TransitionListenerAdapter() {
            public void onTransitionEnd(Transition transition) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return f;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimation(view, this.mDisappearedScale, 1.0f, transitionValues);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimation(view, 1.0f, this.mDisappearedScale, transitionValues);
    }
}
