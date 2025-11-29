package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class VolatileSizeArrayList<T> extends AtomicInteger implements List<T>, RandomAccess {

    /* renamed from: a */
    public final ArrayList<T> f39838a = new ArrayList<>();

    @Override // java.util.List, java.util.Collection
    public boolean add(T t) {
        boolean add = this.f39838a.add(t);
        lazySet(this.f39838a.size());
        return add;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        boolean addAll = this.f39838a.addAll(collection);
        lazySet(this.f39838a.size());
        return addAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f39838a.clear();
        lazySet(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f39838a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f39838a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        if (obj instanceof VolatileSizeArrayList) {
            return this.f39838a.equals(((VolatileSizeArrayList) obj).f39838a);
        }
        return this.f39838a.equals(obj);
    }

    @Override // java.util.List
    public T get(int i) {
        return this.f39838a.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f39838a.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f39838a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return this.f39838a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f39838a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return this.f39838a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        boolean remove = this.f39838a.remove(obj);
        lazySet(this.f39838a.size());
        return remove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean removeAll = this.f39838a.removeAll(collection);
        lazySet(this.f39838a.size());
        return removeAll;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean retainAll = this.f39838a.retainAll(collection);
        lazySet(this.f39838a.size());
        return retainAll;
    }

    @Override // java.util.List
    public T set(int i, T t) {
        return this.f39838a.set(i, t);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return get();
    }

    @Override // java.util.List
    public List<T> subList(int i, int i2) {
        return this.f39838a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f39838a.toArray();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public String toString() {
        return this.f39838a.toString();
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int i) {
        return this.f39838a.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        return (E[]) this.f39838a.toArray(eArr);
    }

    @Override // java.util.List
    public void add(int i, T t) {
        this.f39838a.add(i, t);
        lazySet(this.f39838a.size());
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends T> collection) {
        boolean addAll = this.f39838a.addAll(i, collection);
        lazySet(this.f39838a.size());
        return addAll;
    }

    @Override // java.util.List
    public T remove(int i) {
        T remove = this.f39838a.remove(i);
        lazySet(this.f39838a.size());
        return remove;
    }
}
