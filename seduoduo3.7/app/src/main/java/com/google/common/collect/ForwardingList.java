package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
    public void add(int i, E e) {
        mo16793q().add(i, e);
    }

    public boolean addAll(int i, Collection<? extends E> collection) {
        return mo16793q().addAll(i, collection);
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || mo16793q().equals(obj);
    }

    @Override // java.util.List
    public E get(int i) {
        return mo16793q().get(i);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return mo16793q().hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return mo16793q().indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return mo16793q().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return mo16793q().listIterator();
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract List<E> mo16793q();

    @Override // java.util.List
    public E remove(int i) {
        return mo16793q().remove(i);
    }

    @Override // java.util.List
    public E set(int i, E e) {
        return mo16793q().set(i, e);
    }

    @Override // java.util.List
    public List<E> subList(int i, int i2) {
        return mo16793q().subList(i, i2);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i) {
        return mo16793q().listIterator(i);
    }
}
