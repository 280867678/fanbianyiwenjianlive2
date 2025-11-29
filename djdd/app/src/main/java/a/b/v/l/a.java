package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: ArrayMap.java */
/* loaded from: classes.dex */
public class a<K, V> extends r<K, V> implements Map<K, V> {
    @h0
    l<K, V> m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ArrayMap.java */
    /* renamed from: a.b.v.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0034a extends l<K, V> {
        C0034a() {
        }

        @Override // a.b.v.l.l
        protected Object a(int i2, int i3) {
            return a.this.f659b[(i2 << 1) + i3];
        }

        @Override // a.b.v.l.l
        protected int b(Object obj) {
            return a.this.b(obj);
        }

        @Override // a.b.v.l.l
        protected int c() {
            return a.this.f660c;
        }

        @Override // a.b.v.l.l
        protected int a(Object obj) {
            return a.this.a(obj);
        }

        @Override // a.b.v.l.l
        protected Map<K, V> b() {
            return a.this;
        }

        @Override // a.b.v.l.l
        protected void a(K k2, V v) {
            a.this.put(k2, v);
        }

        @Override // a.b.v.l.l
        protected V a(int i2, V v) {
            return a.this.a(i2, (int) v);
        }

        @Override // a.b.v.l.l
        protected void a(int i2) {
            a.this.c(i2);
        }

        @Override // a.b.v.l.l
        protected void a() {
            a.this.clear();
        }
    }

    public a() {
    }

    private l<K, V> b() {
        if (this.m == null) {
            this.m = new C0034a();
        }
        return this.m;
    }

    public boolean a(@g0 Collection<?> collection) {
        return l.a((Map) this, collection);
    }

    public boolean c(@g0 Collection<?> collection) {
        return l.c(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return b().d();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return b().e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        a(this.f660c + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return b().f();
    }

    public a(int i2) {
        super(i2);
    }

    public a(r rVar) {
        super(rVar);
    }

    public boolean b(@g0 Collection<?> collection) {
        return l.b(this, collection);
    }
}
