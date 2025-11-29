package androidx.p013b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: androidx.b.a */
/* loaded from: classes.dex */
public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {
    @Nullable

    /* renamed from: a */
    MapCollections<K, V> f1763a;

    public ArrayMap() {
    }

    public ArrayMap(int i) {
        super(i);
    }

    public ArrayMap(SimpleArrayMap iVar) {
        super(iVar);
    }

    /* renamed from: b */
    private MapCollections<K, V> m42313b() {
        if (this.f1763a == null) {
            this.f1763a = new MapCollections<K, V>() { // from class: androidx.b.a.1
                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected int mo42227a() {
                    return ArrayMap.this.f1830h;
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected Object mo42225a(int i, int i2) {
                    return ArrayMap.this.f1829g[(i << 1) + i2];
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected int mo42223a(Object obj) {
                    return ArrayMap.this.m42205a(obj);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: b */
                protected int mo42216b(Object obj) {
                    return ArrayMap.this.m42200b(obj);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: b */
                protected Map<K, V> mo42218b() {
                    return ArrayMap.this;
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected void mo42222a(K k, V v) {
                    ArrayMap.this.put(k, v);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected V mo42224a(int i, V v) {
                    return ArrayMap.this.mo27356a(i, (int) v);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected void mo42226a(int i) {
                    ArrayMap.this.mo27354d(i);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: c */
                protected void mo42214c() {
                    ArrayMap.this.clear();
                }
            };
        }
        return this.f1763a;
    }

    /* renamed from: a */
    public boolean m42314a(@NonNull Collection<?> collection) {
        return MapCollections.m42221a((Map) this, collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m42206a(this.f1830h + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: b */
    public boolean m42312b(@NonNull Collection<?> collection) {
        return MapCollections.m42215b(this, collection);
    }

    /* renamed from: c */
    public boolean m42311c(@NonNull Collection<?> collection) {
        return MapCollections.m42213c(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m42313b().m42212d();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m42313b().m42211e();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m42313b().m42210f();
    }
}
