package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes.dex */
class C4821a {

    /* renamed from: a */
    private Animator f18680a;

    /* renamed from: a */
    public void m9586a() {
        Animator animator = this.f18680a;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: b */
    public void m9585b() {
        this.f18680a = null;
    }

    /* renamed from: c */
    public void m9584c(Animator animator) {
        m9586a();
        this.f18680a = animator;
    }
}
