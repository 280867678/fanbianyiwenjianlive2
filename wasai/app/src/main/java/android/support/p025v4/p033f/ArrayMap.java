package android.support.p025v4.p033f;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: android.support.v4.f.a */
/* loaded from: classes.dex */
public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {

    /* renamed from: a */
    MapCollections<K, V> f2032a;

    public ArrayMap() {
    }

    public ArrayMap(int i) {
        super(i);
    }

    public ArrayMap(SimpleArrayMap mVar) {
        super(mVar);
    }

    /* renamed from: b */
    private MapCollections<K, V> m24327b() {
        if (this.f2032a == null) {
            this.f2032a = new MapCollections<K, V>() { // from class: android.support.v4.f.a.1
                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected int mo24289a() {
                    return ArrayMap.this.f2089h;
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected Object mo24287a(int i, int i2) {
                    return ArrayMap.this.f2088g[(i << 1) + i2];
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected int mo24285a(Object obj) {
                    return ArrayMap.this.m24261a(obj);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: b */
                protected int mo24278b(Object obj) {
                    return ArrayMap.this.m24256b(obj);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: b */
                protected Map<K, V> mo24280b() {
                    return ArrayMap.this;
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected void mo24284a(K k, V v) {
                    ArrayMap.this.put(k, v);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected V mo24286a(int i, V v) {
                    return ArrayMap.this.mo11237a(i, (int) v);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: a */
                protected void mo24288a(int i) {
                    ArrayMap.this.mo11235d(i);
                }

                @Override // android.support.p025v4.p033f.MapCollections
                /* renamed from: c */
                protected void mo24276c() {
                    ArrayMap.this.clear();
                }
            };
        }
        return this.f2032a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m24262a(this.f2089h + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: a */
    public boolean m24328a(Collection<?> collection) {
        return MapCollections.m24275c(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m24327b().m24274d();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m24327b().m24273e();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m24327b().m24272f();
    }
}
