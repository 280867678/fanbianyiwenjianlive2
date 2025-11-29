package com.bumptech.glide.load.engine.p146a;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C2280k;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.engine.a.j */
/* loaded from: classes.dex */
public final class LruArrayPool implements ArrayPool {
    @VisibleForTesting

    /* renamed from: b */
    static final int f13443b = 8;

    /* renamed from: c */
    private static final int f13444c = 4194304;

    /* renamed from: d */
    private static final int f13445d = 2;

    /* renamed from: e */
    private final GroupedLinkedMap<C2131a, Object> f13446e;

    /* renamed from: f */
    private final C2132b f13447f;

    /* renamed from: g */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f13448g;

    /* renamed from: h */
    private final Map<Class<?>, ArrayAdapterInterface<?>> f13449h;

    /* renamed from: i */
    private final int f13450i;

    /* renamed from: j */
    private int f13451j;

    @VisibleForTesting
    public LruArrayPool() {
        this.f13446e = new GroupedLinkedMap<>();
        this.f13447f = new C2132b();
        this.f13448g = new HashMap();
        this.f13449h = new HashMap();
        this.f13450i = 4194304;
    }

    public LruArrayPool(int i) {
        this.f13446e = new GroupedLinkedMap<>();
        this.f13447f = new C2132b();
        this.f13448g = new HashMap();
        this.f13449h = new HashMap();
        this.f13450i = i;
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayPool
    @Deprecated
    /* renamed from: a */
    public <T> void mo28220a(T t, Class<T> cls) {
        mo28221a((LruArrayPool) t);
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayPool
    /* renamed from: a */
    public synchronized <T> void mo28221a(T t) {
        Class<?> cls = t.getClass();
        ArrayAdapterInterface<T> b = m28216b((Class) cls);
        int a = b.mo28232a((ArrayAdapterInterface<T>) t);
        int b2 = b.mo28230b() * a;
        if (m28218b(b2)) {
            C2131a a2 = this.f13447f.m28208a(a, cls);
            this.f13446e.m28241a(a2, t);
            NavigableMap<Integer, Integer> a3 = m28222a(cls);
            Integer num = (Integer) a3.get(Integer.valueOf(a2.f13452a));
            Integer valueOf = Integer.valueOf(a2.f13452a);
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            a3.put(valueOf, Integer.valueOf(i));
            this.f13451j += b2;
            m28211d();
        }
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayPool
    /* renamed from: b */
    public synchronized <T> T mo28217b(int i, Class<T> cls) {
        return (T) m28223a(this.f13447f.m28208a(i, cls), (Class<Object>) cls);
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayPool
    /* renamed from: a */
    public synchronized <T> T mo28226a(int i, Class<T> cls) {
        C2131a aVar;
        Integer ceilingKey = m28222a((Class<?>) cls).ceilingKey(Integer.valueOf(i));
        if (m28225a(i, ceilingKey)) {
            aVar = this.f13447f.m28208a(ceilingKey.intValue(), cls);
        } else {
            aVar = this.f13447f.m28208a(i, cls);
        }
        return (T) m28223a(aVar, (Class<Object>) cls);
    }

    /* renamed from: a */
    private <T> T m28223a(C2131a aVar, Class<T> cls) {
        ArrayAdapterInterface<T> b = m28216b((Class) cls);
        T t = (T) m28224a(aVar);
        if (t != null) {
            this.f13451j -= b.mo28232a((ArrayAdapterInterface<T>) t) * b.mo28230b();
            m28212c(b.mo28232a((ArrayAdapterInterface<T>) t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(b.mo28234a(), 2)) {
            Log.v(b.mo28234a(), "Allocated " + aVar.f13452a + " bytes");
        }
        return b.mo28233a(aVar.f13452a);
    }

    @Nullable
    /* renamed from: a */
    private <T> T m28224a(C2131a aVar) {
        return (T) this.f13446e.m28242a((GroupedLinkedMap<C2131a, Object>) aVar);
    }

    /* renamed from: b */
    private boolean m28218b(int i) {
        return i <= this.f13450i / 2;
    }

    /* renamed from: a */
    private boolean m28225a(int i, Integer num) {
        return num != null && (m28214c() || num.intValue() <= i * 8);
    }

    /* renamed from: c */
    private boolean m28214c() {
        int i = this.f13451j;
        return i == 0 || this.f13450i / i >= 2;
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayPool
    /* renamed from: a */
    public synchronized void mo28228a() {
        m28213c(0);
    }

    @Override // com.bumptech.glide.load.engine.p146a.ArrayPool
    /* renamed from: a */
    public synchronized void mo28227a(int i) {
        try {
            if (i >= 40) {
                mo28228a();
            } else if (i >= 20 || i == 15) {
                m28213c(this.f13450i / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    private void m28211d() {
        m28213c(this.f13450i);
    }

    /* renamed from: c */
    private void m28213c(int i) {
        while (this.f13451j > i) {
            Object a = this.f13446e.m28244a();
            C2280k.m27322a(a);
            ArrayAdapterInterface b = m28215b((LruArrayPool) a);
            this.f13451j -= b.mo28232a((ArrayAdapterInterface) a) * b.mo28230b();
            m28212c(b.mo28232a((ArrayAdapterInterface) a), a.getClass());
            if (Log.isLoggable(b.mo28234a(), 2)) {
                Log.v(b.mo28234a(), "evicted: " + b.mo28232a((ArrayAdapterInterface) a));
            }
        }
    }

    /* renamed from: c */
    private void m28212c(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> a = m28222a(cls);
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
    private NavigableMap<Integer, Integer> m28222a(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f13448g.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f13448g.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: b */
    private <T> ArrayAdapterInterface<T> m28215b(T t) {
        return m28216b((Class) t.getClass());
    }

    /* renamed from: b */
    private <T> ArrayAdapterInterface<T> m28216b(Class<T> cls) {
        ByteArrayAdapter gVar = (ArrayAdapterInterface<T>) this.f13449h.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new IntegerArrayAdapter();
            } else if (cls.equals(byte[].class)) {
                gVar = new ByteArrayAdapter();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f13449h.put(cls, gVar);
        }
        return gVar;
    }

    /* renamed from: b */
    int m28219b() {
        int i = 0;
        for (Class<?> cls : this.f13448g.keySet()) {
            for (Integer num : this.f13448g.get(cls).keySet()) {
                i += num.intValue() * ((Integer) this.f13448g.get(cls).get(num)).intValue() * m28216b((Class) cls).mo28230b();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.j$b */
    /* loaded from: classes.dex */
    public static final class C2132b extends BaseKeyPool<C2131a> {
        C2132b() {
        }

        /* renamed from: a */
        C2131a m28208a(int i, Class<?> cls) {
            C2131a c = m28247c();
            c.m28210a(i, cls);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C2131a mo28163b() {
            return new C2131a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* renamed from: com.bumptech.glide.load.engine.a.j$a */
    /* loaded from: classes.dex */
    public static final class C2131a implements Poolable {

        /* renamed from: a */
        int f13452a;

        /* renamed from: b */
        private final C2132b f13453b;

        /* renamed from: c */
        private Class<?> f13454c;

        C2131a(C2132b bVar) {
            this.f13453b = bVar;
        }

        /* renamed from: a */
        void m28210a(int i, Class<?> cls) {
            this.f13452a = i;
            this.f13454c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2131a)) {
                return false;
            }
            C2131a aVar = (C2131a) obj;
            return this.f13452a == aVar.f13452a && this.f13454c == aVar.f13454c;
        }

        public String toString() {
            return "Key{size=" + this.f13452a + "array=" + this.f13454c + '}';
        }

        @Override // com.bumptech.glide.load.engine.p146a.Poolable
        /* renamed from: a */
        public void mo28167a() {
            this.f13453b.m28248a(this);
        }

        public int hashCode() {
            int i = this.f13452a * 31;
            Class<?> cls = this.f13454c;
            return i + (cls != null ? cls.hashCode() : 0);
        }
    }
}
