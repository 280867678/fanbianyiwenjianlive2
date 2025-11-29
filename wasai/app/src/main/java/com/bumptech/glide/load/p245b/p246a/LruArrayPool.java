package com.bumptech.glide.load.p245b.p246a;

import android.util.Log;
import com.bumptech.glide.p241g.C2725j;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.bumptech.glide.load.b.a.j */
/* loaded from: classes.dex */
public final class LruArrayPool implements ArrayPool {

    /* renamed from: a */
    private final GroupedLinkedMap<C2754a, Object> f13787a;

    /* renamed from: b */
    private final C2755b f13788b;

    /* renamed from: c */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f13789c;

    /* renamed from: d */
    private final Map<Class<?>, ArrayAdapterInterface<?>> f13790d;

    /* renamed from: e */
    private final int f13791e;

    /* renamed from: f */
    private int f13792f;

    public LruArrayPool() {
        this.f13787a = new GroupedLinkedMap<>();
        this.f13788b = new C2755b();
        this.f13789c = new HashMap();
        this.f13790d = new HashMap();
        this.f13791e = NTLMConstants.FLAG_UNIDENTIFIED_6;
    }

    public LruArrayPool(int i) {
        this.f13787a = new GroupedLinkedMap<>();
        this.f13788b = new C2755b();
        this.f13789c = new HashMap();
        this.f13790d = new HashMap();
        this.f13791e = i;
    }

    @Override // com.bumptech.glide.load.p245b.p246a.ArrayPool
    /* renamed from: a */
    public synchronized <T> void mo11033a(T t) {
        Class<?> cls = t.getClass();
        ArrayAdapterInterface<T> b = m11029b((Class) cls);
        int a = b.mo11044a((ArrayAdapterInterface<T>) t);
        int b2 = b.mo11042b() * a;
        if (m11031b(b2)) {
            C2754a a2 = this.f13788b.m11022a(a, cls);
            this.f13787a.m11053a(a2, t);
            NavigableMap<Integer, Integer> a3 = m11034a(cls);
            Integer num = (Integer) a3.get(Integer.valueOf(a2.f13793a));
            Integer valueOf = Integer.valueOf(a2.f13793a);
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            a3.put(valueOf, Integer.valueOf(i));
            this.f13792f += b2;
            m11027c();
        }
    }

    @Override // com.bumptech.glide.load.p245b.p246a.ArrayPool
    /* renamed from: b */
    public synchronized <T> T mo11030b(int i, Class<T> cls) {
        return (T) m11035a(this.f13788b.m11022a(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.ArrayPool
    /* renamed from: a */
    public synchronized <T> T mo11038a(int i, Class<T> cls) {
        C2754a aVar;
        Integer ceilingKey = m11034a((Class<?>) cls).ceilingKey(Integer.valueOf(i));
        if (m11037a(i, ceilingKey)) {
            aVar = this.f13788b.m11022a(ceilingKey.intValue(), cls);
        } else {
            aVar = this.f13788b.m11022a(i, cls);
        }
        return (T) m11035a(aVar, cls);
    }

    /* renamed from: a */
    private <T> T m11035a(C2754a aVar, Class<T> cls) {
        ArrayAdapterInterface<T> b = m11029b((Class) cls);
        T t = (T) m11036a(aVar);
        if (t != null) {
            this.f13792f -= b.mo11044a((ArrayAdapterInterface<T>) t) * b.mo11042b();
            m11025c(b.mo11044a((ArrayAdapterInterface<T>) t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(b.mo11046a(), 2)) {
            Log.v(b.mo11046a(), "Allocated " + aVar.f13793a + " bytes");
        }
        return b.mo11045a(aVar.f13793a);
    }

    /* renamed from: a */
    private <T> T m11036a(C2754a aVar) {
        return (T) this.f13787a.m11054a((GroupedLinkedMap<C2754a, Object>) aVar);
    }

    /* renamed from: b */
    private boolean m11031b(int i) {
        return i <= this.f13791e / 2;
    }

    /* renamed from: a */
    private boolean m11037a(int i, Integer num) {
        return num != null && (m11032b() || num.intValue() <= i * 8);
    }

    /* renamed from: b */
    private boolean m11032b() {
        int i = this.f13792f;
        return i == 0 || this.f13791e / i >= 2;
    }

    @Override // com.bumptech.glide.load.p245b.p246a.ArrayPool
    /* renamed from: a */
    public synchronized void mo11040a() {
        m11026c(0);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.ArrayPool
    /* renamed from: a */
    public synchronized void mo11039a(int i) {
        try {
            if (i >= 40) {
                mo11040a();
            } else if (i >= 20 || i == 15) {
                m11026c(this.f13791e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    private void m11027c() {
        m11026c(this.f13791e);
    }

    /* renamed from: c */
    private void m11026c(int i) {
        while (this.f13792f > i) {
            Object a = this.f13787a.m11056a();
            C2725j.m11214a(a);
            ArrayAdapterInterface b = m11028b((LruArrayPool) a);
            this.f13792f -= b.mo11044a((ArrayAdapterInterface) a) * b.mo11042b();
            m11025c(b.mo11044a((ArrayAdapterInterface) a), a.getClass());
            if (Log.isLoggable(b.mo11046a(), 2)) {
                Log.v(b.mo11046a(), "evicted: " + b.mo11044a((ArrayAdapterInterface) a));
            }
        }
    }

    /* renamed from: c */
    private void m11025c(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> a = m11034a(cls);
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
    private NavigableMap<Integer, Integer> m11034a(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f13789c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f13789c.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: b */
    private <T> ArrayAdapterInterface<T> m11028b(T t) {
        return m11029b((Class) t.getClass());
    }

    /* renamed from: b */
    private <T> ArrayAdapterInterface<T> m11029b(Class<T> cls) {
        ByteArrayAdapter gVar = (ArrayAdapterInterface<T>) this.f13790d.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new IntegerArrayAdapter();
            } else if (cls.equals(byte[].class)) {
                gVar = new ByteArrayAdapter();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f13790d.put(cls, gVar);
        }
        return gVar;
    }

    /* compiled from: LruArrayPool.java */
    /* renamed from: com.bumptech.glide.load.b.a.j$b */
    /* loaded from: classes.dex */
    private static final class C2755b extends BaseKeyPool<C2754a> {
        C2755b() {
        }

        /* renamed from: a */
        C2754a m11022a(int i, Class<?> cls) {
            C2754a c = m11059c();
            c.m11024a(i, cls);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C2754a mo10988b() {
            return new C2754a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* renamed from: com.bumptech.glide.load.b.a.j$a */
    /* loaded from: classes.dex */
    public static final class C2754a implements Poolable {

        /* renamed from: a */
        int f13793a;

        /* renamed from: b */
        private final C2755b f13794b;

        /* renamed from: c */
        private Class<?> f13795c;

        C2754a(C2755b bVar) {
            this.f13794b = bVar;
        }

        /* renamed from: a */
        void m11024a(int i, Class<?> cls) {
            this.f13793a = i;
            this.f13795c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2754a)) {
                return false;
            }
            C2754a aVar = (C2754a) obj;
            return this.f13793a == aVar.f13793a && this.f13795c == aVar.f13795c;
        }

        public String toString() {
            return "Key{size=" + this.f13793a + "array=" + this.f13795c + '}';
        }

        @Override // com.bumptech.glide.load.p245b.p246a.Poolable
        /* renamed from: a */
        public void mo10992a() {
            this.f13794b.m11060a(this);
        }

        public int hashCode() {
            int i = this.f13793a * 31;
            Class<?> cls = this.f13795c;
            return i + (cls != null ? cls.hashCode() : 0);
        }
    }
}
