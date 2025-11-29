package com.bumptech.glide.load.p275o.p276a0;

import com.bumptech.glide.load.p275o.p276a0.AbstractC3554m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.o.a0.h */
/* loaded from: classes.dex */
class C3544h<K extends AbstractC3554m, V> {

    /* renamed from: a */
    private final C3545a<K, V> f14109a = new C3545a<>();

    /* renamed from: b */
    private final Map<K, C3545a<K, V>> f14110b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.a0.h$a */
    /* loaded from: classes.dex */
    public static class C3545a<K, V> {

        /* renamed from: a */
        final K f14111a;

        /* renamed from: b */
        private List<V> f14112b;

        /* renamed from: c */
        C3545a<K, V> f14113c;

        /* renamed from: d */
        C3545a<K, V> f14114d;

        C3545a() {
            this(null);
        }

        C3545a(K k) {
            this.f14114d = this;
            this.f14113c = this;
            this.f14111a = k;
        }

        /* renamed from: a */
        public void mo13055a(V v) {
            if (this.f14112b == null) {
                this.f14112b = new ArrayList();
            }
            this.f14112b.add(v);
        }

        /* renamed from: b */
        public V mo13056b() {
            int mo13057c = mo13057c();
            if (mo13057c > 0) {
                return this.f14112b.remove(mo13057c - 1);
            }
            return null;
        }

        /* renamed from: c */
        public int mo13057c() {
            List<V> list = this.f14112b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    /* renamed from: b */
    private void m16085b(C3545a<K, V> c3545a) {
        m16087e(c3545a);
        C3545a<K, V> c3545a2 = this.f14109a;
        c3545a.f14114d = c3545a2;
        c3545a.f14113c = c3545a2.f14113c;
        m16088g(c3545a);
    }

    /* renamed from: c */
    private void m16086c(C3545a<K, V> c3545a) {
        m16087e(c3545a);
        C3545a<K, V> c3545a2 = this.f14109a;
        c3545a.f14114d = c3545a2.f14114d;
        c3545a.f14113c = c3545a2;
        m16088g(c3545a);
    }

    /* renamed from: e */
    private static <K, V> void m16087e(C3545a<K, V> c3545a) {
        C3545a<K, V> c3545a2 = c3545a.f14114d;
        c3545a2.f14113c = c3545a.f14113c;
        c3545a.f14113c.f14114d = c3545a2;
    }

    /* renamed from: g */
    private static <K, V> void m16088g(C3545a<K, V> c3545a) {
        c3545a.f14113c.f14114d = c3545a;
        c3545a.f14114d.f14113c = c3545a;
    }

    /* renamed from: a */
    public V mo13051a(K k) {
        C3545a<K, V> c3545a = this.f14110b.get(k);
        if (c3545a == null) {
            c3545a = new C3545a<>(k);
            this.f14110b.put(k, c3545a);
        } else {
            k.offer();
        }
        m16085b(c3545a);
        return c3545a.mo13056b();
    }

    /* renamed from: d */
    public void mo13052d(K k, V v) {
        C3545a<K, V> c3545a = this.f14110b.get(k);
        if (c3545a == null) {
            c3545a = new C3545a<>(k);
            m16086c(c3545a);
            this.f14110b.put(k, c3545a);
        } else {
            k.offer();
        }
        c3545a.mo13055a(v);
    }

    /* renamed from: f */
    public V mo13053f() {
        C3545a c3545a = this.f14109a;
        while (true) {
            c3545a = c3545a.f14114d;
            if (!c3545a.equals(this.f14109a)) {
                V v = (V) c3545a.mo13056b();
                if (v != null) {
                    return v;
                }
                m16087e(c3545a);
                this.f14110b.remove(c3545a.f14111a);
                ((AbstractC3554m) c3545a.f14111a).offer();
            } else {
                return null;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (C3545a c3545a = this.f14109a.f14113c; !c3545a.equals(this.f14109a); c3545a = c3545a.f14113c) {
            z = true;
            sb.append('{');
            sb.append(c3545a.f14111a);
            sb.append(':');
            sb.append(c3545a.mo13057c());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
