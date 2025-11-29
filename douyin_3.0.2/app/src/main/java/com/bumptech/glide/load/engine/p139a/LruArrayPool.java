package com.bumptech.glide.load.engine.p139a;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C1995k;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.engine.a.j */
/* loaded from: classes.dex */
public final class LruArrayPool implements ArrayPool {
    @VisibleForTesting

    /* renamed from: b */
    static final int f11699b = 8;

    /* renamed from: c */
    private static final int f11700c = 4194304;

    /* renamed from: d */
    private static final int f11701d = 2;

    /* renamed from: e */
    private final GroupedLinkedMap<C1846a, Object> f11702e;

    /* renamed from: f */
    private final C1847b f11703f;

    /* renamed from: g */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f11704g;

    /* renamed from: h */
    private final Map<Class<?>, ArrayAdapterInterface<?>> f11705h;

    /* renamed from: i */
    private final int f11706i;

    /* renamed from: j */
    private int f11707j;

    @VisibleForTesting
    public LruArrayPool() {
        this.f11702e = new GroupedLinkedMap<>();
        this.f11703f = new C1847b();
        this.f11704g = new HashMap();
        this.f11705h = new HashMap();
        this.f11706i = 4194304;
    }

    public LruArrayPool(int i) {
        this.f11702e = new GroupedLinkedMap<>();
        this.f11703f = new C1847b();
        this.f11704g = new HashMap();
        this.f11705h = new HashMap();
        this.f11706i = i;
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayPool
    @Deprecated
    /* renamed from: a */
    public <T> void mo25087a(T t, Class<T> cls) {
        mo25088a((LruArrayPool) t);
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayPool
    /* renamed from: a */
    public synchronized <T> void mo25088a(T t) {
        Class<?> cls = t.getClass();
        ArrayAdapterInterface<T> b = m25083b((Class) cls);
        int a = b.mo25099a((ArrayAdapterInterface<T>) t);
        int b2 = b.mo25097b() * a;
        if (m25085b(b2)) {
            C1846a a2 = this.f11703f.m25075a(a, cls);
            this.f11702e.m25108a(a2, t);
            NavigableMap<Integer, Integer> a3 = m25089a(cls);
            Integer num = (Integer) a3.get(Integer.valueOf(a2.f11708a));
            Integer valueOf = Integer.valueOf(a2.f11708a);
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            a3.put(valueOf, Integer.valueOf(i));
            this.f11707j += b2;
            m25078d();
        }
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayPool
    /* renamed from: b */
    public synchronized <T> T mo25084b(int i, Class<T> cls) {
        return (T) m25090a(this.f11703f.m25075a(i, cls), (Class<Object>) cls);
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayPool
    /* renamed from: a */
    public synchronized <T> T mo25093a(int i, Class<T> cls) {
        C1846a aVar;
        Integer ceilingKey = m25089a((Class<?>) cls).ceilingKey(Integer.valueOf(i));
        if (m25092a(i, ceilingKey)) {
            aVar = this.f11703f.m25075a(ceilingKey.intValue(), cls);
        } else {
            aVar = this.f11703f.m25075a(i, cls);
        }
        return (T) m25090a(aVar, (Class<Object>) cls);
    }

    /* renamed from: a */
    private <T> T m25090a(C1846a aVar, Class<T> cls) {
        ArrayAdapterInterface<T> b = m25083b((Class) cls);
        T t = (T) m25091a(aVar);
        if (t != null) {
            this.f11707j -= b.mo25099a((ArrayAdapterInterface<T>) t) * b.mo25097b();
            m25079c(b.mo25099a((ArrayAdapterInterface<T>) t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(b.mo25101a(), 2)) {
            Log.v(b.mo25101a(), "Allocated " + aVar.f11708a + " bytes");
        }
        return b.mo25100a(aVar.f11708a);
    }

    @Nullable
    /* renamed from: a */
    private <T> T m25091a(C1846a aVar) {
        return (T) this.f11702e.m25109a((GroupedLinkedMap<C1846a, Object>) aVar);
    }

    /* renamed from: b */
    private boolean m25085b(int i) {
        return i <= this.f11706i / 2;
    }

    /* renamed from: a */
    private boolean m25092a(int i, Integer num) {
        return num != null && (m25081c() || num.intValue() <= i * 8);
    }

    /* renamed from: c */
    private boolean m25081c() {
        int i = this.f11707j;
        return i == 0 || this.f11706i / i >= 2;
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayPool
    /* renamed from: a */
    public synchronized void mo25095a() {
        m25080c(0);
    }

    @Override // com.bumptech.glide.load.engine.p139a.ArrayPool
    /* renamed from: a */
    public synchronized void mo25094a(int i) {
        try {
            if (i >= 40) {
                mo25095a();
            } else if (i >= 20 || i == 15) {
                m25080c(this.f11706i / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    private void m25078d() {
        m25080c(this.f11706i);
    }

    /* renamed from: c */
    private void m25080c(int i) {
        while (this.f11707j > i) {
            Object a = this.f11702e.m25111a();
            C1995k.m24189a(a);
            ArrayAdapterInterface b = m25082b((LruArrayPool) a);
            this.f11707j -= b.mo25099a((ArrayAdapterInterface) a) * b.mo25097b();
            m25079c(b.mo25099a((ArrayAdapterInterface) a), a.getClass());
            if (Log.isLoggable(b.mo25101a(), 2)) {
                Log.v(b.mo25101a(), "evicted: " + b.mo25099a((ArrayAdapterInterface) a));
            }
        }
    }

    /* renamed from: c */
    private void m25079c(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> a = m25089a(cls);
        Integer num = (Integer) a.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        } else if (num.intValue() == 1) {
            a.remove(Integer.valueOf(i));
        } else {
            a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
        }
    }

    /* renamed from: a */
    private NavigableMap<Integer, Integer> m25089a(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f11704g.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f11704g.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: b */
    private <T> ArrayAdapterInterface<T> m25082b(T t) {
        return m25083b((Class) t.getClass());
    }

    /* renamed from: b */
    private <T> ArrayAdapterInterface<T> m25083b(Class<T> cls) {
        ByteArrayAdapter gVar = (ArrayAdapterInterface<T>) this.f11705h.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new IntegerArrayAdapter();
            } else if (cls.equals(byte[].class)) {
                gVar = new ByteArrayAdapter();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f11705h.put(cls, gVar);
        }
        return gVar;
    }

    /* renamed from: b */
    int m25086b() {
        int i = 0;
        for (Class<?> cls : this.f11704g.keySet()) {
            for (Integer num : this.f11704g.get(cls).keySet()) {
                i += num.intValue() * ((Integer) this.f11704g.get(cls).get(num)).intValue() * m25083b((Class) cls).mo25097b();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.j$b */
    /* loaded from: classes.dex */
    public static final class C1847b extends BaseKeyPool<C1846a> {
        C1847b() {
        }

        /* renamed from: a */
        C1846a m25075a(int i, Class<?> cls) {
            C1846a c = m25114c();
            c.m25077a(i, cls);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C1846a mo25030b() {
            return new C1846a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.j$a */
    /* loaded from: classes.dex */
    public static final class C1846a implements Poolable {

        /* renamed from: a */
        int f11708a;

        /* renamed from: b */
        private final C1847b f11709b;

        /* renamed from: c */
        private Class<?> f11710c;

        C1846a(C1847b bVar) {
            this.f11709b = bVar;
        }

        /* renamed from: a */
        void m25077a(int i, Class<?> cls) {
            this.f11708a = i;
            this.f11710c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1846a)) {
                return false;
            }
            C1846a aVar = (C1846a) obj;
            return this.f11708a == aVar.f11708a && this.f11710c == aVar.f11710c;
        }

        public String toString() {
            return "Key{size=" + this.f11708a + "array=" + this.f11710c + '}';
        }

        @Override // com.bumptech.glide.load.engine.p139a.Poolable
        /* renamed from: a */
        public void mo25034a() {
            this.f11709b.m25115a(this);
        }

        public int hashCode() {
            int i = this.f11708a * 31;
            Class<?> cls = this.f11710c;
            return i + (cls != null ? cls.hashCode() : 0);
        }
    }
}
