package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class AnimatorTracker {
    @Nullable

    /* renamed from: a */
    public Animator f22804a;

    /* renamed from: a */
    public void m20852a(Animator animator) {
        m20853a();
        this.f22804a = animator;
    }

    /* renamed from: b */
    public void m20851b() {
        this.f22804a = null;
    }

    /* renamed from: a */
    public void m20853a() {
        Animator animator = this.f22804a;
        if (animator != null) {
            animator.cancel();
        }
    }
}
