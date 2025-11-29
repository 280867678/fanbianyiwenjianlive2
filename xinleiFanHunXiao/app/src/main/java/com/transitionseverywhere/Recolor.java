package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.transitionseverywhere.utils.IntProperty;

@TargetApi(14)
/* loaded from: classes12.dex */
public class Recolor extends Transition {
    public static final Property<ColorDrawable, Integer> COLORDRAWABLE_COLOR;
    private static final String PROPNAME_BACKGROUND = "android:recolor:background";
    private static final String PROPNAME_TEXT_COLOR = "android:recolor:textColor";
    public static final Property<TextView, Integer> TEXTVIEW_TEXT_COLOR;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            TEXTVIEW_TEXT_COLOR = new IntProperty<TextView>() { // from class: com.transitionseverywhere.Recolor.1
                public void setValue(TextView textView, int i) {
                    textView.setTextColor(i);
                }

                public Integer get(TextView textView) {
                    return 0;
                }
            }.optimize();
            COLORDRAWABLE_COLOR = new IntProperty<ColorDrawable>() { // from class: com.transitionseverywhere.Recolor.2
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

    public Recolor() {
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

    @Override // com.transitionseverywhere.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // com.transitionseverywhere.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    @Override // com.transitionseverywhere.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        View view = transitionValues2.view;
        Drawable drawable = (Drawable) transitionValues.values.get(PROPNAME_BACKGROUND);
        Drawable drawable2 = (Drawable) transitionValues2.values.get(PROPNAME_BACKGROUND);
        if ((drawable instanceof ColorDrawable) && (drawable2 instanceof ColorDrawable)) {
            ColorDrawable colorDrawable = (ColorDrawable) drawable;
            ColorDrawable colorDrawable2 = (ColorDrawable) drawable2;
            if (colorDrawable.getColor() != colorDrawable2.getColor()) {
                int color = colorDrawable2.getColor();
                colorDrawable2.setColor(colorDrawable.getColor());
                objectAnimator = ObjectAnimator.ofInt(colorDrawable2, COLORDRAWABLE_COLOR, colorDrawable.getColor(), color);
                objectAnimator.setEvaluator(new ArgbEvaluator());
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    int intValue = ((Integer) transitionValues.values.get(PROPNAME_TEXT_COLOR)).intValue();
                    int intValue2 = ((Integer) transitionValues2.values.get(PROPNAME_TEXT_COLOR)).intValue();
                    if (intValue != intValue2) {
                        textView.setTextColor(intValue2);
                        objectAnimator2 = ObjectAnimator.ofInt(textView, TEXTVIEW_TEXT_COLOR, intValue, intValue2);
                        objectAnimator2.setEvaluator(new ArgbEvaluator());
                    }
                }
                return TransitionUtils.mergeAnimators(objectAnimator, objectAnimator2);
            }
        }
        objectAnimator = null;
        if (view instanceof TextView) {
        }
        return TransitionUtils.mergeAnimators(objectAnimator, objectAnimator2);
    }
}
