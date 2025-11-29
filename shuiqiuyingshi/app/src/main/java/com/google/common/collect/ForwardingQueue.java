package com.google.common.collect;

import java.util.NoSuchElementException;
import java.util.Queue;

/* loaded from: classes6.dex */
public abstract class ForwardingQueue<E> extends ForwardingCollection<E> implements Queue<E> {
    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: delegate */
    public abstract Queue<E> mo1315delegate();

    public boolean offer(E e) {
        return mo1315delegate().offer(e);
    }

    @Override // java.util.Queue
    public E poll() {
        return mo1315delegate().poll();
    }

    @Override // java.util.Queue
    public E remove() {
        return mo1315delegate().remove();
    }

    @Override // java.util.Queue
    public E peek() {
        return mo1315delegate().peek();
    }

    @Override // java.util.Queue
    public E element() {
        return mo1315delegate().element();
    }

    protected boolean standardOffer(E e) {
        try {
            return add(e);
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    protected E standardPeek() {
        try {
            return element();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    protected E standardPoll() {
        try {
            return remove();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }
}
