package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Queue;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class EvictingQueue<E> extends ForwardingQueue<E> implements Serializable {

    /* renamed from: a */
    public final Queue<E> f24939a;
    @VisibleForTesting

    /* renamed from: b */
    public final int f24940b;

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
    public boolean add(E e) {
        Preconditions.m19035a(e);
        if (this.f24940b == 0) {
            return true;
        }
        if (size() == this.f24940b) {
            this.f24939a.remove();
        }
        this.f24939a.add(e);
        return true;
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.f24940b) {
            return m18495a(collection);
        }
        clear();
        return Iterables.m18302a((Collection) this, Iterables.m18310a(collection, size - this.f24940b));
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Queue<E> q = mo16793q();
        Preconditions.m19035a(obj);
        return q.contains(obj);
    }

    @Override // com.google.common.collect.ForwardingQueue, java.util.Queue
    public boolean offer(E e) {
        return add(e);
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        Queue<E> q = mo16793q();
        Preconditions.m19035a(obj);
        return q.remove(obj);
    }

    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public Queue<E> mo16793q() {
        return this.f24939a;
    }
}
