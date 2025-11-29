package com.google.common.graph;

import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class MapIteratorCache<K, V> {

    /* renamed from: a */
    public final Map<K, V> f25789a;

    /* renamed from: b */
    public transient Map.Entry<K, V> f25790b;

    /* renamed from: b */
    public V mo17436b(Object obj) {
        V c = mo17435c(obj);
        return c != null ? c : m17439d(obj);
    }

    /* renamed from: c */
    public V mo17435c(Object obj) {
        Map.Entry<K, V> entry = this.f25790b;
        if (entry == null || entry.getKey() != obj) {
            return null;
        }
        return entry.getValue();
    }

    /* renamed from: d */
    public final V m17439d(Object obj) {
        return this.f25789a.get(obj);
    }

    /* renamed from: a */
    public final boolean m17440a(Object obj) {
        return mo17435c(obj) != null || this.f25789a.containsKey(obj);
    }

    /* renamed from: a */
    public final Set<K> m17443a() {
        return new AbstractSet<K>() { // from class: com.google.common.graph.MapIteratorCache.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return MapIteratorCache.this.m17440a(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return MapIteratorCache.this.f25789a.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<K> iterator() {
                final Iterator<Map.Entry<K, V>> it = MapIteratorCache.this.f25789a.entrySet().iterator();
                return new UnmodifiableIterator<K>() { // from class: com.google.common.graph.MapIteratorCache.1.1
                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return it.hasNext();
                    }

                    @Override // java.util.Iterator
                    public K next() {
                        Map.Entry entry = (Map.Entry) it.next();
                        MapIteratorCache.this.f25790b = entry;
                        return (K) entry.getKey();
                    }
                };
            }
        };
    }
}
