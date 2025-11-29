package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {
    @Nullable

    /* renamed from: h */
    public MapCollections<K, V> f1522h;

    public ArrayMap() {
    }

    /* renamed from: a */
    public boolean m41486a(@NonNull Collection<?> collection) {
        return MapCollections.m41435c(this, collection);
    }

    /* renamed from: b */
    public final MapCollections<K, V> m41485b() {
        if (this.f1522h == null) {
            this.f1522h = new MapCollections<K, V>() { // from class: androidx.collection.ArrayMap.1
                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public Object mo41447a(int i, int i2) {
                    return ArrayMap.this.f1568f[(i << 1) + i2];
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: b */
                public int mo41438b(Object obj) {
                    return ArrayMap.this.m41423b(obj);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: c */
                public int mo41436c() {
                    return ArrayMap.this.f1569g;
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public int mo41445a(Object obj) {
                    return ArrayMap.this.m41428a(obj);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: b */
                public Map<K, V> mo41440b() {
                    return ArrayMap.this;
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public void mo41444a(K k, V v) {
                    ArrayMap.this.put(k, v);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public V mo41446a(int i, V v) {
                    return ArrayMap.this.mo32107a(i, (int) v);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public void mo41448a(int i) {
                    ArrayMap.this.mo32105d(i);
                }

                @Override // androidx.collection.MapCollections
                /* renamed from: a */
                public void mo41449a() {
                    ArrayMap.this.clear();
                }
            };
        }
        return this.f1522h;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return m41485b().m41434d();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return m41485b().m41433e();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m41424b(this.f1569g + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return m41485b().m41432f();
    }

    public ArrayMap(int i) {
        super(i);
    }

    public ArrayMap(SimpleArrayMap simpleArrayMap) {
        super(simpleArrayMap);
    }
}
