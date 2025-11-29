package tencent.p336k2;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p583s1.outline;

/* renamed from: tencent.k2.i */
/* loaded from: classes.dex */
public final class LruArrayPool implements ArrayPool {

    /* renamed from: a */
    public final GroupedLinkedMap<C2816a, Object> f12345a = new GroupedLinkedMap<>();

    /* renamed from: b */
    public final C2817b f12346b = new C2817b();

    /* renamed from: c */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f12347c = new HashMap();

    /* renamed from: d */
    public final Map<Class<?>, ArrayAdapterInterface<?>> f12348d = new HashMap();

    /* renamed from: e */
    public final int f12349e;

    /* renamed from: f */
    public int f12350f;

    /* compiled from: LruArrayPool.java */
    /* renamed from: tencent.k2.i$a */
    /* loaded from: classes.dex */
    public static final class C2816a implements Poolable {

        /* renamed from: a */
        public final C2817b f12351a;

        /* renamed from: b */
        public int f12352b;

        /* renamed from: c */
        public Class<?> f12353c;

        public C2816a(C2817b bVar) {
            this.f12351a = bVar;
        }

        @Override // tencent.p336k2.Poolable
        /* renamed from: a */
        public void mo7516a() {
            this.f12351a.m7549c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2816a)) {
                return false;
            }
            C2816a aVar = (C2816a) obj;
            return this.f12352b == aVar.f12352b && this.f12353c == aVar.f12353c;
        }

        public int hashCode() {
            int i = this.f12352b * 31;
            Class<?> cls = this.f12353c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("Key{size=");
            T.append(this.f12352b);
            T.append("array=");
            T.append(this.f12353c);
            T.append('}');
            return T.toString();
        }
    }

    /* compiled from: LruArrayPool.java */
    /* renamed from: tencent.k2.i$b */
    /* loaded from: classes.dex */
    public static final class C2817b extends BaseKeyPool<C2816a> {
        @Override // tencent.p336k2.BaseKeyPool
        /* renamed from: a */
        public C2816a mo7515a() {
            return new C2816a(this);
        }

        /* renamed from: d */
        public C2816a m7531d(int i, Class<?> cls) {
            C2816a b = m7550b();
            b.f12352b = i;
            b.f12353c = cls;
            return b;
        }
    }

    public LruArrayPool(int i) {
        this.f12349e = i;
    }

    @Override // tencent.p336k2.ArrayPool
    /* renamed from: a */
    public synchronized void mo7541a(int i) {
        if (i >= 40) {
            synchronized (this) {
                m7535g(0);
            }
        } else if (i >= 20 || i == 15) {
            m7535g(this.f12349e / 2);
        }
    }

    @Override // tencent.p336k2.ArrayPool
    /* renamed from: b */
    public synchronized void mo7540b() {
        m7535g(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p336k2.ArrayPool
    /* renamed from: c */
    public synchronized <T> T mo7539c(int i, Class<T> cls) {
        C2816a b;
        b = this.f12346b.m7550b();
        b.f12352b = i;
        b.f12353c = cls;
        return (T) m7533i(b, cls);
    }

    @Override // tencent.p336k2.ArrayPool
    /* renamed from: d */
    public synchronized <T> void mo7538d(T t) {
        Class<?> cls = t.getClass();
        ArrayAdapterInterface<T> h = m7534h(cls);
        int b = h.mo7543b(t);
        int c = h.mo7542c() * b;
        int i = 1;
        if (c <= this.f12349e / 2) {
            C2816a d = this.f12346b.m7531d(b, cls);
            this.f12345a.m7547b(d, t);
            NavigableMap<Integer, Integer> j = m7532j(cls);
            Integer num = (Integer) j.get(Integer.valueOf(d.f12352b));
            Integer valueOf = Integer.valueOf(d.f12352b);
            if (num != null) {
                i = 1 + num.intValue();
            }
            j.put(valueOf, Integer.valueOf(i));
            this.f12350f += c;
            m7535g(this.f12349e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:13:0x0023, B:18:0x002f, B:19:0x003a, B:20:0x0047), top: B:25:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:13:0x0023, B:18:0x002f, B:19:0x003a, B:20:0x0047), top: B:25:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:13:0x0023, B:18:0x002f, B:19:0x003a, B:20:0x0047), top: B:25:0x0001 }] */
    @Override // tencent.p336k2.ArrayPool
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized <T> T mo7537e(int r6, java.lang.Class<T> r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.NavigableMap r0 = r5.m7532j(r7)     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch: java.lang.Throwable -> L4d
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L4d
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2c
            int r3 = r5.f12350f     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L20
            int r4 = r5.f12349e     // Catch: java.lang.Throwable -> L4d
            int r4 = r4 / r3
            r3 = 2
            if (r4 < r3) goto L1e
            goto L20
        L1e:
            r3 = r2
            goto L21
        L20:
            r3 = r1
        L21:
            if (r3 != 0) goto L2d
            int r3 = r0.intValue()     // Catch: java.lang.Throwable -> L4d
            int r4 = r6 * 8
            if (r3 > r4) goto L2c
            goto L2d
        L2c:
            r1 = r2
        L2d:
            if (r1 == 0) goto L3a
            tencent.k2.i$b r6 = r5.f12346b     // Catch: java.lang.Throwable -> L4d
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L4d
            tencent.k2.i$a r6 = r6.m7531d(r0, r7)     // Catch: java.lang.Throwable -> L4d
            goto L47
        L3a:
            tencent.k2.i$b r0 = r5.f12346b     // Catch: java.lang.Throwable -> L4d
            tencent.k2.l r0 = r0.m7550b()     // Catch: java.lang.Throwable -> L4d
            tencent.k2.i$a r0 = (tencent.p336k2.LruArrayPool.C2816a) r0     // Catch: java.lang.Throwable -> L4d
            r0.f12352b = r6     // Catch: java.lang.Throwable -> L4d
            r0.f12353c = r7     // Catch: java.lang.Throwable -> L4d
            r6 = r0
        L47:
            java.lang.Object r6 = r5.m7533i(r6, r7)     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r5)
            return r6
        L4d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p336k2.LruArrayPool.mo7537e(int, java.lang.Class):java.lang.Object");
    }

    /* renamed from: f */
    public final void m7536f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> j = m7532j(cls);
        Integer num = (Integer) j.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        } else if (num.intValue() == 1) {
            j.remove(Integer.valueOf(i));
        } else {
            j.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
        }
    }

    /* renamed from: g */
    public final void m7535g(int i) {
        while (this.f12350f > i) {
            Object c = this.f12345a.m7546c();
            Objects.requireNonNull(c, "Argument must not be null");
            ArrayAdapterInterface h = m7534h(c.getClass());
            this.f12350f -= h.mo7542c() * h.mo7543b(c);
            m7536f(h.mo7543b(c), c.getClass());
            if (Log.isLoggable(h.mo7544a(), 2)) {
                String a = h.mo7544a();
                StringBuilder T = outline.m3646T("evicted: ");
                T.append(h.mo7543b(c));
                Log.v(a, T.toString());
            }
        }
    }

    /* renamed from: h */
    public final <T> ArrayAdapterInterface<T> m7534h(Class<T> cls) {
        ByteArrayAdapter fVar = (ArrayAdapterInterface<T>) this.f12348d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new IntegerArrayAdapter();
            } else if (cls.equals(byte[].class)) {
                fVar = new ByteArrayAdapter();
            } else {
                StringBuilder T = outline.m3646T("No array pool found for: ");
                T.append(cls.getSimpleName());
                throw new IllegalArgumentException(T.toString());
            }
            this.f12348d.put(cls, fVar);
        }
        return fVar;
    }

    /* renamed from: i */
    public final <T> T m7533i(C2816a aVar, Class<T> cls) {
        ArrayAdapterInterface<T> h = m7534h(cls);
        T t = (T) this.f12345a.m7548a(aVar);
        if (t != null) {
            this.f12350f -= h.mo7542c() * h.mo7543b(t);
            m7536f(h.mo7543b(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(h.mo7544a(), 2)) {
            String a = h.mo7544a();
            StringBuilder T = outline.m3646T("Allocated ");
            T.append(aVar.f12352b);
            T.append(" bytes");
            Log.v(a, T.toString());
        }
        return h.newArray(aVar.f12352b);
    }

    /* renamed from: j */
    public final NavigableMap<Integer, Integer> m7532j(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f12347c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f12347c.put(cls, treeMap);
        return treeMap;
    }
}
