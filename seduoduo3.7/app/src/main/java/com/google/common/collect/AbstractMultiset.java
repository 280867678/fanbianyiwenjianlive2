package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractMultiset<E> extends AbstractCollection<E> implements Multiset<E> {

    /* renamed from: a */
    public transient Set<E> f24805a;

    /* renamed from: b */
    public transient Set<Multiset.Entry<E>> f24806b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class ElementSet extends Multisets.ElementSet<E> {
        public ElementSet() {
        }

        @Override // com.google.common.collect.Multisets.ElementSet
        /* renamed from: a */
        public Multiset<E> mo17713a() {
            return AbstractMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return AbstractMultiset.this.mo17608j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class EntrySet extends Multisets.EntrySet<E> {
        public EntrySet() {
        }

        @Override // com.google.common.collect.Multisets.EntrySet
        /* renamed from: a */
        public Multiset<E> mo17904a() {
            return AbstractMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Multiset.Entry<E>> iterator() {
            return AbstractMultiset.this.mo17607m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractMultiset.this.mo17609i();
        }
    }

    /* renamed from: a */
    public int mo17620a(E e, int i) {
        return Multisets.m17917a(this, e, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e) {
        mo17611c(e, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        return Multisets.m17915a((Multiset) this, (Collection) collection);
    }

    /* renamed from: b */
    public int mo17613b(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public int mo17611c(E e, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public boolean contains(Object obj) {
        return mo17621a(obj) > 0;
    }

    /* renamed from: e */
    public Set<E> mo17903e() {
        return new ElementSet();
    }

    @Override // com.google.common.collect.Multiset
    public Set<Multiset.Entry<E>> entrySet() {
        Set<Multiset.Entry<E>> set = this.f24806b;
        if (set != null) {
            return set;
        }
        Set<Multiset.Entry<E>> h = mo17902h();
        this.f24806b = h;
        return h;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final boolean equals(Object obj) {
        return Multisets.m17918a(this, obj);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: f */
    public Set<E> mo17521f() {
        Set<E> set = this.f24805a;
        if (set != null) {
            return set;
        }
        Set<E> e = mo17903e();
        this.f24805a = e;
        return e;
    }

    /* renamed from: h */
    public Set<Multiset.Entry<E>> mo17902h() {
        return new EntrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final int hashCode() {
        return entrySet().hashCode();
    }

    /* renamed from: i */
    public abstract int mo17609i();

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    /* renamed from: j */
    public abstract Iterator<E> mo17608j();

    /* renamed from: m */
    public abstract Iterator<Multiset.Entry<E>> mo17607m();

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public final boolean remove(Object obj) {
        return mo17613b(obj, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return Multisets.m17909b(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return Multisets.m17907c(this, collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    /* renamed from: a */
    public boolean mo17619a(E e, int i, int i2) {
        return Multisets.m17916a(this, e, i, i2);
    }
}
