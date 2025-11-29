package com.bumptech.glide.load.p274o.p275a0;

import android.util.Log;
import com.bumptech.glide.p295t.C3956j;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.o.a0.j */
/* loaded from: classes.dex */
public final class C3565j implements AbstractC3554b {

    /* renamed from: a */
    private final C3562h<C3566a, Object> f14121a = new C3562h<>();

    /* renamed from: b */
    private final C3567b f14122b = new C3567b();

    /* renamed from: c */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f14123c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, AbstractC3553a<?>> f14124d = new HashMap();

    /* renamed from: e */
    private final int f14125e;

    /* renamed from: f */
    private int f14126f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.j$a */
    /* loaded from: classes.dex */
    public static final class C3566a implements AbstractC3572m {

        /* renamed from: a */
        private final C3567b f14127a;

        /* renamed from: b */
        int f14128b;

        /* renamed from: c */
        private Class<?> f14129c;

        C3566a(C3567b c3567b) {
            this.f14127a = c3567b;
        }

        /* renamed from: a */
        void m13874a(int i, Class<?> cls) {
            this.f14128b = i;
            this.f14129c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3566a) {
                C3566a c3566a = (C3566a) obj;
                return this.f14128b == c3566a.f14128b && this.f14129c == c3566a.f14129c;
            }
            return false;
        }

        public int hashCode() {
            int i = this.f14128b * 31;
            Class<?> cls = this.f14129c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3572m
        public void offer() {
            this.f14127a.m13908c(this);
        }

        public String toString() {
            return "Key{size=" + this.f14128b + "array=" + this.f14129c + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.j$b */
    /* loaded from: classes.dex */
    public static final class C3567b extends AbstractC3558d<C3566a> {
        C3567b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3558d
        /* renamed from: d */
        public C3566a mo13841a() {
            return new C3566a(this);
        }

        /* renamed from: e */
        C3566a m13872e(int i, Class<?> cls) {
            C3566a m13909b = m13909b();
            m13909b.m13874a(i, cls);
            return m13909b;
        }
    }

    public C3565j(int i) {
        this.f14125e = i;
    }

    /* renamed from: f */
    private void m13885f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> m13878m = m13878m(cls);
        Integer num = (Integer) m13878m.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        int intValue = num.intValue();
        Integer valueOf = Integer.valueOf(i);
        if (intValue == 1) {
            m13878m.remove(valueOf);
        } else {
            m13878m.put(valueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    /* renamed from: g */
    private void m13884g() {
        m13883h(this.f14125e);
    }

    /* renamed from: h */
    private void m13883h(int i) {
        while (this.f14126f > i) {
            Object m13900f = this.f14121a.m13900f();
            C3956j.m12961d(m13900f);
            AbstractC3553a m13882i = m13882i(m13900f);
            this.f14126f -= m13882i.mo13891e(m13900f) * m13882i.mo13892d();
            m13885f(m13882i.mo13891e(m13900f), m13900f.getClass());
            if (Log.isLoggable(m13882i.mo13893c(), 2)) {
                Log.v(m13882i.mo13893c(), "evicted: " + m13882i.mo13891e(m13900f));
            }
        }
    }

    /* renamed from: i */
    private <T> AbstractC3553a<T> m13882i(T t) {
        return m13881j(t.getClass());
    }

    /* renamed from: j */
    private <T> AbstractC3553a<T> m13881j(Class<T> cls) {
        C3564i c3564i = (AbstractC3553a<T>) this.f14124d.get(cls);
        if (c3564i == null) {
            if (cls.equals(int[].class)) {
                c3564i = new C3564i();
            } else if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            } else {
                c3564i = new C3561g();
            }
            this.f14124d.put(cls, c3564i);
        }
        return c3564i;
    }

    /* renamed from: k */
    private <T> T m13880k(C3566a c3566a) {
        return (T) this.f14121a.m13905a(c3566a);
    }

    /* renamed from: l */
    private <T> T m13879l(C3566a c3566a, Class<T> cls) {
        AbstractC3553a<T> m13881j = m13881j(cls);
        T t = (T) m13880k(c3566a);
        if (t != null) {
            this.f14126f -= m13881j.mo13891e(t) * m13881j.mo13892d();
            m13885f(m13881j.mo13891e(t), cls);
        }
        if (t == null) {
            if (Log.isLoggable(m13881j.mo13893c(), 2)) {
                Log.v(m13881j.mo13893c(), "Allocated " + c3566a.f14128b + " bytes");
            }
            return m13881j.newArray(c3566a.f14128b);
        }
        return t;
    }

    /* renamed from: m */
    private NavigableMap<Integer, Integer> m13878m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f14123c.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f14123c.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    /* renamed from: n */
    private boolean m13877n() {
        int i = this.f14126f;
        return i == 0 || this.f14125e / i >= 2;
    }

    /* renamed from: o */
    private boolean m13876o(int i) {
        return i <= this.f14125e / 2;
    }

    /* renamed from: p */
    private boolean m13875p(int i, Integer num) {
        return num != null && (m13877n() || num.intValue() <= i * 8);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3554b
    /* renamed from: a */
    public synchronized void mo13890a(int i) {
        try {
            if (i >= 40) {
                mo13889b();
            } else if (i >= 20 || i == 15) {
                m13883h(this.f14125e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3554b
    /* renamed from: b */
    public synchronized void mo13889b() {
        m13883h(0);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3554b
    /* renamed from: c */
    public synchronized <T> T mo13888c(int i, Class<T> cls) {
        return (T) m13879l(this.f14122b.m13872e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3554b
    @Deprecated
    /* renamed from: d */
    public <T> void mo13887d(T t, Class<T> cls) {
        put(t);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3554b
    /* renamed from: e */
    public synchronized <T> T mo13886e(int i, Class<T> cls) {
        Integer ceilingKey;
        ceilingKey = m13878m(cls).ceilingKey(Integer.valueOf(i));
        return (T) m13879l(m13875p(i, ceilingKey) ? this.f14122b.m13872e(ceilingKey.intValue(), cls) : this.f14122b.m13872e(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3554b
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        AbstractC3553a<T> m13881j = m13881j(cls);
        int mo13891e = m13881j.mo13891e(t);
        int mo13892d = m13881j.mo13892d() * mo13891e;
        if (!m13876o(mo13892d)) {
            return;
        }
        C3566a m13872e = this.f14122b.m13872e(mo13891e, cls);
        this.f14121a.m13902d(m13872e, t);
        NavigableMap<Integer, Integer> m13878m = m13878m(cls);
        Integer num = (Integer) m13878m.get(Integer.valueOf(m13872e.f14128b));
        Integer valueOf = Integer.valueOf(m13872e.f14128b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        m13878m.put(valueOf, Integer.valueOf(i));
        this.f14126f += mo13892d;
        m13884g();
    }
}
