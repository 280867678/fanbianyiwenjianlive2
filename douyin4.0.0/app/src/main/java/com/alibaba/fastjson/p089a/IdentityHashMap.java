package com.alibaba.fastjson.p089a;

import java.lang.reflect.Type;

/* renamed from: com.alibaba.fastjson.a.b */
/* loaded from: classes.dex */
public class IdentityHashMap<V> {

    /* renamed from: a */
    private final C1521a<V>[] f10648a;

    /* renamed from: b */
    private final int f10649b;

    public IdentityHashMap(int i) {
        this.f10649b = i - 1;
        this.f10648a = new C1521a[i];
    }

    /* renamed from: a */
    public final V m33460a(Type type) {
        for (C1521a<V> aVar = this.f10648a[System.identityHashCode(type) & this.f10649b]; aVar != null; aVar = aVar.f10653d) {
            if (type == aVar.f10651b) {
                return aVar.f10652c;
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m33459a(Type type, V v) {
        int identityHashCode = System.identityHashCode(type);
        int i = this.f10649b & identityHashCode;
        for (C1521a<V> aVar = this.f10648a[i]; aVar != null; aVar = aVar.f10653d) {
            if (type == aVar.f10651b) {
                aVar.f10652c = v;
                return true;
            }
        }
        this.f10648a[i] = new C1521a<>(type, v, identityHashCode, this.f10648a[i]);
        return false;
    }

    /* renamed from: a */
    public Class m33461a(String str) {
        int i = 0;
        while (true) {
            C1521a<V>[] aVarArr = this.f10648a;
            if (i >= aVarArr.length) {
                return null;
            }
            C1521a<V> aVar = aVarArr[i];
            if (aVar != null) {
                for (C1521a<V> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f10653d) {
                    Type type = aVar.f10651b;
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
    protected static final class C1521a<V> {

        /* renamed from: a */
        public final int f10650a;

        /* renamed from: b */
        public final Type f10651b;

        /* renamed from: c */
        public V f10652c;

        /* renamed from: d */
        public final C1521a<V> f10653d;

        public C1521a(Type type, V v, int i, C1521a<V> aVar) {
            this.f10651b = type;
            this.f10652c = v;
            this.f10653d = aVar;
            this.f10650a = i;
        }
    }
}
