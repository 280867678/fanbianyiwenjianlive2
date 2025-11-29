package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Queue;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingQueue<E> extends ForwardingCollection<E> implements Queue<E> {
    @Override // java.util.Queue
    public E element() {
        return mo16793q().element();
    }

    public boolean offer(E e) {
        return mo16793q().offer(e);
    }

    @Override // java.util.Queue
    public E peek() {
        return mo16793q().peek();
    }

    @Override // java.util.Queue
    public E poll() {
        return mo16793q().poll();
    }

    @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Queue<E> mo16793q();

    @Override // java.util.Queue
    public E remove() {
        return mo16793q().remove();
    }
}
