package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.j */
/* loaded from: classes.dex */
public class TextScale extends Transition {

    /* renamed from: a */
    private static final String f22504a = "android:textscale:scale";

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(TransitionValues xVar) {
        m14638d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(TransitionValues xVar) {
        m14638d(xVar);
    }

    /* renamed from: d */
    private void m14638d(TransitionValues xVar) {
        if (xVar.f7500b instanceof TextView) {
            xVar.f7499a.put(f22504a, Float.valueOf(((TextView) xVar.f7500b).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo14641a(ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null || xVar2 == null || !(xVar.f7500b instanceof TextView) || !(xVar2.f7500b instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) xVar2.f7500b;
        Map<String, Object> map = xVar.f7499a;
        Map<String, Object> map2 = xVar2.f7499a;
        float f = 1.0f;
        float floatValue = map.get(f22504a) != null ? ((Float) map.get(f22504a)).floatValue() : 1.0f;
        if (map2.get(f22504a) != null) {
            f = ((Float) map2.get(f22504a)).floatValue();
        }
        if (floatValue == f) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.j.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(floatValue2);
                textView.setScaleY(floatValue2);
            }
        });
        return ofFloat;
    }
}
