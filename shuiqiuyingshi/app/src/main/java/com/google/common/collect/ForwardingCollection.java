package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Collection;
import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
public abstract class ForwardingCollection<E> extends ForwardingObject implements Collection<E> {
    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: delegate */
    public abstract Collection<E> mo1315delegate();

    public Iterator<E> iterator() {
        return mo1315delegate().iterator();
    }

    @Override // java.util.Collection
    public int size() {
        return mo1315delegate().size();
    }

    public boolean removeAll(Collection<?> collection) {
        return mo1315delegate().removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return mo1315delegate().isEmpty();
    }

    public boolean contains(Object obj) {
        return mo1315delegate().contains(obj);
    }

    public boolean add(E e) {
        return mo1315delegate().add(e);
    }

    public boolean remove(Object obj) {
        return mo1315delegate().remove(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return mo1315delegate().containsAll(collection);
    }

    public boolean addAll(Collection<? extends E> collection) {
        return mo1315delegate().addAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return mo1315delegate().retainAll(collection);
    }

    public void clear() {
        mo1315delegate().clear();
    }

    public Object[] toArray() {
        return mo1315delegate().toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        return (T[]) mo1315delegate().toArray(tArr);
    }

    protected boolean standardContains(@NullableDecl Object obj) {
        return Iterators.contains(iterator(), obj);
    }

    public boolean standardContainsAll(Collection<?> collection) {
        return Collections2.containsAllImpl(this, collection);
    }

    public boolean standardAddAll(Collection<? extends E> collection) {
        return Iterators.addAll(this, collection.iterator());
    }

    protected boolean standardRemove(@NullableDecl Object obj) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (Objects.equal(it.next(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    protected boolean standardRemoveAll(Collection<?> collection) {
        return Iterators.removeAll(iterator(), collection);
    }

    public boolean standardRetainAll(Collection<?> collection) {
        return Iterators.retainAll(iterator(), collection);
    }

    protected void standardClear() {
        Iterators.clear(iterator());
    }

    protected boolean standardIsEmpty() {
        return !iterator().hasNext();
    }

    public String standardToString() {
        return Collections2.toStringImpl(this);
    }

    public Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    public <T> T[] standardToArray(T[] tArr) {
        return (T[]) ObjectArrays.toArrayImpl(this, tArr);
    }
}
