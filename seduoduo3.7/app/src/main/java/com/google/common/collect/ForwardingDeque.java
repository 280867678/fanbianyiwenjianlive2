package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Deque;
import java.util.Iterator;

@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class ForwardingDeque<E> extends ForwardingQueue<E> implements Deque<E> {
    @Override // java.util.Deque
    public void addFirst(E e) {
        mo16793q().addFirst(e);
    }

    @Override // java.util.Deque
    public void addLast(E e) {
        mo16793q().addLast(e);
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return mo16793q().descendingIterator();
    }

    @Override // java.util.Deque
    public E getFirst() {
        return mo16793q().getFirst();
    }

    @Override // java.util.Deque
    public E getLast() {
        return mo16793q().getLast();
    }

    @Override // java.util.Deque
    public boolean offerFirst(E e) {
        return mo16793q().offerFirst(e);
    }

    @Override // java.util.Deque
    public boolean offerLast(E e) {
        return mo16793q().offerLast(e);
    }

    @Override // java.util.Deque
    public E peekFirst() {
        return mo16793q().peekFirst();
    }

    @Override // java.util.Deque
    public E peekLast() {
        return mo16793q().peekLast();
    }

    @Override // java.util.Deque
    public E pollFirst() {
        return mo16793q().pollFirst();
    }

    @Override // java.util.Deque
    public E pollLast() {
        return mo16793q().pollLast();
    }

    @Override // java.util.Deque
    public E pop() {
        return mo16793q().pop();
    }

    @Override // java.util.Deque
    public void push(E e) {
        mo16793q().push(e);
    }

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Deque<E> mo16793q();

    @Override // java.util.Deque
    public E removeFirst() {
        return mo16793q().removeFirst();
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        return mo16793q().removeFirstOccurrence(obj);
    }

    @Override // java.util.Deque
    public E removeLast() {
        return mo16793q().removeLast();
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        return mo16793q().removeLastOccurrence(obj);
    }
}
