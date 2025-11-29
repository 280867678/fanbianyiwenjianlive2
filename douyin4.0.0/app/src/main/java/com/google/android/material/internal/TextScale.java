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
    private static final String f24530a = "android:textscale:scale";

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(TransitionValues xVar) {
        m17223d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(TransitionValues xVar) {
        m17223d(xVar);
    }

    /* renamed from: d */
    private void m17223d(TransitionValues xVar) {
        if (xVar.f8886b instanceof TextView) {
            xVar.f8885a.put(f24530a, Float.valueOf(((TextView) xVar.f8886b).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public Animator mo17226a(ViewGroup viewGroup, TransitionValues xVar, TransitionValues xVar2) {
        if (xVar == null || xVar2 == null || !(xVar.f8886b instanceof TextView) || !(xVar2.f8886b instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) xVar2.f8886b;
        Map<String, Object> map = xVar.f8885a;
        Map<String, Object> map2 = xVar2.f8885a;
        float f = 1.0f;
        float floatValue = map.get(f24530a) != null ? ((Float) map.get(f24530a)).floatValue() : 1.0f;
        if (map2.get(f24530a) != null) {
            f = ((Float) map2.get(f24530a)).floatValue();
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
