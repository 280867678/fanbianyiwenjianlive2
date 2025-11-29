package io.reactivex.internal.observers;

import java.util.concurrent.atomic.AtomicInteger;
import io1.reactivex.p484b0.p487c.QueueDisposable;

/* loaded from: classes2.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements QueueDisposable<T> {
    public static final long serialVersionUID = -1001730202384742097L;

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
