package p063c.p120j.p184b.p186b;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.l0 */
/* loaded from: classes.dex */
public final class C2742l0<K, V> extends AbstractC2766s<K, V> {

    /* renamed from: e */
    static final AbstractC2766s<Object, Object> f12115e = new C2742l0(null, new Object[0], 0);

    /* renamed from: f */
    private final transient int[] f12116f;

    /* renamed from: g */
    final transient Object[] f12117g;

    /* renamed from: h */
    private final transient int f12118h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.b.b.l0$a */
    /* loaded from: classes.dex */
    public static class C2743a<K, V> extends AbstractC2774u<Map.Entry<K, V>> {

        /* renamed from: c */
        private final transient AbstractC2766s<K, V> f12119c;

        /* renamed from: d */
        private final transient Object[] f12120d;

        /* renamed from: e */
        private final transient int f12121e;

        /* renamed from: f */
        private final transient int f12122f;

        /* renamed from: c.j.b.b.l0$a$a */
        /* loaded from: classes.dex */
        class C2744a extends AbstractC2758q<Map.Entry<K, V>> {
            C2744a() {
            }

            @Override // p063c.p120j.p184b.p186b.AbstractC2751o
            /* renamed from: g */
            public boolean mo17194g() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C2743a.this.f12122f;
            }

            @Override // java.util.List
            /* renamed from: w */
            public Map.Entry<K, V> get(int i) {
                C2669g.m17395g(i, C2743a.this.f12122f);
                int i2 = i * 2;
                return new AbstractMap.SimpleImmutableEntry(C2743a.this.f12120d[C2743a.this.f12121e + i2], C2743a.this.f12120d[i2 + (C2743a.this.f12121e ^ 1)]);
            }
        }

        C2743a(AbstractC2766s<K, V> abstractC2766s, Object[] objArr, int i, int i2) {
            this.f12119c = abstractC2766s;
            this.f12120d = objArr;
            this.f12121e = i;
            this.f12122f = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: c */
        public int mo17154c(Object[] objArr, int i) {
            return mo17152b().mo17154c(objArr, i);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                return value != null && value.equals(this.f12119c.get(key));
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: g */
        public boolean mo17194g() {
            return true;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2774u, p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2768s0<Map.Entry<K, V>> iterator() {
            return mo17152b().iterator();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2774u
        /* renamed from: l */
        AbstractC2758q<Map.Entry<K, V>> mo17148l() {
            return new C2744a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12122f;
        }
    }

    /* renamed from: c.j.b.b.l0$b */
    /* loaded from: classes.dex */
    static final class C2745b<K> extends AbstractC2774u<K> {

        /* renamed from: c */
        private final transient AbstractC2766s<K, ?> f12124c;

        /* renamed from: d */
        private final transient AbstractC2758q<K> f12125d;

        C2745b(AbstractC2766s<K, ?> abstractC2766s, AbstractC2758q<K> abstractC2758q) {
            this.f12124c = abstractC2766s;
            this.f12125d = abstractC2758q;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2774u, p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: b */
        public AbstractC2758q<K> mo17152b() {
            return this.f12125d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: c */
        public int mo17154c(Object[] objArr, int i) {
            return mo17152b().mo17154c(objArr, i);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f12124c.get(obj) != null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: g */
        public boolean mo17194g() {
            return true;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2774u, p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2768s0<K> iterator() {
            return mo17152b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12124c.size();
        }
    }

    /* renamed from: c.j.b.b.l0$c */
    /* loaded from: classes.dex */
    static final class C2746c extends AbstractC2758q<Object> {

        /* renamed from: c */
        private final transient Object[] f12126c;

        /* renamed from: d */
        private final transient int f12127d;

        /* renamed from: e */
        private final transient int f12128e;

        C2746c(Object[] objArr, int i, int i2) {
            this.f12126c = objArr;
            this.f12127d = i;
            this.f12128e = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p120j.p184b.p186b.AbstractC2751o
        /* renamed from: g */
        public boolean mo17194g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i) {
            C2669g.m17395g(i, this.f12128e);
            return this.f12126c[(i * 2) + this.f12127d];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12128e;
        }
    }

    private C2742l0(int[] iArr, Object[] objArr, int i) {
        this.f12116f = iArr;
        this.f12117g = objArr;
        this.f12118h = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static <K, V> C2742l0<K, V> m17235l(int i, Object[] objArr) {
        if (i == 0) {
            return (C2742l0) f12115e;
        }
        if (i == 1) {
            C2723h.m17296a(objArr[0], objArr[1]);
            return new C2742l0<>(null, objArr, 1);
        }
        C2669g.m17392j(i, objArr.length >> 1);
        return new C2742l0<>(m17234m(objArr, i, AbstractC2774u.m17151i(i), 0), objArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        r12[r7] = r5;
        r3 = r3 + 1;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int[] m17234m(Object[] objArr, int i, int i2, int i3) {
        if (i == 1) {
            C2723h.m17296a(objArr[i3], objArr[i3 ^ 1]);
            return null;
        }
        int i4 = i2 - 1;
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i5 = 0;
        while (i5 < i) {
            int i6 = i5 * 2;
            int i7 = i6 + i3;
            Object obj = objArr[i7];
            Object obj2 = objArr[i6 + (i3 ^ 1)];
            C2723h.m17296a(obj, obj2);
            int m17227b = C2749n.m17227b(obj.hashCode());
            while (true) {
                int i8 = m17227b & i4;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else if (objArr[i9].equals(obj)) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + obj + "=" + obj2 + " and " + objArr[i9] + "=" + objArr[i9 ^ 1]);
                } else {
                    m17227b = i8 + 1;
                }
            }
        }
        return iArr;
    }

    /* renamed from: n */
    static Object m17233n(@NullableDecl int[] iArr, @NullableDecl Object[] objArr, int i, int i2, @NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (!objArr[i2].equals(obj)) {
                return null;
            }
            return objArr[i2 ^ 1];
        } else if (iArr == null) {
            return null;
        } else {
            int length = iArr.length - 1;
            int m17227b = C2749n.m17227b(obj.hashCode());
            while (true) {
                int i3 = m17227b & length;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    return null;
                }
                if (objArr[i4].equals(obj)) {
                    return objArr[i4 ^ 1];
                }
                m17227b = i3 + 1;
            }
        }
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2766s
    /* renamed from: d */
    AbstractC2774u<Map.Entry<K, V>> mo17182d() {
        return new C2743a(this, this.f12117g, 0, this.f12118h);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2766s
    /* renamed from: e */
    AbstractC2774u<K> mo17181e() {
        return new C2745b(this, new C2746c(this.f12117g, 0, this.f12118h));
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2766s
    /* renamed from: f */
    AbstractC2751o<V> mo17180f() {
        return new C2746c(this.f12117g, 1, this.f12118h);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2766s, java.util.Map
    @NullableDecl
    public V get(@NullableDecl Object obj) {
        return (V) m17233n(this.f12116f, this.f12117g, this.f12118h, 0, obj);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2766s
    /* renamed from: h */
    boolean mo17178h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f12118h;
    }
}
