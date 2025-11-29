package p063c.p118i.p182b.p184b;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.l0 */
/* loaded from: classes.dex */
public final class C2700l0<K, V> extends AbstractC2724s<K, V> {

    /* renamed from: e */
    static final AbstractC2724s<Object, Object> f12081e = new C2700l0(null, new Object[0], 0);

    /* renamed from: f */
    private final transient int[] f12082f;

    /* renamed from: g */
    final transient Object[] f12083g;

    /* renamed from: h */
    private final transient int f12084h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.l0$a */
    /* loaded from: classes.dex */
    public static class C2701a<K, V> extends AbstractC2732u<Map.Entry<K, V>> {

        /* renamed from: c */
        private final transient AbstractC2724s<K, V> f12085c;

        /* renamed from: d */
        private final transient Object[] f12086d;

        /* renamed from: e */
        private final transient int f12087e;

        /* renamed from: f */
        private final transient int f12088f;

        /* renamed from: c.i.b.b.l0$a$a */
        /* loaded from: classes.dex */
        class C2702a extends AbstractC2716q<Map.Entry<K, V>> {
            C2702a() {
            }

            @Override // p063c.p118i.p182b.p184b.AbstractC2709o
            /* renamed from: g */
            public boolean mo9686g() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C2701a.this.f12088f;
            }

            @Override // java.util.List
            /* renamed from: w */
            public Map.Entry<K, V> get(int i) {
                C2627g.m13060g(i, C2701a.this.f12088f);
                int i2 = i * 2;
                return new AbstractMap.SimpleImmutableEntry(C2701a.this.f12086d[C2701a.this.f12087e + i2], C2701a.this.f12086d[i2 + (C2701a.this.f12087e ^ 1)]);
            }
        }

        C2701a(AbstractC2724s<K, V> abstractC2724s, Object[] objArr, int i, int i2) {
            this.f12085c = abstractC2724s;
            this.f12086d = objArr;
            this.f12087e = i;
            this.f12088f = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: c */
        public int mo9682c(Object[] objArr, int i) {
            return mo9710b().mo9682c(objArr, i);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                return value != null && value.equals(this.f12085c.get(key));
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: g */
        public boolean mo9686g() {
            return true;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2732u, p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2726s0<Map.Entry<K, V>> iterator() {
            return mo9710b().iterator();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2732u
        /* renamed from: l */
        AbstractC2716q<Map.Entry<K, V>> mo9705l() {
            return new C2702a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12088f;
        }
    }

    /* renamed from: c.i.b.b.l0$b */
    /* loaded from: classes.dex */
    static final class C2703b<K> extends AbstractC2732u<K> {

        /* renamed from: c */
        private final transient AbstractC2724s<K, ?> f12090c;

        /* renamed from: d */
        private final transient AbstractC2716q<K> f12091d;

        C2703b(AbstractC2724s<K, ?> abstractC2724s, AbstractC2716q<K> abstractC2716q) {
            this.f12090c = abstractC2724s;
            this.f12091d = abstractC2716q;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2732u, p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: b */
        public AbstractC2716q<K> mo9710b() {
            return this.f12091d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: c */
        public int mo9682c(Object[] objArr, int i) {
            return mo9710b().mo9682c(objArr, i);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f12090c.get(obj) != null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: g */
        public boolean mo9686g() {
            return true;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2732u, p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2726s0<K> iterator() {
            return mo9710b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12090c.size();
        }
    }

    /* renamed from: c.i.b.b.l0$c */
    /* loaded from: classes.dex */
    static final class C2704c extends AbstractC2716q<Object> {

        /* renamed from: c */
        private final transient Object[] f12092c;

        /* renamed from: d */
        private final transient int f12093d;

        /* renamed from: e */
        private final transient int f12094e;

        C2704c(Object[] objArr, int i, int i2) {
            this.f12092c = objArr;
            this.f12093d = i;
            this.f12094e = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2709o
        /* renamed from: g */
        public boolean mo9686g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i) {
            C2627g.m13060g(i, this.f12094e);
            return this.f12092c[(i * 2) + this.f12093d];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12094e;
        }
    }

    private C2700l0(int[] iArr, Object[] objArr, int i) {
        this.f12082f = iArr;
        this.f12083g = objArr;
        this.f12084h = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static <K, V> C2700l0<K, V> m13271l(int i, Object[] objArr) {
        if (i == 0) {
            return (C2700l0) f12081e;
        }
        if (i == 1) {
            C2681h.m13189a(objArr[0], objArr[1]);
            return new C2700l0<>(null, objArr, 1);
        }
        C2627g.m13063j(i, objArr.length >> 1);
        return new C2700l0<>(m13272m(objArr, i, AbstractC2732u.m13395i(i), 0), objArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        r12[r7] = r5;
        r3 = r3 + 1;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int[] m13272m(Object[] objArr, int i, int i2, int i3) {
        if (i == 1) {
            C2681h.m13189a(objArr[i3], objArr[i3 ^ 1]);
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
            C2681h.m13189a(obj, obj2);
            int m13301b = C2707n.m13301b(obj.hashCode());
            while (true) {
                int i8 = m13301b & i4;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else if (objArr[i9].equals(obj)) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + obj + "=" + obj2 + " and " + objArr[i9] + "=" + objArr[i9 ^ 1]);
                } else {
                    m13301b = i8 + 1;
                }
            }
        }
        return iArr;
    }

    /* renamed from: n */
    static Object m13273n(@NullableDecl int[] iArr, @NullableDecl Object[] objArr, int i, int i2, @NullableDecl Object obj) {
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
            int m13301b = C2707n.m13301b(obj.hashCode());
            while (true) {
                int i3 = m13301b & length;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    return null;
                }
                if (objArr[i4].equals(obj)) {
                    return objArr[i4 ^ 1];
                }
                m13301b = i3 + 1;
            }
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2724s
    /* renamed from: d */
    AbstractC2732u<Map.Entry<K, V>> mo9696d() {
        return new C2701a(this, this.f12083g, 0, this.f12084h);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2724s
    /* renamed from: e */
    AbstractC2732u<K> mo9697e() {
        return new C2703b(this, new C2704c(this.f12083g, 0, this.f12084h));
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2724s
    /* renamed from: f */
    AbstractC2709o<V> mo9698f() {
        return new C2704c(this.f12083g, 1, this.f12084h);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2724s, java.util.Map
    @NullableDecl
    public V get(@NullableDecl Object obj) {
        return (V) m13273n(this.f12082f, this.f12083g, this.f12084h, 0, obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2724s
    /* renamed from: h */
    boolean mo9700h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f12084h;
    }
}
