package com;

import arm.qd;

/* compiled from: ۖۖۢۖۖۖۖۢۖۢۢۖۖۖۖۢۢۖۢۖۖۖۢۖۖۢۖۢۖۖ */
/* renamed from: com.no */
/* loaded from: classes6.dex */
public final class C8554no<Z, R> {

    /* renamed from: a */
    public final Class<Z> f27598a;

    /* renamed from: b */
    public final Class<R> f27599b;

    /* renamed from: c */
    public final qd<Z, R> f27600c;

    public C8554no(Class<Z> cls, Class<R> cls2, qd<Z, R> qdVar) {
        this.f27598a = cls;
        this.f27599b = cls2;
        this.f27600c = qdVar;
    }

    /* renamed from: a */
    public boolean m42150a(Class<?> cls, Class<?> cls2) {
        return this.f27598a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f27599b);
    }
}
