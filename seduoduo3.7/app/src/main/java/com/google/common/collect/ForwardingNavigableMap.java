package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;

@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class ForwardingNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: Access modifiers changed from: protected */
    @Beta
    /* loaded from: classes2.dex */
    public class StandardDescendingMap extends Maps.DescendingMap<K, V> {
        public final /* synthetic */ ForwardingNavigableMap this$0;

        @Override // com.google.common.collect.Maps.DescendingMap
        /* renamed from: t */
        public Iterator<Map.Entry<K, V>> mo18012t() {
            return new Iterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.1

                /* renamed from: a */
                public Map.Entry<K, V> f24956a = null;

                /* renamed from: b */
                public Map.Entry<K, V> f24957b;

                {
                    this.f24957b = StandardDescendingMap.this.mo18011u().lastEntry();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f24957b != null;
                }

                @Override // java.util.Iterator
                public void remove() {
                    CollectPreconditions.m18681a(this.f24956a != null);
                    StandardDescendingMap.this.mo18011u().remove(this.f24956a.getKey());
                    this.f24956a = null;
                }

                @Override // java.util.Iterator
                public Map.Entry<K, V> next() {
                    if (hasNext()) {
                        try {
                            return this.f24957b;
                        } finally {
                            this.f24956a = this.f24957b;
                            this.f24957b = StandardDescendingMap.this.mo18011u().lowerEntry(this.f24957b.getKey());
                        }
                    } else {
                        throw new NoSuchElementException();
                    }
                }
            };
        }

        @Override // com.google.common.collect.Maps.DescendingMap
        /* renamed from: u */
        public NavigableMap<K, V> mo18011u() {
            return this.this$0;
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    protected class StandardNavigableKeySet extends Maps.NavigableKeySet<K, V> {
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K k) {
        return mo16793q().ceilingEntry(k);
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k) {
        return mo16793q().ceilingKey(k);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return mo16793q().descendingKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        return mo16793q().descendingMap();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        return mo16793q().firstEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K k) {
        return mo16793q().floorEntry(k);
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k) {
        return mo16793q().floorKey(k);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> headMap(K k, boolean z) {
        return mo16793q().headMap(k, z);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K k) {
        return mo16793q().higherEntry(k);
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k) {
        return mo16793q().higherKey(k);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        return mo16793q().lastEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K k) {
        return mo16793q().lowerEntry(k);
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k) {
        return mo16793q().lowerKey(k);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        return mo16793q().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollFirstEntry() {
        return mo16793q().pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollLastEntry() {
        return mo16793q().pollLastEntry();
    }

    @Override // com.google.common.collect.ForwardingSortedMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract NavigableMap<K, V> mo16793q();

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
        return mo16793q().subMap(k, z, k2, z2);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> tailMap(K k, boolean z) {
        return mo16793q().tailMap(k, z);
    }
}
