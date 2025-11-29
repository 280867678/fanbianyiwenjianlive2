package com.google.common.collect;

import java.util.ListIterator;

/* loaded from: classes6.dex */
public abstract class ForwardingListIterator<E> extends ForwardingIterator<E> implements ListIterator<E> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingIterator, com.google.common.collect.ForwardingObject
    /* renamed from: delegate */
    public abstract ListIterator<E> mo1315delegate();

    protected ForwardingListIterator() {
    }

    @Override // java.util.ListIterator
    public void add(E e) {
        mo1315delegate().add(e);
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return mo1315delegate().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return mo1315delegate().nextIndex();
    }

    @Override // java.util.ListIterator
    public E previous() {
        return mo1315delegate().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return mo1315delegate().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(E e) {
        mo1315delegate().set(e);
    }
}
