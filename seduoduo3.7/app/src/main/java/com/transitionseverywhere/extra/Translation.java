package com.transitionseverywhere.extra;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import com.transitionseverywhere.utils.TransitionUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Translation extends Transition {

    /* renamed from: K */
    public static final String[] f33948K = {"Translation:translationX", "Translation:translationY"};
    @Nullable

    /* renamed from: L */
    public static final Property<View, PointF> f33949L;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f33949L = new Property<View, PointF>(PointF.class, "translation") { // from class: com.transitionseverywhere.extra.Translation.1
                /* renamed from: a */
                public void set(@NonNull View view, @NonNull PointF pointF) {
                    view.setTranslationX(pointF.x);
                    view.setTranslationY(pointF.y);
                }

                /* renamed from: a */
                public PointF get(@NonNull View view) {
                    return new PointF(view.getTranslationX(), view.getTranslationY());
                }
            };
        } else {
            f33949L = null;
        }
    }

    public Translation() {
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m7448d(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m7448d(transitionValues);
    }

    /* renamed from: d */
    public final void m7448d(@NonNull TransitionValues transitionValues) {
        transitionValues.f6135a.put("Translation:translationX", Float.valueOf(transitionValues.f6136b.getTranslationX()));
        transitionValues.f6135a.put("Translation:translationY", Float.valueOf(transitionValues.f6136b.getTranslationY()));
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return f33948K;
    }

    public Translation(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        float floatValue = ((Float) transitionValues.f6135a.get("Translation:translationX")).floatValue();
        float floatValue2 = ((Float) transitionValues.f6135a.get("Translation:translationY")).floatValue();
        float floatValue3 = ((Float) transitionValues2.f6135a.get("Translation:translationX")).floatValue();
        float floatValue4 = ((Float) transitionValues2.f6135a.get("Translation:translationY")).floatValue();
        transitionValues2.f6136b.setTranslationX(floatValue);
        transitionValues2.f6136b.setTranslationY(floatValue2);
        if (Build.VERSION.SDK_INT >= 21 && f33949L != null) {
            return ObjectAnimator.ofObject(transitionValues2.f6136b, (Property<View, V>) f33949L, (TypeConverter) null, m36503h().mo19347a(floatValue, floatValue2, floatValue3, floatValue4));
        }
        if (floatValue == floatValue3) {
            objectAnimator = null;
        } else {
            objectAnimator = ObjectAnimator.ofFloat(transitionValues2.f6136b, View.TRANSLATION_X, floatValue, floatValue3);
        }
        if (floatValue2 != floatValue4) {
            objectAnimator2 = ObjectAnimator.ofFloat(transitionValues2.f6136b, View.TRANSLATION_Y, floatValue2, floatValue4);
        }
        return TransitionUtils.m7441a(objectAnimator, objectAnimator2);
    }
}
