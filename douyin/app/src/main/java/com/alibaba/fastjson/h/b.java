package com.alibaba.fastjson.h;

import java.lang.reflect.Type;

/* compiled from: IdentityHashMap.java */
/* loaded from: classes.dex */
public class b<V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<V>[] f2930a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2931b;

    /* compiled from: IdentityHashMap.java */
    /* loaded from: classes.dex */
    protected static final class a<V> {

        /* renamed from: a  reason: collision with root package name */
        public final int f2932a;

        /* renamed from: b  reason: collision with root package name */
        public final Type f2933b;

        /* renamed from: c  reason: collision with root package name */
        public V f2934c;

        /* renamed from: d  reason: collision with root package name */
        public final a<V> f2935d;

        public a(Type type, V v, int i, a<V> aVar) {
            this.f2933b = type;
            this.f2934c = v;
            this.f2935d = aVar;
            this.f2932a = i;
        }
    }

    public b(int i) {
        this.f2931b = i - 1;
        this.f2930a = new a[i];
    }

    public final V a(Type type) {
        for (a<V> aVar = this.f2930a[System.identityHashCode(type) & this.f2931b]; aVar != null; aVar = aVar.f2935d) {
            if (type == aVar.f2933b) {
                return aVar.f2934c;
            }
        }
        return null;
    }

    public boolean a(Type type, V v) {
        int identityHashCode = System.identityHashCode(type);
        int i = this.f2931b & identityHashCode;
        for (a<V> aVar = this.f2930a[i]; aVar != null; aVar = aVar.f2935d) {
            if (type == aVar.f2933b) {
                aVar.f2934c = v;
                return true;
            }
        }
        this.f2930a[i] = new a<>(type, v, identityHashCode, this.f2930a[i]);
        return false;
    }

    public Class a(String str) {
        int i = 0;
        while (true) {
            a<V>[] aVarArr = this.f2930a;
            if (i >= aVarArr.length) {
                return null;
            }
            a<V> aVar = aVarArr[i];
            if (aVar != null) {
                for (a<V> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f2935d) {
                    Type type = aVar.f2933b;
                    if (type instanceof Class) {
                        Class cls = (Class) type;
                        if (cls.getName().equals(str)) {
                            return cls;
                        }
                    }
                }
                continue;
            }
            i++;
        }
    }
}
