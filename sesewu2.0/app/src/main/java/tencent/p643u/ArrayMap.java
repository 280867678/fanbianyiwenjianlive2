package tencent.p643u;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import tencent.p643u.MapCollections;

/* renamed from: tencent.u.a */
/* loaded from: classes.dex */
public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {

    /* renamed from: h */
    public MapCollections<K, V> f20890h;

    /* compiled from: ArrayMap.java */
    /* renamed from: tencent.u.a$a */
    /* loaded from: classes.dex */
    public class C5536a extends MapCollections<K, V> {
        public C5536a() {
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: a */
        public void mo3250a() {
            ArrayMap.this.clear();
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: b */
        public Object mo3249b(int i, int i2) {
            return ArrayMap.this.f20932b[(i << 1) + i2];
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: c */
        public Map<K, V> mo3248c() {
            return ArrayMap.this;
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: d */
        public int mo3247d() {
            return ArrayMap.this.f20933c;
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: e */
        public int mo3246e(Object obj) {
            return ArrayMap.this.m3233e(obj);
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: f */
        public int mo3245f(Object obj) {
            return ArrayMap.this.m3231g(obj);
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: g */
        public void mo3244g(K k, V v) {
            ArrayMap.this.put(k, v);
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: h */
        public void mo3243h(int i) {
            ArrayMap.this.mo3228j(i);
        }

        @Override // tencent.p643u.MapCollections
        /* renamed from: i */
        public V mo3242i(int i, V v) {
            return ArrayMap.this.mo3227k(i, v);
        }
    }

    public ArrayMap() {
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        MapCollections<K, V> m = m3278m();
        if (m.f20917a == null) {
            m.f20917a = new MapCollections.C5540b();
        }
        return m.f20917a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        MapCollections<K, V> m = m3278m();
        if (m.f20918b == null) {
            m.f20918b = new MapCollections.C5541c();
        }
        return m.f20918b;
    }

    /* renamed from: m */
    public final MapCollections<K, V> m3278m() {
        if (this.f20890h == null) {
            this.f20890h = new C5536a();
        }
        return this.f20890h;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m3236b(map.size() + this.f20933c);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        MapCollections<K, V> m = m3278m();
        if (m.f20919c == null) {
            m.f20919c = new MapCollections.C5543e();
        }
        return m.f20919c;
    }

    public ArrayMap(int i) {
        super(i);
    }

    public ArrayMap(SimpleArrayMap hVar) {
        if (hVar != null) {
            mo3229i(hVar);
        }
    }
}
