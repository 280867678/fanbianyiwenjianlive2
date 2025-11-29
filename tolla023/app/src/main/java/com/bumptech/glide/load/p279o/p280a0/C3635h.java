package com.bumptech.glide.load.p279o.p280a0;

import com.bumptech.glide.load.p279o.p280a0.AbstractC3645m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.o.a0.h */
/* loaded from: classes.dex */
class C3635h<K extends AbstractC3645m, V> {

    /* renamed from: a */
    private final C3636a<K, V> f14288a = new C3636a<>();

    /* renamed from: b */
    private final Map<K, C3636a<K, V>> f14289b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.h$a */
    /* loaded from: classes.dex */
    public static class C3636a<K, V> {

        /* renamed from: a */
        final K f14290a;

        /* renamed from: b */
        private List<V> f14291b;

        /* renamed from: c */
        C3636a<K, V> f14292c;

        /* renamed from: d */
        C3636a<K, V> f14293d;

        C3636a() {
            this(null);
        }

        C3636a(K k) {
            this.f14293d = this;
            this.f14292c = this;
            this.f14290a = k;
        }

        /* renamed from: a */
        public void m14809a(V v) {
            if (this.f14291b == null) {
                this.f14291b = new ArrayList();
            }
            this.f14291b.add(v);
        }

        /* renamed from: b */
        public V m14808b() {
            int m14807c = m14807c();
            if (m14807c > 0) {
                return this.f14291b.remove(m14807c - 1);
            }
            return null;
        }

        /* renamed from: c */
        public int m14807c() {
            List<V> list = this.f14291b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    /* renamed from: b */
    private void m14815b(C3636a<K, V> c3636a) {
        m14812e(c3636a);
        C3636a<K, V> c3636a2 = this.f14288a;
        c3636a.f14293d = c3636a2;
        c3636a.f14292c = c3636a2.f14292c;
        m14810g(c3636a);
    }

    /* renamed from: c */
    private void m14814c(C3636a<K, V> c3636a) {
        m14812e(c3636a);
        C3636a<K, V> c3636a2 = this.f14288a;
        c3636a.f14293d = c3636a2.f14293d;
        c3636a.f14292c = c3636a2;
        m14810g(c3636a);
    }

    /* renamed from: e */
    private static <K, V> void m14812e(C3636a<K, V> c3636a) {
        C3636a<K, V> c3636a2 = c3636a.f14293d;
        c3636a2.f14292c = c3636a.f14292c;
        c3636a.f14292c.f14293d = c3636a2;
    }

    /* renamed from: g */
    private static <K, V> void m14810g(C3636a<K, V> c3636a) {
        c3636a.f14292c.f14293d = c3636a;
        c3636a.f14293d.f14292c = c3636a;
    }

    /* renamed from: a */
    public V m14816a(K k) {
        C3636a<K, V> c3636a = this.f14289b.get(k);
        if (c3636a == null) {
            c3636a = new C3636a<>(k);
            this.f14289b.put(k, c3636a);
        } else {
            k.offer();
        }
        m14815b(c3636a);
        return c3636a.m14808b();
    }

    /* renamed from: d */
    public void m14813d(K k, V v) {
        C3636a<K, V> c3636a = this.f14289b.get(k);
        if (c3636a == null) {
            c3636a = new C3636a<>(k);
            m14814c(c3636a);
            this.f14289b.put(k, c3636a);
        } else {
            k.offer();
        }
        c3636a.m14809a(v);
    }

    /* renamed from: f */
    public V m14811f() {
        C3636a c3636a = this.f14288a;
        while (true) {
            c3636a = c3636a.f14293d;
            if (!c3636a.equals(this.f14288a)) {
                V v = (V) c3636a.m14808b();
                if (v != null) {
                    return v;
                }
                m14812e(c3636a);
                this.f14289b.remove(c3636a.f14290a);
                ((AbstractC3645m) c3636a.f14290a).offer();
            } else {
                return null;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C3636a c3636a = this.f14288a.f14292c; !c3636a.equals(this.f14288a); c3636a = c3636a.f14292c) {
            z = true;
            sb.append('{');
            sb.append(c3636a.f14290a);
            sb.append(':');
            sb.append(c3636a.m14807c());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
