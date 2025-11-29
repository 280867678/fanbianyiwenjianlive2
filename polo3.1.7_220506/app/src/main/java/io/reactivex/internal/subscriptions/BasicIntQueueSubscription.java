package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import io1.reactivex.p484b0.p487c.QueueSubscription;

/* loaded from: classes2.dex */
public abstract class BasicIntQueueSubscription<T> extends AtomicInteger implements QueueSubscription<T> {
    public static final long serialVersionUID = -6671519529404341862L;

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
