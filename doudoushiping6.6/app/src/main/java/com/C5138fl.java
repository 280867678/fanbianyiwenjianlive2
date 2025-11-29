package com;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* compiled from: ۢۢۖۖۖۢۢۖۢۖۖۢۖۢۖۢۢۖۖۢۖۢۖۖۖۢۖۢۖۖ */
/* renamed from: com.fl */
/* loaded from: classes6.dex */
public class C5138fl<T> {

    /* renamed from: a */
    public final Class<? super T> f15153a;

    /* renamed from: b */
    public final Type f15154b;

    /* renamed from: c */
    public final int f15155c;

    public C5138fl() {
        Type genericSuperclass = C5138fl.class.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            Type a = C7692il.m44077a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
            this.f15154b = a;
            this.f15153a = (Class<? super T>) C7692il.m44070c(a);
            this.f15155c = this.f15154b.hashCode();
            return;
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5138fl) && C7692il.m44073a(this.f15154b, ((C5138fl) obj).f15154b);
    }

    public final int hashCode() {
        return this.f15155c;
    }

    public final String toString() {
        return C7692il.m44069d(this.f15154b);
    }

    public C5138fl(Type type) {
        if (type != null) {
            Type a = C7692il.m44077a(type);
            this.f15154b = a;
            this.f15153a = (Class<? super T>) C7692il.m44070c(a);
            this.f15155c = this.f15154b.hashCode();
            return;
        }
        throw null;
    }
}
