package io.reactivex.internal.queue;

import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17830n;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MpscLinkedQueue<T> implements AbstractC17830n<T> {

    /* renamed from: a */
    private final AtomicReference<LinkedQueueNode<T>> f58783a = new AtomicReference<>();

    /* renamed from: b */
    private final AtomicReference<LinkedQueueNode<T>> f58784b = new AtomicReference<>();

    public MpscLinkedQueue() {
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>();
        m16663b(linkedQueueNode);
        m16665a(linkedQueueNode);
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(T t) {
        if (t != null) {
            LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>(t);
            m16665a(linkedQueueNode).soNext(linkedQueueNode);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17830n, io.reactivex.internal.p472a.AbstractC17831o
    @AbstractC17759f
    public T poll() {
        LinkedQueueNode<T> lvNext;
        LinkedQueueNode<T> c = m16662c();
        LinkedQueueNode<T> lvNext2 = c.lvNext();
        if (lvNext2 != null) {
            T andNullValue = lvNext2.getAndNullValue();
            m16663b(lvNext2);
            return andNullValue;
        } else if (c == m16666a()) {
            return null;
        } else {
            do {
                lvNext = c.lvNext();
            } while (lvNext == null);
            T andNullValue2 = lvNext.getAndNullValue();
            m16663b(lvNext);
            return andNullValue2;
        }
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(T t, T t2) {
        offer(t);
        offer(t2);
        return true;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    /* renamed from: a */
    LinkedQueueNode<T> m16666a() {
        return this.f58783a.get();
    }

    /* renamed from: a */
    LinkedQueueNode<T> m16665a(LinkedQueueNode<T> linkedQueueNode) {
        return this.f58783a.getAndSet(linkedQueueNode);
    }

    /* renamed from: b */
    LinkedQueueNode<T> m16664b() {
        return this.f58784b.get();
    }

    /* renamed from: c */
    LinkedQueueNode<T> m16662c() {
        return this.f58784b.get();
    }

    /* renamed from: b */
    void m16663b(LinkedQueueNode<T> linkedQueueNode) {
        this.f58784b.lazySet(linkedQueueNode);
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return m16664b() == m16666a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
        private static final long serialVersionUID = 2404266111789071508L;
        private E value;

        LinkedQueueNode() {
        }

        LinkedQueueNode(E e) {
            spValue(e);
        }

        public E getAndNullValue() {
            E lpValue = lpValue();
            spValue(null);
            return lpValue;
        }

        public E lpValue() {
            return this.value;
        }

        public void spValue(E e) {
            this.value = e;
        }

        public void soNext(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }

        public LinkedQueueNode<E> lvNext() {
            return get();
        }
    }
}
