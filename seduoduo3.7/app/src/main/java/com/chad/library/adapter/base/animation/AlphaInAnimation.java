package com.chad.library.adapter.base.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AlphaInAnimation.kt */
/* loaded from: classes.dex */
public final class AlphaInAnimation implements BaseAnimation {

    /* renamed from: a */
    public static final Companion f12453a = new Companion(null);

    /* renamed from: b */
    public final float f12454b;

    /* compiled from: AlphaInAnimation.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmOverloads
    public AlphaInAnimation() {
        this(0.0f, 1, null);
    }

    @JvmOverloads
    public AlphaInAnimation(float f) {
        this.f12454b = f;
    }

    @Override // com.chad.library.adapter.base.animation.BaseAnimation
    @NotNull
    /* renamed from: a */
    public Animator[] mo31924a(@NotNull View view) {
        Intrinsics.m3921d(view, "view");
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, "alpha", this.f12454b, 1.0f);
        Intrinsics.m3932a((Object) animator, "animator");
        animator.setDuration(300L);
        animator.setInterpolator(new LinearInterpolator());
        return new Animator[]{animator};
    }

    public /* synthetic */ AlphaInAnimation(float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f);
    }
}
