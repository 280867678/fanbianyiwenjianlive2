package com;

import android.animation.ValueAnimator;

/* compiled from: ۢۢۖۢۖۖۖۢۢۖۖۢۢۢۖۢۢۖۢۖۖۢۖۖۢۢۖۢۖۢ */
/* renamed from: com.nE */
/* loaded from: classes6.dex */
public class C8518nE implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C11264pg f27511a;

    /* renamed from: b */
    public final /* synthetic */ C11265ph f27512b;

    public C8518nE(C11265ph phVar, C11264pg pgVar) {
        this.f27512b = phVar;
        this.f27511a = pgVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f27512b.m34078a(floatValue, this.f27511a);
        this.f27512b.m34077a(floatValue, this.f27511a, false);
        this.f27512b.invalidateSelf();
    }
}
