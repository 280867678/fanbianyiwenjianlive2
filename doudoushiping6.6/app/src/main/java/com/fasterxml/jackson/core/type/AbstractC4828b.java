package com.fasterxml.jackson.core.type;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: com.fasterxml.jackson.core.type.b */
/* loaded from: classes3.dex */
public abstract class AbstractC4828b<T> implements Comparable<AbstractC4828b<T>> {

    /* renamed from: a */
    protected final Type f14441a;

    /* renamed from: a */
    public int compareTo(AbstractC4828b<T> bVar) {
        return 0;
    }

    protected AbstractC4828b() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            this.f14441a = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
            return;
        }
        throw new IllegalArgumentException("Internal error: TypeReference constructed without actual type information");
    }

    /* renamed from: a */
    public Type m54036a() {
        return this.f14441a;
    }
}
