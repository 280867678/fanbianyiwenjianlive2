package com;

import android.animation.Animator;

/* compiled from: ۢۢۖۢۢۖۢۢۖۢۢۢۢۖۢۖۖۢۢۖۢۢۖۖۖۖۖۢۖۢ */
/* renamed from: com.oo */
/* loaded from: classes6.dex */
public class C11142oo implements Animator.AnimatorListener {

    /* renamed from: a */
    public final /* synthetic */ C11264pg f38084a;

    /* renamed from: b */
    public final /* synthetic */ C11265ph f38085b;

    public C11142oo(C11265ph phVar, C11264pg pgVar) {
        this.f38085b = phVar;
        this.f38084a = pgVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.f38085b.m34077a(1.0f, this.f38084a, true);
        C11264pg pgVar = this.f38084a;
        pgVar.f38533k = pgVar.f38527e;
        pgVar.f38534l = pgVar.f38528f;
        pgVar.f38535m = pgVar.f38529g;
        pgVar.m34081a((pgVar.f38532j + 1) % pgVar.f38531i.length);
        C11265ph phVar = this.f38085b;
        if (phVar.f38552f) {
            phVar.f38552f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f38084a.m34080a(false);
            return;
        }
        phVar.f38551e += 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f38085b.f38551e = 0.0f;
    }
}
