package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;

/* loaded from: classes2.dex */
public class Rotate extends Transition {

    /* renamed from: K */
    public static final String[] f33943K = {"android:rotate:rotation"};

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        transitionValues.f6135a.put("android:rotate:rotation", Float.valueOf(transitionValues.f6136b.getRotation()));
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        transitionValues.f6135a.put("android:rotate:rotation", Float.valueOf(transitionValues.f6136b.getRotation()));
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return f33943K;
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        View view = transitionValues2.f6136b;
        float floatValue = ((Float) transitionValues.f6135a.get("android:rotate:rotation")).floatValue();
        float floatValue2 = ((Float) transitionValues2.f6135a.get("android:rotate:rotation")).floatValue();
        if (floatValue == floatValue2) {
            return null;
        }
        view.setRotation(floatValue);
        return ObjectAnimator.ofFloat(view, View.ROTATION, floatValue, floatValue2);
    }
}
