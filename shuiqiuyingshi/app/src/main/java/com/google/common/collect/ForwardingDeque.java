package com.google.common.collect;

import java.util.Deque;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class ForwardingDeque<E> extends ForwardingQueue<E> implements Deque<E> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: delegate */
    public abstract Deque<E> mo1315delegate();

    @Override // java.util.Deque
    public void addFirst(E e) {
        mo1315delegate().addFirst(e);
    }

    @Override // java.util.Deque
    public void addLast(E e) {
        mo1315delegate().addLast(e);
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return mo1315delegate().descendingIterator();
    }

    @Override // java.util.Deque
    public E getFirst() {
        return mo1315delegate().getFirst();
    }

    @Override // java.util.Deque
    public E getLast() {
        return mo1315delegate().getLast();
    }

    @Override // java.util.Deque
    public boolean offerFirst(E e) {
        return mo1315delegate().offerFirst(e);
    }

    @Override // java.util.Deque
    public boolean offerLast(E e) {
        return mo1315delegate().offerLast(e);
    }

    @Override // java.util.Deque
    public E peekFirst() {
        return mo1315delegate().peekFirst();
    }

    @Override // java.util.Deque
    public E peekLast() {
        return mo1315delegate().peekLast();
    }

    @Override // java.util.Deque
    public E pollFirst() {
        return mo1315delegate().pollFirst();
    }

    @Override // java.util.Deque
    public E pollLast() {
        return mo1315delegate().pollLast();
    }

    @Override // java.util.Deque
    public E pop() {
        return mo1315delegate().pop();
    }

    @Override // java.util.Deque
    public void push(E e) {
        mo1315delegate().push(e);
    }

    @Override // java.util.Deque
    public E removeFirst() {
        return mo1315delegate().removeFirst();
    }

    @Override // java.util.Deque
    public E removeLast() {
        return mo1315delegate().removeLast();
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        return mo1315delegate().removeFirstOccurrence(obj);
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        return mo1315delegate().removeLastOccurrence(obj);
    }
}
