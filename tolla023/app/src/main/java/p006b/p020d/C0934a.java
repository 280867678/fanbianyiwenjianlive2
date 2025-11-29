package p006b.p020d;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: b.d.a */
/* loaded from: classes.dex */
public class C0934a<K, V> extends C0947g<K, V> implements Map<K, V> {

    /* renamed from: h */
    AbstractC0941f<K, V> f4873h;

    /* renamed from: b.d.a$a */
    /* loaded from: classes.dex */
    public class C0935a extends AbstractC0941f<K, V> {
        C0935a() {
            C0934a.this = r1;
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: a */
        protected void mo23601a() {
            C0934a.this.clear();
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: b */
        protected Object mo23600b(int i, int i2) {
            return C0934a.this.f4922f[(i << 1) + i2];
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: c */
        protected Map<K, V> mo23599c() {
            return C0934a.this;
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: d */
        protected int mo23598d() {
            return C0934a.this.f4923g;
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: e */
        protected int mo23597e(Object obj) {
            return C0934a.this.m23576f(obj);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: f */
        protected int mo23596f(Object obj) {
            return C0934a.this.m23574h(obj);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: g */
        protected void mo23595g(K k, V v) {
            C0934a.this.put(k, v);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: h */
        protected void mo23594h(int i) {
            C0934a.this.mo13899k(i);
        }

        @Override // p006b.p020d.AbstractC0941f
        /* renamed from: i */
        protected V mo23593i(int i, V v) {
            return C0934a.this.mo13898l(i, v);
        }
    }

    public C0934a() {
    }

    public C0934a(int i) {
        super(i);
    }

    public C0934a(C0947g c0947g) {
        super(c0947g);
    }

    /* renamed from: n */
    private AbstractC0941f<K, V> m23637n() {
        if (this.f4873h == null) {
            this.f4873h = new C0935a();
        }
        return this.f4873h;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m23637n().m23590l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m23637n().m23589m();
    }

    /* renamed from: o */
    public boolean m23636o(Collection<?> collection) {
        return AbstractC0941f.m23586p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m23579c(this.f4923g + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m23637n().m23588n();
    }
}
