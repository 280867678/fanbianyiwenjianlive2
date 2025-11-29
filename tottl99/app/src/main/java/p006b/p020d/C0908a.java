package p006b.p020d;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: b.d.a */
/* loaded from: classes.dex */
public class C0908a<K, V> extends C0921g<K, V> implements Map<K, V> {

    /* renamed from: h */
    AbstractC0915f<K, V> f4882h;

    /* renamed from: b.d.a$a */
    /* loaded from: classes.dex */
    public class C0909a extends AbstractC0915f<K, V> {
        C0909a() {
            C0908a.this = r1;
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: a */
        protected void mo5260a() {
            C0908a.this.clear();
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: b */
        protected Object mo5261b(int i, int i2) {
            return C0908a.this.f4931f[(i << 1) + i2];
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: c */
        protected Map<K, V> mo5262c() {
            return C0908a.this;
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: d */
        protected int mo5263d() {
            return C0908a.this.f4932g;
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: e */
        protected int mo5264e(Object obj) {
            return C0908a.this.mo5378f(obj);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: f */
        protected int mo5265f(Object obj) {
            return C0908a.this.mo5382h(obj);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: g */
        protected void mo5266g(K k, V v) {
            C0908a.this.put(k, v);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: h */
        protected void mo5267h(int i) {
            C0908a.this.mo5387k(i);
        }

        @Override // p006b.p020d.AbstractC0915f
        /* renamed from: i */
        protected V mo5268i(int i, V v) {
            return C0908a.this.mo5388l(i, v);
        }
    }

    public C0908a() {
    }

    public C0908a(int i) {
        super(i);
    }

    public C0908a(C0921g c0921g) {
        super(c0921g);
    }

    /* renamed from: n */
    private AbstractC0915f<K, V> m5061n() {
        if (this.f4882h == null) {
            this.f4882h = new C0909a();
        }
        return this.f4882h;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m5061n().mo5310l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m5061n().mo5311m();
    }

    /* renamed from: o */
    public boolean mo5257o(Collection<?> collection) {
        return AbstractC0915f.m5118p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        mo5372c(this.f4932g + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m5061n().mo5312n();
    }
}
