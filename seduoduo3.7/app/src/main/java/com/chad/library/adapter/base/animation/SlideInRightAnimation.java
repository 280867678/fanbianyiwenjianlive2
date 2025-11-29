package com.chad.library.adapter.base.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlideInRightAnimation.kt */
/* loaded from: classes.dex */
public final class SlideInRightAnimation implements BaseAnimation {
    @Override // com.chad.library.adapter.base.animation.BaseAnimation
    @NotNull
    /* renamed from: a */
    public Animator[] mo31924a(@NotNull View view) {
        Intrinsics.m3921d(view, "view");
        View rootView = view.getRootView();
        Intrinsics.m3932a((Object) rootView, "view.rootView");
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, "translationX", rootView.getWidth(), 0.0f);
        Intrinsics.m3932a((Object) animator, "animator");
        animator.setDuration(400L);
        animator.setInterpolator(new DecelerateInterpolator(1.8f));
        return new Animator[]{animator};
    }
}
