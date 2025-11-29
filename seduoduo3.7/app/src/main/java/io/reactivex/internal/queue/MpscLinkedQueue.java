package io.reactivex.internal.queue;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MpscLinkedQueue<T> implements SimplePlainQueue<T> {

    /* renamed from: a */
    public final AtomicReference<LinkedQueueNode<T>> f39587a = new AtomicReference<>();

    /* renamed from: b */
    public final AtomicReference<LinkedQueueNode<T>> f39588b = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {

        /* renamed from: a */
        public E f39589a;

        public LinkedQueueNode() {
        }

        /* renamed from: a */
        public void m4815a(E e) {
            this.f39589a = e;
        }

        /* renamed from: b */
        public E m4814b() {
            E c = m4813c();
            m4815a((LinkedQueueNode<E>) null);
            return c;
        }

        /* renamed from: c */
        public E m4813c() {
            return this.f39589a;
        }

        /* renamed from: d */
        public LinkedQueueNode<E> m4812d() {
            return get();
        }

        public LinkedQueueNode(E e) {
            m4815a((LinkedQueueNode<E>) e);
        }

        /* renamed from: a */
        public void m4816a(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }
    }

    public MpscLinkedQueue() {
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>();
        m4820a(linkedQueueNode);
        m4818b(linkedQueueNode);
    }

    /* renamed from: a */
    public LinkedQueueNode<T> m4821a() {
        return this.f39588b.get();
    }

    /* renamed from: b */
    public LinkedQueueNode<T> m4818b(LinkedQueueNode<T> linkedQueueNode) {
        return this.f39587a.getAndSet(linkedQueueNode);
    }

    /* renamed from: c */
    public LinkedQueueNode<T> m4817c() {
        return this.f39587a.get();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return m4819b() == m4817c();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T t) {
        if (t != null) {
            LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>(t);
            m4818b(linkedQueueNode).m4816a(linkedQueueNode);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public T poll() {
        LinkedQueueNode<T> d;
        LinkedQueueNode<T> a = m4821a();
        LinkedQueueNode<T> d2 = a.m4812d();
        if (d2 != null) {
            T b = d2.m4814b();
            m4820a(d2);
            return b;
        } else if (a == m4817c()) {
            return null;
        } else {
            do {
                d = a.m4812d();
            } while (d == null);
            T b2 = d.m4814b();
            m4820a(d);
            return b2;
        }
    }

    /* renamed from: a */
    public void m4820a(LinkedQueueNode<T> linkedQueueNode) {
        this.f39588b.lazySet(linkedQueueNode);
    }

    /* renamed from: b */
    public LinkedQueueNode<T> m4819b() {
        return this.f39588b.get();
    }
}
