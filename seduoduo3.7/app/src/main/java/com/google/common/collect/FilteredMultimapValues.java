package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public final class FilteredMultimapValues<K, V> extends AbstractCollection<V> {

    /* renamed from: a */
    public final FilteredMultimap<K, V> f24951a;

    public FilteredMultimapValues(FilteredMultimap<K, V> filteredMultimap) {
        Preconditions.m19035a(filteredMultimap);
        this.f24951a = filteredMultimap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f24951a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f24951a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return Maps.m18031c(this.f24951a.entries().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        Predicate<? super Map.Entry<K, V>> j = this.f24951a.mo18506j();
        Iterator<Map.Entry<K, V>> it = this.f24951a.mo18505m().entries().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (j.apply(next) && Objects.m19052a(next.getValue(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return Iterables.m18291d(this.f24951a.mo18505m().entries(), Predicates.m19009a(this.f24951a.mo18506j(), Maps.m18042b(Predicates.m19005a((Collection) collection))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return Iterables.m18291d(this.f24951a.mo18505m().entries(), Predicates.m19009a(this.f24951a.mo18506j(), Maps.m18042b(Predicates.m19011a(Predicates.m19005a((Collection) collection)))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f24951a.size();
    }
}
