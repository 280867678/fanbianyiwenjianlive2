package d.b.a.q.p.z;

import a.b.a.h0;
import a.b.a.w0;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: LruArrayPool.java */
/* loaded from: classes.dex */
public final class j implements d.b.a.q.p.z.b {

    /* renamed from: g  reason: collision with root package name */
    private static final int f6769g = 4194304;
    @w0

    /* renamed from: h  reason: collision with root package name */
    static final int f6770h = 8;

    /* renamed from: i  reason: collision with root package name */
    private static final int f6771i = 2;

    /* renamed from: a  reason: collision with root package name */
    private final h<a, Object> f6772a;

    /* renamed from: b  reason: collision with root package name */
    private final b f6773b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f6774c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<?>, d.b.a.q.p.z.a<?>> f6775d;

    /* renamed from: e  reason: collision with root package name */
    private final int f6776e;

    /* renamed from: f  reason: collision with root package name */
    private int f6777f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    public static final class b extends d<a> {
        b() {
        }

        a a(int i2, Class<?> cls) {
            a b2 = b();
            b2.a(i2, cls);
            return b2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.b.a.q.p.z.d
        public a a() {
            return new a(this);
        }
    }

    @w0
    public j() {
        this.f6772a = new h<>();
        this.f6773b = new b();
        this.f6774c = new HashMap();
        this.f6775d = new HashMap();
        this.f6776e = f6769g;
    }

    private boolean c(int i2) {
        return i2 <= this.f6776e / 2;
    }

    private boolean d() {
        int i2 = this.f6777f;
        return i2 == 0 || this.f6776e / i2 >= 2;
    }

    @Override // d.b.a.q.p.z.b
    @Deprecated
    public <T> void a(T t, Class<T> cls) {
        put(t);
    }

    @Override // d.b.a.q.p.z.b
    public synchronized <T> T b(int i2, Class<T> cls) {
        a aVar;
        Integer ceilingKey = b((Class<?>) cls).ceilingKey(Integer.valueOf(i2));
        if (a(i2, ceilingKey)) {
            aVar = this.f6773b.a(ceilingKey.intValue(), cls);
        } else {
            aVar = this.f6773b.a(i2, cls);
        }
        return (T) a(aVar, (Class<Object>) cls);
    }

    @Override // d.b.a.q.p.z.b
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        d.b.a.q.p.z.a<T> a2 = a((Class) cls);
        int a3 = a2.a(t);
        int a4 = a2.a() * a3;
        if (c(a4)) {
            a a5 = this.f6773b.a(a3, cls);
            this.f6772a.a(a5, t);
            NavigableMap<Integer, Integer> b2 = b(cls);
            Integer num = (Integer) b2.get(Integer.valueOf(a5.f6779b));
            Integer valueOf = Integer.valueOf(a5.f6779b);
            int i2 = 1;
            if (num != null) {
                i2 = 1 + num.intValue();
            }
            b2.put(valueOf, Integer.valueOf(i2));
            this.f6777f += a4;
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    public static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f6778a;

        /* renamed from: b  reason: collision with root package name */
        int f6779b;

        /* renamed from: c  reason: collision with root package name */
        private Class<?> f6780c;

        a(b bVar) {
            this.f6778a = bVar;
        }

        void a(int i2, Class<?> cls) {
            this.f6779b = i2;
            this.f6780c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6779b == aVar.f6779b && this.f6780c == aVar.f6780c;
        }

        public int hashCode() {
            int i2 = this.f6779b * 31;
            Class<?> cls = this.f6780c;
            return i2 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f6779b + "array=" + this.f6780c + '}';
        }

        @Override // d.b.a.q.p.z.m
        public void a() {
            this.f6778a.a(this);
        }
    }

    private void c() {
        b(this.f6776e);
    }

    @Override // d.b.a.q.p.z.b
    public synchronized <T> T a(int i2, Class<T> cls) {
        return (T) a(this.f6773b.a(i2, cls), (Class<Object>) cls);
    }

    private void c(int i2, Class<?> cls) {
        NavigableMap<Integer, Integer> b2 = b(cls);
        Integer num = (Integer) b2.get(Integer.valueOf(i2));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i2 + ", this: " + this);
        } else if (num.intValue() == 1) {
            b2.remove(Integer.valueOf(i2));
        } else {
            b2.put(Integer.valueOf(i2), Integer.valueOf(num.intValue() - 1));
        }
    }

    private <T> T a(a aVar, Class<T> cls) {
        d.b.a.q.p.z.a<T> a2 = a((Class) cls);
        T t = (T) a(aVar);
        if (t != null) {
            this.f6777f -= a2.a(t) * a2.a();
            c(a2.a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(a2.r(), 2)) {
            Log.v(a2.r(), "Allocated " + aVar.f6779b + " bytes");
        }
        return a2.newArray(aVar.f6779b);
    }

    private void b(int i2) {
        while (this.f6777f > i2) {
            Object a2 = this.f6772a.a();
            d.b.a.w.j.a(a2);
            d.b.a.q.p.z.a a3 = a((j) a2);
            this.f6777f -= a3.a(a2) * a3.a();
            c(a3.a(a2), a2.getClass());
            if (Log.isLoggable(a3.r(), 2)) {
                Log.v(a3.r(), "evicted: " + a3.a(a2));
            }
        }
    }

    public j(int i2) {
        this.f6772a = new h<>();
        this.f6773b = new b();
        this.f6774c = new HashMap();
        this.f6775d = new HashMap();
        this.f6776e = i2;
    }

    @h0
    private <T> T a(a aVar) {
        return (T) this.f6772a.a((h<a, Object>) aVar);
    }

    private boolean a(int i2, Integer num) {
        return num != null && (d() || num.intValue() <= i2 * 8);
    }

    @Override // d.b.a.q.p.z.b
    public synchronized void a() {
        b(0);
    }

    private NavigableMap<Integer, Integer> b(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f6774c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f6774c.put(cls, treeMap);
        return treeMap;
    }

    @Override // d.b.a.q.p.z.b
    public synchronized void a(int i2) {
        try {
            if (i2 >= 40) {
                a();
            } else if (i2 >= 20 || i2 == 15) {
                b(this.f6776e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    int b() {
        int i2 = 0;
        for (Class<?> cls : this.f6774c.keySet()) {
            for (Integer num : this.f6774c.get(cls).keySet()) {
                i2 += num.intValue() * ((Integer) this.f6774c.get(cls).get(num)).intValue() * a((Class) cls).a();
            }
        }
        return i2;
    }

    private <T> d.b.a.q.p.z.a<T> a(T t) {
        return a((Class) t.getClass());
    }

    private <T> d.b.a.q.p.z.a<T> a(Class<T> cls) {
        g gVar = (d.b.a.q.p.z.a<T>) this.f6775d.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new i();
            } else if (cls.equals(byte[].class)) {
                gVar = new g();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f6775d.put(cls, gVar);
        }
        return gVar;
    }
}
