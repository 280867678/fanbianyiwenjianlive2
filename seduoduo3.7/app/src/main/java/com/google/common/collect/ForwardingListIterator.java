package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.ListIterator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingListIterator<E> extends ForwardingIterator<E> implements ListIterator<E> {
    @Override // java.util.ListIterator
    public void add(E e) {
        mo16793q().add(e);
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return mo16793q().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return mo16793q().nextIndex();
    }

    @Override // java.util.ListIterator
    public E previous() {
        return mo16793q().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return mo16793q().previousIndex();
    }

    @Override // com.google.common.collect.ForwardingIterator, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract ListIterator<E> mo16793q();

    @Override // java.util.ListIterator
    public void set(E e) {
        mo16793q().set(e);
    }
}
