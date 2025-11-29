package p006b.p020d;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: b.d.a */
/* loaded from: classes.dex */
public class C0926a<K, V> extends C0939g<K, V> implements Map<K, V> {

    /* renamed from: h */
    AbstractC0933f<K, V> f4888h;

    /* renamed from: b.d.a$a */
    /* loaded from: classes.dex */
    public class C0927a extends AbstractC0933f<K, V> {
        C0927a() {
            C0926a.this = r1;
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: a */
        protected void mo22556a() {
            C0926a.this.clear();
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: b */
        protected Object mo22555b(int i, int i2) {
            return C0926a.this.f4937f[(i << 1) + i2];
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: c */
        protected Map<K, V> mo22554c() {
            return C0926a.this;
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: d */
        protected int mo22553d() {
            return C0926a.this.f4938g;
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: e */
        protected int mo22552e(Object obj) {
            return C0926a.this.m22531f(obj);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: f */
        protected int mo22551f(Object obj) {
            return C0926a.this.m22529h(obj);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: g */
        protected void mo22550g(K k, V v) {
            C0926a.this.put(k, v);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: h */
        protected void mo22549h(int i) {
            C0926a.this.mo12988k(i);
        }

        @Override // p006b.p020d.AbstractC0933f
        /* renamed from: i */
        protected V mo22548i(int i, V v) {
            return C0926a.this.mo12987l(i, v);
        }
    }

    public C0926a() {
    }

    public C0926a(int i) {
        super(i);
    }

    public C0926a(C0939g c0939g) {
        super(c0939g);
    }

    /* renamed from: n */
    private AbstractC0933f<K, V> m22592n() {
        if (this.f4888h == null) {
            this.f4888h = new C0927a();
        }
        return this.f4888h;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m22592n().m22545l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m22592n().m22544m();
    }

    /* renamed from: o */
    public boolean m22591o(Collection<?> collection) {
        return AbstractC0933f.m22541p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m22534c(this.f4938g + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m22592n().m22543n();
    }
}
