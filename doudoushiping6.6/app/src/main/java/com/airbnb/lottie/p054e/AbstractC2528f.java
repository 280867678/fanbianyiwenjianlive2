package com.airbnb.lottie.p054e;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: com.airbnb.lottie.e.f */
/* loaded from: classes2.dex */
abstract class AbstractC2528f<T> extends C2532j<T> {

    /* renamed from: a */
    private final T f4823a;

    /* renamed from: b */
    private final T f4824b;

    /* renamed from: e */
    private final Interpolator f4825e;

    /* renamed from: a */
    abstract T mo67506a(T t, T t2, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2528f(T t, T t2) {
        this(t, t2, new LinearInterpolator());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2528f(T t, T t2, Interpolator interpolator) {
        this.f4823a = t;
        this.f4824b = t2;
        this.f4825e = interpolator;
    }

    @Override // com.airbnb.lottie.p054e.C2532j
    /* renamed from: a */
    public T mo67397a(C2524b<T> bVar) {
        return mo67506a(this.f4823a, this.f4824b, this.f4825e.getInterpolation(bVar.m67510g()));
    }
}
