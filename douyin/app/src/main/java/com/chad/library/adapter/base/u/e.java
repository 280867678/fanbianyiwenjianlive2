package com.chad.library.adapter.base.u;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlideInLeftAnimation.kt */
/* loaded from: classes.dex */
public final class e implements b {
    @Override // com.chad.library.adapter.base.u.b
    @NotNull
    public Animator[] a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View rootView = view.getRootView();
        Intrinsics.checkExpressionValueIsNotNull(rootView, "view.rootView");
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, "translationX", -rootView.getWidth(), 0.0f);
        Intrinsics.checkExpressionValueIsNotNull(animator, "animator");
        animator.setDuration(400L);
        animator.setInterpolator(new DecelerateInterpolator(1.8f));
        return new Animator[]{animator};
    }
}
