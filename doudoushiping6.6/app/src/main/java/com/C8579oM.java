package com;

import arm.n7;

/* compiled from: ۢۢۢۢۢۢۖۢۢۖۖۢۖۖۖۖۖۖۢۖۢۢۢۖۢۖۢۖۢۢ */
/* renamed from: com.oM */
/* loaded from: classes6.dex */
public class C8579oM<T, R> {

    /* renamed from: a */
    public final Class<T> f27662a;

    /* renamed from: b */
    public final Class<R> f27663b;

    /* renamed from: c */
    public final n7<T, R> f27664c;

    public C8579oM(Class<T> cls, Class<R> cls2, n7<T, R> n7Var) {
        this.f27662a = cls;
        this.f27663b = cls2;
        this.f27664c = n7Var;
    }

    /* renamed from: a */
    public boolean m42107a(Class<?> cls, Class<?> cls2) {
        return this.f27662a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f27663b);
    }
}
