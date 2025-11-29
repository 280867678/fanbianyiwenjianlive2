package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingMap<K, V> extends ForwardingObject implements Map<K, V> {

    @Beta
    /* loaded from: classes2.dex */
    protected abstract class StandardEntrySet extends Maps.EntrySet<K, V> {
        public final /* synthetic */ ForwardingMap this$0;

        @Override // com.google.common.collect.Maps.EntrySet
        /* renamed from: a */
        public Map<K, V> mo17548a() {
            return this.this$0;
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    protected class StandardKeySet extends Maps.KeySet<K, V> {
    }

    @Beta
    /* loaded from: classes2.dex */
    protected class StandardValues extends Maps.Values<K, V> {
    }

    public void clear() {
        mo16793q().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return mo16793q().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return mo16793q().containsValue(obj);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return mo16793q().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return obj == this || mo16793q().equals(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return mo16793q().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return mo16793q().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return mo16793q().isEmpty();
    }

    public Set<K> keySet() {
        return mo16793q().keySet();
    }

    public V put(K k, V v) {
        return mo16793q().put(k, v);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        mo16793q().putAll(map);
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Map<K, V> mo16793q();

    /* renamed from: r */
    public String m18489r() {
        return Maps.m18060a(this);
    }

    public V remove(Object obj) {
        return mo16793q().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return mo16793q().size();
    }

    public Collection<V> values() {
        return mo16793q().values();
    }
}
