package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingMultimap<K, V> extends ForwardingObject implements Multimap<K, V> {
    @Override // com.google.common.collect.Multimap
    /* renamed from: a */
    public boolean mo17667a(Object obj, Object obj2) {
        return mo16793q().mo17667a(obj, obj2);
    }

    /* renamed from: b */
    public Collection<V> mo17666b(Object obj) {
        return mo16793q().mo17666b(obj);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        mo16793q().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return mo16793q().containsKey(obj);
    }

    @Override // com.google.common.collect.Multimap
    public Collection<Map.Entry<K, V>> entries() {
        return mo16793q().entries();
    }

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object obj) {
        return obj == this || mo16793q().equals(obj);
    }

    public Collection<V> get(K k) {
        return mo16793q().get(k);
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return mo16793q().hashCode();
    }

    @Override // com.google.common.collect.Multimap
    /* renamed from: i */
    public Map<K, Collection<V>> mo17630i() {
        return mo16793q().mo17630i();
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return mo16793q().isEmpty();
    }

    @Override // com.google.common.collect.Multimap
    public Set<K> keySet() {
        return mo16793q().keySet();
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(K k, V v) {
        return mo16793q().put(k, v);
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Multimap<K, V> mo16793q();

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object obj, Object obj2) {
        return mo16793q().remove(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return mo16793q().size();
    }

    @Override // com.google.common.collect.Multimap
    public Collection<V> values() {
        return mo16793q().values();
    }
}
