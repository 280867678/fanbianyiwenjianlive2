package com;

import arm.eh;
import arm.hj;
import arm.jj;
import arm.og;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* compiled from: ۖۖۢۖۖۖۖۖۖۖۢۖۖۢۖۖۢۢۖۢۖۖۢۖۖۖۢۖۖۢ */
/* renamed from: com.rt */
/* loaded from: classes6.dex */
public final class C11466rt<T> extends eh<T> {

    /* renamed from: a */
    public final C8003kZ f39216a;

    /* renamed from: b */
    public final eh<T> f39217b;

    /* renamed from: c */
    public final Type f39218c;

    public C11466rt(og ogVar, eh<T> ehVar, Type type) {
        this.f39216a = ogVar;
        this.f39217b = ehVar;
        this.f39218c = type;
    }

    /* renamed from: a */
    public T m33477a(hj hjVar) {
        return (T) this.f39217b.m67779a(hjVar);
    }

    /* renamed from: a */
    public void m33476a(jj jjVar, T t) {
        AbstractC2405aY aYVar = this.f39217b;
        Type type = this.f39218c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.f39218c) {
            aYVar = this.f39216a.m43625a(new C5138fl(type));
            if (aYVar instanceof C8594ob) {
                AbstractC2405aY aYVar2 = this.f39217b;
                if (!(aYVar2 instanceof C8594ob)) {
                    aYVar = aYVar2;
                }
            }
        }
        aYVar.m67778a(jjVar, t);
    }
}
