package com.alibaba.fastjson.p082a;

import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.a.b */
/* loaded from: classes.dex */
public class IdentityHashMap<V> {

    /* renamed from: a */
    private final C1309a<V>[] f9118a;

    /* renamed from: b */
    private final int f9119b;

    public IdentityHashMap(int i) {
        this.f9119b = i - 1;
        this.f9118a = new C1309a[i];
    }

    /* renamed from: a */
    public final V m29616a(Type type) {
        for (C1309a<V> aVar = this.f9118a[System.identityHashCode(type) & this.f9119b]; aVar != null; aVar = aVar.f9123d) {
            if (type == aVar.f9121b) {
                return aVar.f9122c;
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m29615a(Type type, V v) {
        int identityHashCode = System.identityHashCode(type);
        int i = this.f9119b & identityHashCode;
        for (C1309a<V> aVar = this.f9118a[i]; aVar != null; aVar = aVar.f9123d) {
            if (type == aVar.f9121b) {
                aVar.f9122c = v;
                return true;
            }
        }
        this.f9118a[i] = new C1309a<>(type, v, identityHashCode, this.f9118a[i]);
        return false;
    }

    /* renamed from: a */
    public Class m29617a(String str) {
        int i = 0;
        while (true) {
            C1309a<V>[] aVarArr = this.f9118a;
            if (i >= aVarArr.length) {
                return null;
            }
            C1309a<V> aVar = aVarArr[i];
            if (aVar != null) {
                for (C1309a<V> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f9123d) {
                    Type type = aVar.f9121b;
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

    /* compiled from: IdentityHashMap.java */
    /* renamed from: com.alibaba.fastjson.a.b$a */
    /* loaded from: classes.dex */
    protected static final class C1309a<V> {

        /* renamed from: a */
        public final int f9120a;

        /* renamed from: b */
        public final Type f9121b;

        /* renamed from: c */
        public V f9122c;

        /* renamed from: d */
        public final C1309a<V> f9123d;

        public C1309a(Type type, V v, int i, C1309a<V> aVar) {
            this.f9121b = type;
            this.f9122c = v;
            this.f9123d = aVar;
            this.f9120a = i;
        }
    }
}
