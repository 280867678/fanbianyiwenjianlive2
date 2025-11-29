package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition.TransitionListenerAdapter;
import com.transitionseverywhere.utils.AnimatorUtils;
import java.util.Map;

@TargetApi(14)
public class Fade extends Visibility {
    public static final int IN = 1;
    public static final int OUT = 2;
    static final String PROPNAME_ALPHA = "fade:alpha";

    private static class FadeAnimatorListener extends AnimatorListenerAdapter {
        private float mEndListenerAlpha;
        private boolean mLayerTypeChanged = false;
        private final View mView;

        public FadeAnimatorListener(View view, float f) {
            this.mView = view;
            this.mEndListenerAlpha = f;
        }

        public void onAnimationStart(Animator animator) {
            if (AnimatorUtils.hasOverlappingRendering(this.mView) != null && this.mView.getLayerType() == null) {
                this.mLayerTypeChanged = true;
                this.mView.setLayerType(2, null);
            }
        }

        public void onAnimationEnd(Animator animator) {
            this.mView.setAlpha(this.mEndListenerAlpha);
            if (this.mLayerTypeChanged != null) {
                this.mView.setLayerType(0, null);
            }
        }
    }

    public Fade(int i) {
        setMode(i);
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Fade);
        attributeSet = context.getInt(R.styleable.Fade_fadingMode, getMode());
        context.recycle();
        setMode(attributeSet);
    }

    public void captureStartValues(TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        View view = transitionValues.view;
        if (view != null) {
            transitionValues.values.put(PROPNAME_ALPHA, Float.valueOf(view.getAlpha()));
        }
    }

    private Animator createAnimation(final View view, float f, float f2, TransitionValues transitionValues) {
        final float alpha = view.getAlpha();
        f *= alpha;
        f2 *= alpha;
        if (transitionValues != null) {
            Map map = transitionValues.values;
            String str = PROPNAME_ALPHA;
            if (map.containsKey(str)) {
                transitionValues = ((Float) transitionValues.values.get(str)).floatValue();
                if (transitionValues != alpha) {
                    f = transitionValues;
                }
            }
        }
        view.setAlpha(f);
        f = ObjectAnimator.ofFloat(view, View.ALPHA, new float[]{f2});
        f.addListener(new FadeAnimatorListener(view, alpha));
        addListener(new TransitionListenerAdapter() {
            public void onTransitionEnd(Transition transition) {
                view.setAlpha(alpha);
            }
        });
        return f;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimation(view, null, 1.0f, transitionValues);
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimation(view, 1.0f, null, transitionValues);
    }
}
