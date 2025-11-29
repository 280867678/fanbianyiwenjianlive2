package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

public class ChangeScroll extends Transition {
    private static final String[] PROPERTIES = new String[]{PROPNAME_SCROLL_X, PROPNAME_SCROLL_Y};
    private static final String PROPNAME_SCROLL_X = "android:changeScroll:x";
    private static final String PROPNAME_SCROLL_Y = "android:changeScroll:y";

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void captureStartValues(@NonNull TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureEndValues(@NonNull TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Nullable
    public String[] getTransitionProperties() {
        return PROPERTIES;
    }

    private void captureValues(TransitionValues transitionValues) {
        transitionValues.values.put(PROPNAME_SCROLL_X, Integer.valueOf(transitionValues.view.getScrollX()));
        transitionValues.values.put(PROPNAME_SCROLL_Y, Integer.valueOf(transitionValues.view.getScrollY()));
    }

    @Nullable
    public Animator createAnimator(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        viewGroup = null;
        if (transitionValues == null) {
            return null;
        }
        if (transitionValues2 == null) {
            return null;
        }
        Animator ofInt;
        View view = transitionValues2.view;
        Map map = transitionValues.values;
        String str = PROPNAME_SCROLL_X;
        int intValue = ((Integer) map.get(str)).intValue();
        int intValue2 = ((Integer) transitionValues2.values.get(str)).intValue();
        transitionValues = transitionValues.values;
        String str2 = PROPNAME_SCROLL_Y;
        transitionValues = ((Integer) transitionValues.get(str2)).intValue();
        transitionValues2 = ((Integer) transitionValues2.values.get(str2)).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            ofInt = ObjectAnimator.ofInt(view, "scrollX", new int[]{intValue, intValue2});
        } else {
            ofInt = null;
        }
        if (transitionValues != transitionValues2) {
            view.setScrollY(transitionValues);
            viewGroup = ObjectAnimator.ofInt(view, "scrollY", new int[]{transitionValues, transitionValues2});
        }
        return TransitionUtils.mergeAnimators(ofInt, viewGroup);
    }
}
