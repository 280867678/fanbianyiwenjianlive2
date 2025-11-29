package com.transitionseverywhere.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.TargetApi;
import androidx.annotation.Nullable;

@TargetApi(14)
/* loaded from: classes2.dex */
public class TransitionUtils {
    @Nullable
    /* renamed from: a */
    public static Animator m7441a(@Nullable Animator animator, @Nullable Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }
}
