package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Iterator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingCollection<E> extends ForwardingObject implements Collection<E> {
    /* renamed from: a */
    public boolean m18495a(Collection<? extends E> collection) {
        return Iterators.m18285a(this, collection.iterator());
    }

    public boolean add(E e) {
        return mo16793q().add(e);
    }

    public boolean addAll(Collection<? extends E> collection) {
        return mo16793q().addAll(collection);
    }

    /* renamed from: b */
    public boolean m18493b(Collection<?> collection) {
        return Collections2.m18673a((Collection<?>) this, collection);
    }

    /* renamed from: c */
    public boolean m18492c(Collection<?> collection) {
        return Iterators.m18268b((Iterator<?>) iterator(), collection);
    }

    public void clear() {
        mo16793q().clear();
    }

    public boolean contains(Object obj) {
        return mo16793q().contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return mo16793q().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return mo16793q().isEmpty();
    }

    public Iterator<E> iterator() {
        return mo16793q().iterator();
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Collection<E> mo16793q();

    /* renamed from: r */
    public Object[] m18491r() {
        return toArray(new Object[size()]);
    }

    public boolean remove(Object obj) {
        return mo16793q().remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        return mo16793q().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return mo16793q().retainAll(collection);
    }

    /* renamed from: s */
    public String m18490s() {
        return Collections2.m18671b(this);
    }

    @Override // java.util.Collection
    public int size() {
        return mo16793q().size();
    }

    public Object[] toArray() {
        return mo16793q().toArray();
    }

    /* renamed from: a */
    public <T> T[] m18494a(T[] tArr) {
        return (T[]) ObjectArrays.m17890a((Collection<?>) this, (Object[]) tArr);
    }

    public <T> T[] toArray(T[] tArr) {
        return (T[]) mo16793q().toArray(tArr);
    }
}
