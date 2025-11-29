package com.airbnb.lottie.p054e;

import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;

/* renamed from: com.airbnb.lottie.e.j */
/* loaded from: classes2.dex */
public class C2532j<T> {

    /* renamed from: a */
    private final C2524b<T> f4827a;
    @AbstractC0209ag

    /* renamed from: c */
    AbstractC2452a<?, ?> f4828c;
    @AbstractC0209ag

    /* renamed from: d */
    protected T f4829d;

    public C2532j() {
        this.f4827a = new C2524b<>();
        this.f4829d = null;
    }

    public C2532j(@AbstractC0209ag T t) {
        this.f4827a = new C2524b<>();
        this.f4829d = null;
        this.f4829d = t;
    }

    /* renamed from: a */
    public T mo67397a(C2524b<T> bVar) {
        return this.f4829d;
    }

    /* renamed from: a */
    public final void m67497a(@AbstractC0209ag T t) {
        this.f4829d = t;
        AbstractC2452a<?, ?> aVar = this.f4828c;
        if (aVar != null) {
            aVar.mo67664b();
        }
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public final T m67499a(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        return mo67397a((C2524b) this.f4827a.m67516a(f, f2, t, t2, f3, f4, f5));
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public final void m67498a(@AbstractC0209ag AbstractC2452a<?, ?> aVar) {
        this.f4828c = aVar;
    }
}
