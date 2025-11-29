package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public class FilteredKeyMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {

    /* renamed from: e */
    public final Multimap<K, V> f24947e;

    /* renamed from: f */
    public final Predicate<? super K> f24948f;

    /* loaded from: classes2.dex */
    static class AddRejectingList<K, V> extends ForwardingList<V> {

        /* renamed from: a */
        public final K f24949a;

        public AddRejectingList(K k) {
            this.f24949a = k;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(V v) {
            add(0, v);
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            addAll(0, collection);
            return true;
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public void add(int i, V v) {
            Preconditions.m19022b(i, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f24949a);
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public boolean addAll(int i, Collection<? extends V> collection) {
            Preconditions.m19035a(collection);
            Preconditions.m19022b(i, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f24949a);
        }

        @Override // com.google.common.collect.ForwardingList, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public List<V> mo16793q() {
            return Collections.emptyList();
        }
    }

    /* loaded from: classes2.dex */
    class Entries extends ForwardingCollection<Map.Entry<K, V>> {
        public Entries() {
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (!FilteredKeyMultimap.this.f24947e.containsKey(entry.getKey()) || !FilteredKeyMultimap.this.f24948f.apply((Object) entry.getKey())) {
                return false;
            }
            return FilteredKeyMultimap.this.f24947e.remove(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Collection<Map.Entry<K, V>> mo16793q() {
            return Collections2.m18675a((Collection) FilteredKeyMultimap.this.f24947e.entries(), (Predicate) FilteredKeyMultimap.this.mo18506j());
        }
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* renamed from: b */
    public Collection<V> mo17666b(Object obj) {
        return containsKey(obj) ? this.f24947e.mo17666b(obj) : m18507h();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: c */
    public Collection<Map.Entry<K, V>> mo17928c() {
        return new Entries();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        keySet().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        if (this.f24947e.containsKey(obj)) {
            return this.f24948f.apply(obj);
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: d */
    public Set<K> mo17927d() {
        return Sets.m17745a(this.f24947e.keySet(), this.f24948f);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: e */
    public Collection<V> mo17926e() {
        return new FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: f */
    public Iterator<Map.Entry<K, V>> mo17925f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection<V> get(K k) {
        if (this.f24948f.apply(k)) {
            return this.f24947e.get(k);
        }
        if (this.f24947e instanceof SetMultimap) {
            return new AddRejectingSet(k);
        }
        return new AddRejectingList(k);
    }

    /* renamed from: h */
    public Collection<V> m18507h() {
        if (this.f24947e instanceof SetMultimap) {
            return ImmutableSet.m18356q();
        }
        return ImmutableList.m18412o();
    }

    @Override // com.google.common.collect.FilteredMultimap
    /* renamed from: j */
    public Predicate<? super Map.Entry<K, V>> mo18506j() {
        return Maps.m18071a(this.f24948f);
    }

    /* renamed from: m */
    public Multimap<K, V> mo18505m() {
        return this.f24947e;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        int i = 0;
        for (Collection<V> collection : mo17630i().values()) {
            i += collection.size();
        }
        return i;
    }

    /* loaded from: classes2.dex */
    static class AddRejectingSet<K, V> extends ForwardingSet<V> {

        /* renamed from: a */
        public final K f24950a;

        public AddRejectingSet(K k) {
            this.f24950a = k;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(V v) {
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f24950a);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            Preconditions.m19035a(collection);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f24950a);
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Set<V> mo16793q() {
            return Collections.emptySet();
        }
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: b */
    public Map<K, Collection<V>> mo17632b() {
        return Maps.m18058a((Map) this.f24947e.mo17630i(), (Predicate) this.f24948f);
    }
}
