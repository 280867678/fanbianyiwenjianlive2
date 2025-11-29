package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.RectEvaluator;
import com.transitionseverywhere.utils.ViewUtils;
import java.util.Map;

@TargetApi(14)
public class ChangeClipBounds extends Transition {
    private static final String PROPNAME_BOUNDS = "android:clipBounds:bounds";
    private static final String PROPNAME_CLIP = "android:clipBounds:clip";
    private static final String TAG = "ChangeTransform";
    public static final Property<View, Rect> VIEW_CLIP_BOUNDS;
    private static final String[] sTransitionProperties = new String[]{PROPNAME_CLIP};

    static {
        if (VERSION.SDK_INT >= 14) {
            VIEW_CLIP_BOUNDS = new Property<View, Rect>(Rect.class, "clipBounds") {
                public void set(View view, Rect rect) {
                    ViewUtils.setClipBounds(view, rect);
                }

                public Rect get(View view) {
                    return ViewUtils.getClipBounds(view);
                }
            };
        } else {
            VIEW_CLIP_BOUNDS = null;
        }
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (view.getVisibility() != 8) {
            Rect clipBounds = ViewUtils.getClipBounds(view);
            transitionValues.values.put(PROPNAME_CLIP, clipBounds);
            if (clipBounds == null) {
                transitionValues.values.put(PROPNAME_BOUNDS, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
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
        if (!(transitionValues == null || transitionValues2 == null)) {
            Map map = transitionValues.values;
            String str = PROPNAME_CLIP;
            if (map.containsKey(str)) {
                if (transitionValues2.values.containsKey(str)) {
                    Rect rect = (Rect) transitionValues.values.get(str);
                    Object obj = (Rect) transitionValues2.values.get(str);
                    if (rect == null && obj == null) {
                        return null;
                    }
                    String str2 = PROPNAME_BOUNDS;
                    if (rect == null) {
                        rect = (Rect) transitionValues.values.get(str2);
                    } else if (obj == null) {
                        obj = (Rect) transitionValues2.values.get(str2);
                    }
                    if (rect.equals(obj) != null) {
                        return null;
                    }
                    ViewUtils.setClipBounds(transitionValues2.view, rect);
                    viewGroup = new RectEvaluator(new Rect());
                    viewGroup = ObjectAnimator.ofObject(transitionValues2.view, VIEW_CLIP_BOUNDS, viewGroup, new Rect[]{rect, obj});
                }
            }
        }
        return viewGroup;
    }
}
