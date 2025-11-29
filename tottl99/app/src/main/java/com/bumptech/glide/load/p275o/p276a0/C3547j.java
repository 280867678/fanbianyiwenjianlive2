package com.bumptech.glide.load.p275o.p276a0;

import android.util.Log;
import com.bumptech.glide.p296t.C3938j;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.o.a0.j */
/* loaded from: classes.dex */
public final class C3547j implements AbstractC3536b {

    /* renamed from: a */
    private final C3544h<C3548a, Object> f14115a = new C3544h<>();

    /* renamed from: b */
    private final C3549b f14116b = new C3549b();

    /* renamed from: c */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f14117c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, AbstractC3535a<?>> f14118d = new HashMap();

    /* renamed from: e */
    private final int f14119e;

    /* renamed from: f */
    private int f14120f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.j$a */
    /* loaded from: classes.dex */
    public static final class C3548a implements AbstractC3554m {

        /* renamed from: a */
        private final C3549b f14121a;

        /* renamed from: b */
        int f14122b;

        /* renamed from: c */
        private Class<?> f14123c;

        C3548a(C3549b c3549b) {
            this.f14121a = c3549b;
        }

        /* renamed from: a */
        void mo13060a(int i, Class<?> cls) {
            this.f14122b = i;
            this.f14123c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3548a) {
                C3548a c3548a = (C3548a) obj;
                return this.f14122b == c3548a.f14122b && this.f14123c == c3548a.f14123c;
            }
            return false;
        }

        public int hashCode() {
            int i = this.f14122b * 31;
            Class<?> cls = this.f14123c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3554m
        public void offer() {
            this.f14121a.mo13043c(this);
        }

        public String toString() {
            return "Key{size=" + this.f14122b + "array=" + this.f14123c + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.j$b */
    /* loaded from: classes.dex */
    public static final class C3549b extends AbstractC3540d<C3548a> {
        C3549b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3540d
        /* renamed from: d */
        public C3548a mo13039a() {
            return new C3548a(this);
        }

        /* renamed from: e */
        C3548a mo13065e(int i, Class<?> cls) {
            C3548a mo13042b = mo13042b();
            mo13042b.mo13060a(i, cls);
            return mo13042b;
        }
    }

    public C3547j(int i) {
        this.f14119e = i;
    }

    /* renamed from: f */
    private void m16100f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> m16107m = m16107m(cls);
        Integer num = (Integer) m16107m.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        int intValue = num.intValue();
        Integer valueOf = Integer.valueOf(i);
        if (intValue == 1) {
            m16107m.remove(valueOf);
        } else {
            m16107m.put(valueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    /* renamed from: g */
    private void m16101g() {
        m16102h(this.f14119e);
    }

    /* renamed from: h */
    private void m16102h(int i) {
        while (this.f14120f > i) {
            Object mo13053f = this.f14115a.mo13053f();
            C3938j.m17439d(mo13053f);
            AbstractC3535a m16103i = m16103i(mo13053f);
            this.f14120f -= m16103i.mo13019e(mo13053f) * m16103i.mo13018d();
            m16100f(m16103i.mo13019e(mo13053f), mo13053f.getClass());
            if (Log.isLoggable(m16103i.mo13017c(), 2)) {
                Log.v(m16103i.mo13017c(), "evicted: " + m16103i.mo13019e(mo13053f));
            }
        }
    }

    /* renamed from: i */
    private <T> AbstractC3535a<T> m16103i(T t) {
        return m16104j(t.getClass());
    }

    /* renamed from: j */
    private <T> AbstractC3535a<T> m16104j(Class<T> cls) {
        C3546i c3546i = (AbstractC3535a<T>) this.f14118d.get(cls);
        if (c3546i == null) {
            if (cls.equals(int[].class)) {
                c3546i = new C3546i();
            } else if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            } else {
                c3546i = new C3543g();
            }
            this.f14118d.put(cls, c3546i);
        }
        return c3546i;
    }

    /* renamed from: k */
    private <T> T m16105k(C3548a c3548a) {
        return (T) this.f14115a.mo13051a(c3548a);
    }

    /* renamed from: l */
    private <T> T m16106l(C3548a c3548a, Class<T> cls) {
        AbstractC3535a<T> m16104j = m16104j(cls);
        T t = (T) m16105k(c3548a);
        if (t != null) {
            this.f14120f -= m16104j.mo13019e(t) * m16104j.mo13018d();
            m16100f(m16104j.mo13019e(t), cls);
        }
        if (t == null) {
            if (Log.isLoggable(m16104j.mo13017c(), 2)) {
                Log.v(m16104j.mo13017c(), "Allocated " + c3548a.f14122b + " bytes");
            }
            return m16104j.newArray(c3548a.f14122b);
        }
        return t;
    }

    /* renamed from: m */
    private NavigableMap<Integer, Integer> m16107m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f14117c.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f14117c.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    /* renamed from: n */
    private boolean m16108n() {
        int i = this.f14120f;
        return i == 0 || this.f14119e / i >= 2;
    }

    /* renamed from: o */
    private boolean m16109o(int i) {
        return i <= this.f14119e / 2;
    }

    /* renamed from: p */
    private boolean m16110p(int i, Integer num) {
        return num != null && (m16108n() || num.intValue() <= i * 8);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3536b
    /* renamed from: a */
    public synchronized void mo13021a(int i) {
        try {
            if (i >= 40) {
                mo13022b();
            } else if (i >= 20 || i == 15) {
                m16102h(this.f14119e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3536b
    /* renamed from: b */
    public synchronized void mo13022b() {
        m16102h(0);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3536b
    /* renamed from: c */
    public synchronized <T> T mo13023c(int i, Class<T> cls) {
        return (T) m16106l(this.f14116b.mo13065e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3536b
    @Deprecated
    /* renamed from: d */
    public <T> void mo13024d(T t, Class<T> cls) {
        put(t);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3536b
    /* renamed from: e */
    public synchronized <T> T mo13025e(int i, Class<T> cls) {
        Integer ceilingKey;
        ceilingKey = m16107m(cls).ceilingKey(Integer.valueOf(i));
        return (T) m16106l(m16110p(i, ceilingKey) ? this.f14116b.mo13065e(ceilingKey.intValue(), cls) : this.f14116b.mo13065e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3536b
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        AbstractC3535a<T> m16104j = m16104j(cls);
        int mo13019e = m16104j.mo13019e(t);
        int mo13018d = m16104j.mo13018d() * mo13019e;
        if (!m16109o(mo13018d)) {
            return;
        }
        C3548a mo13065e = this.f14116b.mo13065e(mo13019e, cls);
        this.f14115a.mo13052d(mo13065e, t);
        NavigableMap<Integer, Integer> m16107m = m16107m(cls);
        Integer num = (Integer) m16107m.get(Integer.valueOf(mo13065e.f14122b));
        Integer valueOf = Integer.valueOf(mo13065e.f14122b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        m16107m.put(valueOf, Integer.valueOf(i));
        this.f14120f += mo13018d;
        m16101g();
    }
}
