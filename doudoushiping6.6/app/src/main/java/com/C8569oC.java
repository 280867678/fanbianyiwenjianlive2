package com;

import android.util.Log;
import arm.l9;
import arm.r9;
import arm.t9;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: ۖۖۢۢۢۖۖۢۖۢۢۢۖۢۢۖۢۖۢۖۖۢۢۖۢۢۖۖۖۖ */
/* renamed from: com.oC */
/* loaded from: classes6.dex */
public final class C8569oC implements AbstractC7969js {

    /* renamed from: a */
    public final r9<t9.a, Object> f27644a = new C8542nc();

    /* renamed from: b */
    public final C8568oB f27645b = new C8568oB();

    /* renamed from: c */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f27646c = new HashMap();

    /* renamed from: d */
    public final Map<Class<?>, l9<?>> f27647d = new HashMap();

    /* renamed from: e */
    public final int f27648e;

    /* renamed from: f */
    public int f27649f;

    public C8569oC(int i) {
        this.f27648e = i;
    }

    /* renamed from: a */
    public final <T> l9<T> m42129a(Class<T> cls) {
        AbstractC7639iE iEVar = this.f27647d.get(cls);
        if (iEVar == null) {
            if (cls.equals(int[].class)) {
                iEVar = new C8531nR();
            } else if (cls.equals(byte[].class)) {
                iEVar = new C8502mp();
            } else {
                StringBuilder a = C7565hQ.m44562a("No array pool found for: ");
                a.append(cls.getSimpleName());
                throw new IllegalArgumentException(a.toString());
            }
            this.f27647d.put(cls, iEVar);
        }
        return iEVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.AbstractC7969js
    /* renamed from: a */
    public synchronized <T> T mo42131a(int i, Class<T> cls) {
        t9.a aVar;
        boolean z;
        Integer ceilingKey = m42125b((Class<?>) cls).ceilingKey(Integer.valueOf(i));
        boolean z2 = false;
        if (ceilingKey != null) {
            int i2 = this.f27649f;
            if (i2 != 0 && this.f27648e / i2 < 2) {
                z = false;
                if (!z || ceilingKey.intValue() <= i * 8) {
                    z2 = true;
                }
            }
            z = true;
            if (!z) {
            }
            z2 = true;
        }
        if (z2) {
            aVar = this.f27645b.m42134a(ceilingKey.intValue(), cls);
        } else {
            t9.a aVar2 = (C8567oA) this.f27645b.m43621b();
            aVar2.f27642b = i;
            aVar2.f27643c = cls;
            aVar = aVar2;
        }
        return (T) m42130a(aVar, cls);
    }

    @Override // com.AbstractC7969js
    /* renamed from: a */
    public synchronized void mo42133a() {
        m42127b(0);
    }

    @Override // com.AbstractC7969js
    /* renamed from: a */
    public synchronized void mo42132a(int i) {
        try {
            if (i >= 40) {
                mo42133a();
            } else if (i >= 20 || i == 15) {
                m42127b(this.f27648e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public final NavigableMap<Integer, Integer> m42125b(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f27646c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f27646c.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: b */
    public final void m42127b(int i) {
        while (this.f27649f > i) {
            Object a = this.f27644a.m42168a();
            C11458rl.m33503a(a, "Argument must not be null");
            AbstractC7639iE a2 = m42129a((Class) a.getClass());
            this.f27649f -= a2.m44257b() * a2.m44258a(a);
            m42124c(a2.m44258a(a), a.getClass());
            if (Log.isLoggable(a2.m44259a(), 2)) {
                a2.m44259a();
                a2.m44258a(a);
            }
        }
    }

    /* renamed from: c */
    public final void m42124c(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> b = m42125b(cls);
        Integer num = (Integer) b.get(Integer.valueOf(i));
        if (num != null) {
            int intValue = num.intValue();
            Integer valueOf = Integer.valueOf(i);
            if (intValue == 1) {
                b.remove(valueOf);
            } else {
                b.put(valueOf, Integer.valueOf(num.intValue() - 1));
            }
        } else {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.AbstractC7969js
    /* renamed from: b */
    public synchronized <T> T mo42126b(int i, Class<T> cls) {
        C8567oA oAVar;
        oAVar = (C8567oA) this.f27645b.m43621b();
        oAVar.f27642b = i;
        oAVar.f27643c = cls;
        return (T) m42130a((t9.a) oAVar, (Class<Object>) cls);
    }

    /* renamed from: a */
    public final <T> T m42130a(t9.a aVar, Class<T> cls) {
        AbstractC7639iE a = m42129a((Class) cls);
        T t = (T) this.f27644a.m42167a(aVar);
        if (t != null) {
            this.f27649f -= a.m44257b() * a.m44258a(t);
            m42124c(a.m44258a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(a.m44259a(), 2)) {
            a.m44259a();
            int i = aVar.f27642b;
        }
        return (T) a.newArray(aVar.f27642b);
    }

    @Override // com.AbstractC7969js
    /* renamed from: a */
    public synchronized <T> void mo42128a(T t) {
        Class<?> cls = t.getClass();
        AbstractC7639iE a = m42129a((Class) cls);
        int a2 = a.m44258a(t);
        int b = a.m44257b() * a2;
        int i = 1;
        if (b <= this.f27648e / 2) {
            C8567oA a3 = this.f27645b.m42134a(a2, cls);
            this.f27644a.m42166a(a3, t);
            NavigableMap<Integer, Integer> b2 = m42125b(cls);
            Integer num = (Integer) b2.get(Integer.valueOf(a3.f27642b));
            Integer valueOf = Integer.valueOf(a3.f27642b);
            if (num != null) {
                i = 1 + num.intValue();
            }
            b2.put(valueOf, Integer.valueOf(i));
            this.f27649f += b;
            m42127b(this.f27648e);
        }
    }
}
