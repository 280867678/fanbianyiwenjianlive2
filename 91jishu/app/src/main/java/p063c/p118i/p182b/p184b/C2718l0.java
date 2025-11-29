package p063c.p118i.p182b.p184b;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.l0 */
/* loaded from: classes.dex */
public final class C2718l0<K, V> extends AbstractC2742s<K, V> {

    /* renamed from: e */
    static final AbstractC2742s<Object, Object> f12087e = new C2718l0(null, new Object[0], 0);

    /* renamed from: f */
    private final transient int[] f12088f;

    /* renamed from: g */
    final transient Object[] f12089g;

    /* renamed from: h */
    private final transient int f12090h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.l0$a */
    /* loaded from: classes.dex */
    public static class C2719a<K, V> extends AbstractC2750u<Map.Entry<K, V>> {

        /* renamed from: c */
        private final transient AbstractC2742s<K, V> f12091c;

        /* renamed from: d */
        private final transient Object[] f12092d;

        /* renamed from: e */
        private final transient int f12093e;

        /* renamed from: f */
        private final transient int f12094f;

        /* renamed from: c.i.b.b.l0$a$a */
        /* loaded from: classes.dex */
        class C2720a extends AbstractC2734q<Map.Entry<K, V>> {
            C2720a() {
            }

            @Override // p063c.p118i.p182b.p184b.AbstractC2727o
            /* renamed from: g */
            public boolean mo16187g() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C2719a.this.f12094f;
            }

            @Override // java.util.List
            /* renamed from: w */
            public Map.Entry<K, V> get(int i) {
                C2645g.m16388g(i, C2719a.this.f12094f);
                int i2 = i * 2;
                return new AbstractMap.SimpleImmutableEntry(C2719a.this.f12092d[C2719a.this.f12093e + i2], C2719a.this.f12092d[i2 + (C2719a.this.f12093e ^ 1)]);
            }
        }

        C2719a(AbstractC2742s<K, V> abstractC2742s, Object[] objArr, int i, int i2) {
            this.f12091c = abstractC2742s;
            this.f12092d = objArr;
            this.f12093e = i;
            this.f12094f = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: c */
        public int mo16147c(Object[] objArr, int i) {
            return mo16145b().mo16147c(objArr, i);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                return value != null && value.equals(this.f12091c.get(key));
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: g */
        public boolean mo16187g() {
            return true;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2750u, p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2744s0<Map.Entry<K, V>> iterator() {
            return mo16145b().iterator();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2750u
        /* renamed from: l */
        AbstractC2734q<Map.Entry<K, V>> mo16141l() {
            return new C2720a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12094f;
        }
    }

    /* renamed from: c.i.b.b.l0$b */
    /* loaded from: classes.dex */
    static final class C2721b<K> extends AbstractC2750u<K> {

        /* renamed from: c */
        private final transient AbstractC2742s<K, ?> f12096c;

        /* renamed from: d */
        private final transient AbstractC2734q<K> f12097d;

        C2721b(AbstractC2742s<K, ?> abstractC2742s, AbstractC2734q<K> abstractC2734q) {
            this.f12096c = abstractC2742s;
            this.f12097d = abstractC2734q;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2750u, p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: b */
        public AbstractC2734q<K> mo16145b() {
            return this.f12097d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: c */
        public int mo16147c(Object[] objArr, int i) {
            return mo16145b().mo16147c(objArr, i);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f12096c.get(obj) != null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: g */
        public boolean mo16187g() {
            return true;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2750u, p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: h */
        public AbstractC2744s0<K> iterator() {
            return mo16145b().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12096c.size();
        }
    }

    /* renamed from: c.i.b.b.l0$c */
    /* loaded from: classes.dex */
    static final class C2722c extends AbstractC2734q<Object> {

        /* renamed from: c */
        private final transient Object[] f12098c;

        /* renamed from: d */
        private final transient int f12099d;

        /* renamed from: e */
        private final transient int f12100e;

        C2722c(Object[] objArr, int i, int i2) {
            this.f12098c = objArr;
            this.f12099d = i;
            this.f12100e = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p063c.p118i.p182b.p184b.AbstractC2727o
        /* renamed from: g */
        public boolean mo16187g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i) {
            C2645g.m16388g(i, this.f12100e);
            return this.f12098c[(i * 2) + this.f12099d];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12100e;
        }
    }

    private C2718l0(int[] iArr, Object[] objArr, int i) {
        this.f12088f = iArr;
        this.f12089g = objArr;
        this.f12090h = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static <K, V> C2718l0<K, V> m16228l(int i, Object[] objArr) {
        if (i == 0) {
            return (C2718l0) f12087e;
        }
        if (i == 1) {
            C2699h.m16289a(objArr[0], objArr[1]);
            return new C2718l0<>(null, objArr, 1);
        }
        C2645g.m16385j(i, objArr.length >> 1);
        return new C2718l0<>(m16227m(objArr, i, AbstractC2750u.m16144i(i), 0), objArr, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        r12[r7] = r5;
        r3 = r3 + 1;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int[] m16227m(Object[] objArr, int i, int i2, int i3) {
        if (i == 1) {
            C2699h.m16289a(objArr[i3], objArr[i3 ^ 1]);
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
            C2699h.m16289a(obj, obj2);
            int m16220b = C2725n.m16220b(obj.hashCode());
            while (true) {
                int i8 = m16220b & i4;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else if (objArr[i9].equals(obj)) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + obj + "=" + obj2 + " and " + objArr[i9] + "=" + objArr[i9 ^ 1]);
                } else {
                    m16220b = i8 + 1;
                }
            }
        }
        return iArr;
    }

    /* renamed from: n */
    static Object m16226n(@NullableDecl int[] iArr, @NullableDecl Object[] objArr, int i, int i2, @NullableDecl Object obj) {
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
            int m16220b = C2725n.m16220b(obj.hashCode());
            while (true) {
                int i3 = m16220b & length;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    return null;
                }
                if (objArr[i4].equals(obj)) {
                    return objArr[i4 ^ 1];
                }
                m16220b = i3 + 1;
            }
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2742s
    /* renamed from: d */
    AbstractC2750u<Map.Entry<K, V>> mo16175d() {
        return new C2719a(this, this.f12089g, 0, this.f12090h);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2742s
    /* renamed from: e */
    AbstractC2750u<K> mo16174e() {
        return new C2721b(this, new C2722c(this.f12089g, 0, this.f12090h));
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2742s
    /* renamed from: f */
    AbstractC2727o<V> mo16173f() {
        return new C2722c(this.f12089g, 1, this.f12090h);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2742s, java.util.Map
    @NullableDecl
    public V get(@NullableDecl Object obj) {
        return (V) m16226n(this.f12088f, this.f12089g, this.f12090h, 0, obj);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2742s
    /* renamed from: h */
    boolean mo16171h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f12090h;
    }
}
