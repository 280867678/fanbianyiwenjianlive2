package p114io.reactivex.internal.observers;

import p114io.reactivex.internal.fuseable.QueueDisposable;

/* renamed from: io.reactivex.internal.observers.BasicQueueDisposable */
public abstract class BasicQueueDisposable<T> implements QueueDisposable<T> {
    @Override // p114io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
