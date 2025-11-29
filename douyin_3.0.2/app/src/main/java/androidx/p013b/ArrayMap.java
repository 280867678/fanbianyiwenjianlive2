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
    MapCollections<K, V> f1771a;

    public ArrayMap() {
    }

    public ArrayMap(int i) {
        super(i);
    }

    public ArrayMap(SimpleArrayMap iVar) {
        super(iVar);
    }

    /* renamed from: b */
    private MapCollections<K, V> m37391b() {
        if (this.f1771a == null) {
            this.f1771a = new MapCollections<K, V>() { // from class: androidx.b.a.1
                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected int mo37305a() {
                    return ArrayMap.this.f1838h;
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected Object mo37303a(int i, int i2) {
                    return ArrayMap.this.f1837g[(i << 1) + i2];
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected int mo37301a(Object obj) {
                    return ArrayMap.this.m37283a(obj);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: b */
                protected int mo37294b(Object obj) {
                    return ArrayMap.this.m37278b(obj);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: b */
                protected Map<K, V> mo37296b() {
                    return ArrayMap.this;
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected void mo37300a(K k, V v) {
                    ArrayMap.this.put(k, v);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected V mo37302a(int i, V v) {
                    return ArrayMap.this.mo24223a(i, (int) v);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: a */
                protected void mo37304a(int i) {
                    ArrayMap.this.mo24221d(i);
                }

                @Override // androidx.p013b.MapCollections
                /* renamed from: c */
                protected void mo37292c() {
                    ArrayMap.this.clear();
                }
            };
        }
        return this.f1771a;
    }

    /* renamed from: a */
    public boolean m37392a(@NonNull Collection<?> collection) {
        return MapCollections.m37299a((Map) this, collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m37284a(this.f1838h + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: b */
    public boolean m37390b(@NonNull Collection<?> collection) {
        return MapCollections.m37293b(this, collection);
    }

    /* renamed from: c */
    public boolean m37389c(@NonNull Collection<?> collection) {
        return MapCollections.m37291c(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m37391b().m37290d();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m37391b().m37289e();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m37391b().m37288f();
    }
}
