package org.apache.mina.util;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;

/* loaded from: classes2.dex */
public class SynchronizedQueue<E> implements Serializable, Queue<E> {
    private static final long serialVersionUID = -1439242290701194806L;

    /* renamed from: q */
    private final Queue<E> f26410q;

    public SynchronizedQueue(Queue<E> queue) {
        this.f26410q = queue;
    }

    @Override // java.util.Queue, java.util.Collection
    public synchronized boolean add(E e) {
        return this.f26410q.add(e);
    }

    @Override // java.util.Queue
    public synchronized E element() {
        return this.f26410q.element();
    }

    @Override // java.util.Queue
    public synchronized boolean offer(E e) {
        return this.f26410q.offer(e);
    }

    @Override // java.util.Queue
    public synchronized E peek() {
        return this.f26410q.peek();
    }

    @Override // java.util.Queue
    public synchronized E poll() {
        return this.f26410q.poll();
    }

    @Override // java.util.Queue
    public synchronized E remove() {
        return this.f26410q.remove();
    }

    @Override // java.util.Collection
    public synchronized boolean addAll(Collection<? extends E> collection) {
        return this.f26410q.addAll(collection);
    }

    @Override // java.util.Collection
    public synchronized void clear() {
        this.f26410q.clear();
    }

    @Override // java.util.Collection
    public synchronized boolean contains(Object obj) {
        return this.f26410q.contains(obj);
    }

    @Override // java.util.Collection
    public synchronized boolean containsAll(Collection<?> collection) {
        return this.f26410q.containsAll(collection);
    }

    @Override // java.util.Collection
    public synchronized boolean isEmpty() {
        return this.f26410q.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public synchronized Iterator<E> iterator() {
        return this.f26410q.iterator();
    }

    @Override // java.util.Collection
    public synchronized boolean remove(Object obj) {
        return this.f26410q.remove(obj);
    }

    @Override // java.util.Collection
    public synchronized boolean removeAll(Collection<?> collection) {
        return this.f26410q.removeAll(collection);
    }

    @Override // java.util.Collection
    public synchronized boolean retainAll(Collection<?> collection) {
        return this.f26410q.retainAll(collection);
    }

    @Override // java.util.Collection
    public synchronized int size() {
        return this.f26410q.size();
    }

    @Override // java.util.Collection
    public synchronized Object[] toArray() {
        return this.f26410q.toArray();
    }

    @Override // java.util.Collection
    public synchronized <T> T[] toArray(T[] tArr) {
        return (T[]) this.f26410q.toArray(tArr);
    }

    @Override // java.util.Collection
    public synchronized boolean equals(Object obj) {
        return this.f26410q.equals(obj);
    }

    @Override // java.util.Collection
    public synchronized int hashCode() {
        return this.f26410q.hashCode();
    }

    public synchronized String toString() {
        return this.f26410q.toString();
    }
}
