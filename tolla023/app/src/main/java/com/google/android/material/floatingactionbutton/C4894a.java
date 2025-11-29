package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes.dex */
class C4894a {

    /* renamed from: a */
    private Animator f18853a;

    /* renamed from: a */
    public void m10496a() {
        Animator animator = this.f18853a;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: b */
    public void m10495b() {
        this.f18853a = null;
    }

    /* renamed from: c */
    public void m10494c(Animator animator) {
        m10496a();
        this.f18853a = animator;
    }
}
