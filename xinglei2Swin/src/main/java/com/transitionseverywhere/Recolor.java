package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.transitionseverywhere.utils.IntProperty;
import java.util.Map;

@TargetApi(14)
public class Recolor extends Transition {
    public static final Property<ColorDrawable, Integer> COLORDRAWABLE_COLOR;
    private static final String PROPNAME_BACKGROUND = "android:recolor:background";
    private static final String PROPNAME_TEXT_COLOR = "android:recolor:textColor";
    public static final Property<TextView, Integer> TEXTVIEW_TEXT_COLOR;

    static {
        if (VERSION.SDK_INT >= 14) {
            TEXTVIEW_TEXT_COLOR = new IntProperty<TextView>() {
                public void setValue(TextView textView, int i) {
                    textView.setTextColor(i);
                }

                public Integer get(TextView textView) {
                    return Integer.valueOf(null);
                }
            }.optimize();
            COLORDRAWABLE_COLOR = new IntProperty<ColorDrawable>() {
                public void setValue(ColorDrawable colorDrawable, int i) {
                    colorDrawable.setColor(i);
                }

                public Integer get(ColorDrawable colorDrawable) {
                    return Integer.valueOf(colorDrawable.getColor());
                }
            }.optimize();
            return;
        }
        TEXTVIEW_TEXT_COLOR = null;
        COLORDRAWABLE_COLOR = null;
    }

    public Recolor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void captureValues(TransitionValues transitionValues) {
        transitionValues.values.put(PROPNAME_BACKGROUND, transitionValues.view.getBackground());
        View view = transitionValues.view;
        if (view instanceof TextView) {
            transitionValues.values.put(PROPNAME_TEXT_COLOR, Integer.valueOf(((TextView) view).getCurrentTextColor()));
        }
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        viewGroup = null;
        if (transitionValues == null) {
            return null;
        }
        if (transitionValues2 == null) {
            return null;
        }
        Animator ofInt;
        TextView textView;
        View view = transitionValues2.view;
        Map map = transitionValues.values;
        String str = PROPNAME_BACKGROUND;
        Drawable drawable = (Drawable) map.get(str);
        Drawable drawable2 = (Drawable) transitionValues2.values.get(str);
        if ((drawable instanceof ColorDrawable) && (drawable2 instanceof ColorDrawable)) {
            ColorDrawable colorDrawable = (ColorDrawable) drawable;
            ColorDrawable colorDrawable2 = (ColorDrawable) drawable2;
            if (colorDrawable.getColor() != colorDrawable2.getColor()) {
                int color = colorDrawable2.getColor();
                colorDrawable2.setColor(colorDrawable.getColor());
                ofInt = ObjectAnimator.ofInt(colorDrawable2, COLORDRAWABLE_COLOR, new int[]{colorDrawable.getColor(), color});
                ofInt.setEvaluator(new ArgbEvaluator());
                if (view instanceof TextView) {
                    textView = (TextView) view;
                    transitionValues = transitionValues.values;
                    str = PROPNAME_TEXT_COLOR;
                    transitionValues = ((Integer) transitionValues.get(str)).intValue();
                    transitionValues2 = ((Integer) transitionValues2.values.get(str)).intValue();
                    if (transitionValues != transitionValues2) {
                        textView.setTextColor(transitionValues2);
                        viewGroup = ObjectAnimator.ofInt(textView, TEXTVIEW_TEXT_COLOR, new int[]{transitionValues, transitionValues2});
                        viewGroup.setEvaluator(new ArgbEvaluator());
                    }
                }
                return TransitionUtils.mergeAnimators(ofInt, viewGroup);
            }
        }
        ofInt = null;
        if (view instanceof TextView) {
            textView = (TextView) view;
            transitionValues = transitionValues.values;
            str = PROPNAME_TEXT_COLOR;
            transitionValues = ((Integer) transitionValues.get(str)).intValue();
            transitionValues2 = ((Integer) transitionValues2.values.get(str)).intValue();
            if (transitionValues != transitionValues2) {
                textView.setTextColor(transitionValues2);
                viewGroup = ObjectAnimator.ofInt(textView, TEXTVIEW_TEXT_COLOR, new int[]{transitionValues, transitionValues2});
                viewGroup.setEvaluator(new ArgbEvaluator());
            }
        }
        return TransitionUtils.mergeAnimators(ofInt, viewGroup);
    }
}
