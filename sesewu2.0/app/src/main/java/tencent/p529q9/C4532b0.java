package tencent.p529q9;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: ImmutableList.java */
/* renamed from: tencent.q9.b0 */
/* loaded from: classes.dex */
public final class C4532b0<E> implements List<E>, RandomAccess {

    /* renamed from: a */
    public final List<E> f17902a;

    public C4532b0(List<E> list) {
        this.f17902a = Collections.unmodifiableList(list);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e) {
        return this.f17902a.add(e);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.f17902a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f17902a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f17902a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f17902a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f17902a.equals(obj);
    }

    @Override // java.util.List
    public E get(int i) {
        return this.f17902a.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f17902a.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f17902a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f17902a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f17902a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f17902a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return this.f17902a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.f17902a.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f17902a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f17902a.retainAll(collection);
    }

    @Override // java.util.List
    public E set(int i, E e) {
        return this.f17902a.set(i, e);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f17902a.size();
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return this.f17902a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f17902a.toArray();
    }

    @Override // java.util.List
    public void add(int i, E e) {
        this.f17902a.add(i, e);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        return this.f17902a.addAll(i, collection);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return this.f17902a.listIterator(i);
    }

    @Override // java.util.List
    public E remove(int i) {
        return this.f17902a.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f17902a.toArray(tArr);
    }
}
