package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes.dex */
class C4797a {

    /* renamed from: a */
    private Animator f18667a;

    /* renamed from: a */
    public void mo17297a() {
        Animator animator = this.f18667a;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: b */
    public void mo17298b() {
        this.f18667a = null;
    }

    /* renamed from: c */
    public void mo17299c(Animator animator) {
        mo17297a();
        this.f18667a = animator;
    }
}
