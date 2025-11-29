package com.bumptech.glide.load.p274o.p275a0;

import com.bumptech.glide.load.p274o.p275a0.AbstractC3572m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.o.a0.h */
/* loaded from: classes.dex */
class C3562h<K extends AbstractC3572m, V> {

    /* renamed from: a */
    private final C3563a<K, V> f14115a = new C3563a<>();

    /* renamed from: b */
    private final Map<K, C3563a<K, V>> f14116b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.h$a */
    /* loaded from: classes.dex */
    public static class C3563a<K, V> {

        /* renamed from: a */
        final K f14117a;

        /* renamed from: b */
        private List<V> f14118b;

        /* renamed from: c */
        C3563a<K, V> f14119c;

        /* renamed from: d */
        C3563a<K, V> f14120d;

        C3563a() {
            this(null);
        }

        C3563a(K k) {
            this.f14120d = this;
            this.f14119c = this;
            this.f14117a = k;
        }

        /* renamed from: a */
        public void m13898a(V v) {
            if (this.f14118b == null) {
                this.f14118b = new ArrayList();
            }
            this.f14118b.add(v);
        }

        /* renamed from: b */
        public V m13897b() {
            int m13896c = m13896c();
            if (m13896c > 0) {
                return this.f14118b.remove(m13896c - 1);
            }
            return null;
        }

        /* renamed from: c */
        public int m13896c() {
            List<V> list = this.f14118b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    /* renamed from: b */
    private void m13904b(C3563a<K, V> c3563a) {
        m13901e(c3563a);
        C3563a<K, V> c3563a2 = this.f14115a;
        c3563a.f14120d = c3563a2;
        c3563a.f14119c = c3563a2.f14119c;
        m13899g(c3563a);
    }

    /* renamed from: c */
    private void m13903c(C3563a<K, V> c3563a) {
        m13901e(c3563a);
        C3563a<K, V> c3563a2 = this.f14115a;
        c3563a.f14120d = c3563a2.f14120d;
        c3563a.f14119c = c3563a2;
        m13899g(c3563a);
    }

    /* renamed from: e */
    private static <K, V> void m13901e(C3563a<K, V> c3563a) {
        C3563a<K, V> c3563a2 = c3563a.f14120d;
        c3563a2.f14119c = c3563a.f14119c;
        c3563a.f14119c.f14120d = c3563a2;
    }

    /* renamed from: g */
    private static <K, V> void m13899g(C3563a<K, V> c3563a) {
        c3563a.f14119c.f14120d = c3563a;
        c3563a.f14120d.f14119c = c3563a;
    }

    /* renamed from: a */
    public V m13905a(K k) {
        C3563a<K, V> c3563a = this.f14116b.get(k);
        if (c3563a == null) {
            c3563a = new C3563a<>(k);
            this.f14116b.put(k, c3563a);
        } else {
            k.offer();
        }
        m13904b(c3563a);
        return c3563a.m13897b();
    }

    /* renamed from: d */
    public void m13902d(K k, V v) {
        C3563a<K, V> c3563a = this.f14116b.get(k);
        if (c3563a == null) {
            c3563a = new C3563a<>(k);
            m13903c(c3563a);
            this.f14116b.put(k, c3563a);
        } else {
            k.offer();
        }
        c3563a.m13898a(v);
    }

    /* renamed from: f */
    public V m13900f() {
        C3563a c3563a = this.f14115a;
        while (true) {
            c3563a = c3563a.f14120d;
            if (!c3563a.equals(this.f14115a)) {
                V v = (V) c3563a.m13897b();
                if (v != null) {
                    return v;
                }
                m13901e(c3563a);
                this.f14116b.remove(c3563a.f14117a);
                ((AbstractC3572m) c3563a.f14117a).offer();
            } else {
                return null;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C3563a c3563a = this.f14115a.f14119c; !c3563a.equals(this.f14115a); c3563a = c3563a.f14119c) {
            z = true;
            sb.append('{');
            sb.append(c3563a.f14117a);
            sb.append(':');
            sb.append(c3563a.m13896c());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
