package com.p168a.p169a.p177f;

/* renamed from: com.a.a.f.e */
/* loaded from: classes.dex */
public class IdentityHashMap<K, V> {

    /* renamed from: a */
    private final C1726a<K, V>[] f7835a;

    /* renamed from: b */
    private final int f7836b;

    public IdentityHashMap() {
        this(1024);
    }

    public IdentityHashMap(int i) {
        this.f7836b = i - 1;
        this.f7835a = new C1726a[i];
    }

    /* renamed from: a */
    public final V m16921a(K k) {
        for (C1726a<K, V> aVar = this.f7835a[System.identityHashCode(k) & this.f7836b]; aVar != null; aVar = aVar.f7840d) {
            if (k == aVar.f7838b) {
                return aVar.f7839c;
            }
        }
        return null;
    }

    /* renamed from: a */
    public Class m16919a(String str) {
        C1726a<K, V>[] aVarArr;
        for (C1726a<K, V> aVar : this.f7835a) {
            if (aVar != null) {
                for (C1726a<K, V> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f7840d) {
                    K k = aVar.f7838b;
                    if (k instanceof Class) {
                        Class cls = (Class) k;
                        if (cls.getName().equals(str)) {
                            return cls;
                        }
                    }
                }
                continue;
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m16920a(K k, V v) {
        int identityHashCode = System.identityHashCode(k);
        int i = this.f7836b & identityHashCode;
        for (C1726a<K, V> aVar = this.f7835a[i]; aVar != null; aVar = aVar.f7840d) {
            if (k == aVar.f7838b) {
                aVar.f7839c = v;
                return true;
            }
        }
        this.f7835a[i] = new C1726a<>(k, v, identityHashCode, this.f7835a[i]);
        return false;
    }

    /* compiled from: IdentityHashMap.java */
    /* renamed from: com.a.a.f.e$a */
    /* loaded from: classes.dex */
    protected static final class C1726a<K, V> {

        /* renamed from: a */
        public final int f7837a;

        /* renamed from: b */
        public final K f7838b;

        /* renamed from: c */
        public V f7839c;

        /* renamed from: d */
        public final C1726a<K, V> f7840d;

        public C1726a(K k, V v, int i, C1726a<K, V> aVar) {
            this.f7838b = k;
            this.f7839c = v;
            this.f7840d = aVar;
            this.f7837a = i;
        }
    }
}
