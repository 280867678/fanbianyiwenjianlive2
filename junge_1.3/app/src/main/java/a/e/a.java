package a.e;

import a.e.g;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class a<K, V> extends h<K, V> implements Map<K, V> {
    public g<K, V> i;

    /* renamed from: a.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0011a extends g<K, V> {
        public C0011a() {
        }

        @Override // a.e.g
        public void a() {
            a.this.clear();
        }

        @Override // a.e.g
        public Object b(int i, int i2) {
            return a.this.f600c[(i << 1) + i2];
        }

        @Override // a.e.g
        public Map<K, V> c() {
            return a.this;
        }

        @Override // a.e.g
        public int d() {
            return a.this.f601d;
        }

        @Override // a.e.g
        public int e(Object obj) {
            return a.this.e(obj);
        }

        @Override // a.e.g
        public int f(Object obj) {
            return a.this.g(obj);
        }

        @Override // a.e.g
        public void g(K k, V v) {
            a.this.put(k, v);
        }

        @Override // a.e.g
        public void h(int i) {
            a.this.i(i);
        }

        @Override // a.e.g
        public V i(int i, V v) {
            int i2 = (i << 1) + 1;
            Object[] objArr = a.this.f600c;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }
    }

    public a() {
    }

    public a(int i) {
        super(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(h hVar) {
        if (hVar != null) {
            int i = hVar.f601d;
            b(this.f601d + i);
            if (this.f601d != 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    put(hVar.h(i2), hVar.k(i2));
                }
            } else if (i > 0) {
                System.arraycopy(hVar.f599b, 0, this.f599b, 0, i);
                System.arraycopy(hVar.f600c, 0, this.f600c, 0, i << 1);
                this.f601d = i;
            }
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V> l = l();
        if (l.f581a == null) {
            l.f581a = new g.b();
        }
        return l.f581a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        g<K, V> l = l();
        if (l.f582b == null) {
            l.f582b = new g.c();
        }
        return l.f582b;
    }

    public final g<K, V> l() {
        if (this.i == null) {
            this.i = new C0011a();
        }
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f601d);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        g<K, V> l = l();
        if (l.f583c == null) {
            l.f583c = new g.e();
        }
        return l.f583c;
    }
}
