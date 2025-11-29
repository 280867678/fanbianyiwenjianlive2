package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;
import com.transitionseverywhere.C4922R;
import com.transitionseverywhere.utils.TransitionUtils;

/* loaded from: classes2.dex */
public class Scale extends Visibility {

    /* renamed from: M */
    public float f33944M = 0.0f;

    public Scale() {
    }

    @NonNull
    /* renamed from: a */
    public Scale m7456a(float f) {
        if (f >= 0.0f) {
            this.f33944M = f;
            return this;
        }
        throw new IllegalArgumentException("disappearedScale cannot be negative!");
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo7453b(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        return m7455a(view, 1.0f, this.f33944M, transitionValues);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        super.mo7449c(transitionValues);
        transitionValues.f6135a.put("scale:scaleX", Float.valueOf(transitionValues.f6136b.getScaleX()));
        transitionValues.f6135a.put("scale:scaleY", Float.valueOf(transitionValues.f6136b.getScaleY()));
    }

    public Scale(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4922R.styleable.Scale);
        m7456a(obtainStyledAttributes.getFloat(C4922R.styleable.Scale_disappearedScale, this.f33944M));
        obtainStyledAttributes.recycle();
    }

    @Nullable
    /* renamed from: a */
    public final Animator m7455a(@NonNull final View view, float f, float f2, @Nullable TransitionValues transitionValues) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        float f3 = scaleX * f;
        float f4 = scaleX * f2;
        float f5 = f * scaleY;
        float f6 = f2 * scaleY;
        if (transitionValues != null) {
            Float f7 = (Float) transitionValues.f6135a.get("scale:scaleX");
            Float f8 = (Float) transitionValues.f6135a.get("scale:scaleY");
            if (!(f7 == null || f7.floatValue() == scaleX)) {
                f3 = f7.floatValue();
            }
            if (!(f8 == null || f8.floatValue() == scaleY)) {
                f5 = f8.floatValue();
            }
        }
        view.setScaleX(f3);
        view.setScaleY(f5);
        Animator a = TransitionUtils.m7441a(ObjectAnimator.ofFloat(view, View.SCALE_X, f3, f4), ObjectAnimator.ofFloat(view, View.SCALE_Y, f5, f6));
        mo36481a(new TransitionListenerAdapter() { // from class: com.transitionseverywhere.extra.Scale.1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* renamed from: d */
            public void mo7452d(@NonNull Transition transition) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
                transition.mo36476b(this);
            }
        });
        return a;
    }

    @Override // androidx.transition.Visibility
    @Nullable
    /* renamed from: a */
    public Animator mo7454a(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        return m7455a(view, this.f33944M, 1.0f, transitionValues);
    }
}
