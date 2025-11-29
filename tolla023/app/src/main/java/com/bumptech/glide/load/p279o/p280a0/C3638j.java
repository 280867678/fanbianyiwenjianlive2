package com.bumptech.glide.load.p279o.p280a0;

import android.util.Log;
import com.bumptech.glide.p300t.C4029j;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.o.a0.j */
/* loaded from: classes.dex */
public final class C3638j implements AbstractC3627b {

    /* renamed from: a */
    private final C3635h<C3639a, Object> f14294a = new C3635h<>();

    /* renamed from: b */
    private final C3640b f14295b = new C3640b();

    /* renamed from: c */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f14296c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, AbstractC3626a<?>> f14297d = new HashMap();

    /* renamed from: e */
    private final int f14298e;

    /* renamed from: f */
    private int f14299f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.j$a */
    /* loaded from: classes.dex */
    public static final class C3639a implements AbstractC3645m {

        /* renamed from: a */
        private final C3640b f14300a;

        /* renamed from: b */
        int f14301b;

        /* renamed from: c */
        private Class<?> f14302c;

        C3639a(C3640b c3640b) {
            this.f14300a = c3640b;
        }

        /* renamed from: a */
        void m14785a(int i, Class<?> cls) {
            this.f14301b = i;
            this.f14302c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3639a) {
                C3639a c3639a = (C3639a) obj;
                return this.f14301b == c3639a.f14301b && this.f14302c == c3639a.f14302c;
            }
            return false;
        }

        public int hashCode() {
            int i = this.f14301b * 31;
            Class<?> cls = this.f14302c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3645m
        public void offer() {
            this.f14300a.m14819c(this);
        }

        public String toString() {
            return "Key{size=" + this.f14301b + "array=" + this.f14302c + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.j$b */
    /* loaded from: classes.dex */
    public static final class C3640b extends AbstractC3631d<C3639a> {
        C3640b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3631d
        /* renamed from: d */
        public C3639a mo14752a() {
            return new C3639a(this);
        }

        /* renamed from: e */
        C3639a m14783e(int i, Class<?> cls) {
            C3639a m14820b = m14820b();
            m14820b.m14785a(i, cls);
            return m14820b;
        }
    }

    public C3638j(int i) {
        this.f14298e = i;
    }

    /* renamed from: f */
    private void m14796f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> m14789m = m14789m(cls);
        Integer num = (Integer) m14789m.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        int intValue = num.intValue();
        Integer valueOf = Integer.valueOf(i);
        if (intValue == 1) {
            m14789m.remove(valueOf);
        } else {
            m14789m.put(valueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    /* renamed from: g */
    private void m14795g() {
        m14794h(this.f14298e);
    }

    /* renamed from: h */
    private void m14794h(int i) {
        while (this.f14299f > i) {
            Object m14811f = this.f14294a.m14811f();
            C4029j.m13872d(m14811f);
            AbstractC3626a m14793i = m14793i(m14811f);
            this.f14299f -= m14793i.mo14802e(m14811f) * m14793i.mo14803d();
            m14796f(m14793i.mo14802e(m14811f), m14811f.getClass());
            if (Log.isLoggable(m14793i.mo14804c(), 2)) {
                Log.v(m14793i.mo14804c(), "evicted: " + m14793i.mo14802e(m14811f));
            }
        }
    }

    /* renamed from: i */
    private <T> AbstractC3626a<T> m14793i(T t) {
        return m14792j(t.getClass());
    }

    /* renamed from: j */
    private <T> AbstractC3626a<T> m14792j(Class<T> cls) {
        C3637i c3637i = (AbstractC3626a<T>) this.f14297d.get(cls);
        if (c3637i == null) {
            if (cls.equals(int[].class)) {
                c3637i = new C3637i();
            } else if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            } else {
                c3637i = new C3634g();
            }
            this.f14297d.put(cls, c3637i);
        }
        return c3637i;
    }

    /* renamed from: k */
    private <T> T m14791k(C3639a c3639a) {
        return (T) this.f14294a.m14816a(c3639a);
    }

    /* renamed from: l */
    private <T> T m14790l(C3639a c3639a, Class<T> cls) {
        AbstractC3626a<T> m14792j = m14792j(cls);
        T t = (T) m14791k(c3639a);
        if (t != null) {
            this.f14299f -= m14792j.mo14802e(t) * m14792j.mo14803d();
            m14796f(m14792j.mo14802e(t), cls);
        }
        if (t == null) {
            if (Log.isLoggable(m14792j.mo14804c(), 2)) {
                Log.v(m14792j.mo14804c(), "Allocated " + c3639a.f14301b + " bytes");
            }
            return m14792j.newArray(c3639a.f14301b);
        }
        return t;
    }

    /* renamed from: m */
    private NavigableMap<Integer, Integer> m14789m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f14296c.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f14296c.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    /* renamed from: n */
    private boolean m14788n() {
        int i = this.f14299f;
        return i == 0 || this.f14298e / i >= 2;
    }

    /* renamed from: o */
    private boolean m14787o(int i) {
        return i <= this.f14298e / 2;
    }

    /* renamed from: p */
    private boolean m14786p(int i, Integer num) {
        return num != null && (m14788n() || num.intValue() <= i * 8);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3627b
    /* renamed from: a */
    public synchronized void mo14801a(int i) {
        try {
            if (i >= 40) {
                mo14800b();
            } else if (i >= 20 || i == 15) {
                m14794h(this.f14298e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3627b
    /* renamed from: b */
    public synchronized void mo14800b() {
        m14794h(0);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3627b
    /* renamed from: c */
    public synchronized <T> T mo14799c(int i, Class<T> cls) {
        return (T) m14790l(this.f14295b.m14783e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3627b
    @Deprecated
    /* renamed from: d */
    public <T> void mo14798d(T t, Class<T> cls) {
        put(t);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3627b
    /* renamed from: e */
    public synchronized <T> T mo14797e(int i, Class<T> cls) {
        Integer ceilingKey;
        ceilingKey = m14789m(cls).ceilingKey(Integer.valueOf(i));
        return (T) m14790l(m14786p(i, ceilingKey) ? this.f14295b.m14783e(ceilingKey.intValue(), cls) : this.f14295b.m14783e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3627b
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        AbstractC3626a<T> m14792j = m14792j(cls);
        int mo14802e = m14792j.mo14802e(t);
        int mo14803d = m14792j.mo14803d() * mo14802e;
        if (!m14787o(mo14803d)) {
            return;
        }
        C3639a m14783e = this.f14295b.m14783e(mo14802e, cls);
        this.f14294a.m14813d(m14783e, t);
        NavigableMap<Integer, Integer> m14789m = m14789m(cls);
        Integer num = (Integer) m14789m.get(Integer.valueOf(m14783e.f14301b));
        Integer valueOf = Integer.valueOf(m14783e.f14301b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        m14789m.put(valueOf, Integer.valueOf(i));
        this.f14299f += mo14803d;
        m14795g();
    }
}
