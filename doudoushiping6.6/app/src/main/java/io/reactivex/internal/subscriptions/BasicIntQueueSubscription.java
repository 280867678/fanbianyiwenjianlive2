package io.reactivex.internal.subscriptions;

import io.reactivex.internal.p472a.AbstractC17828l;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class BasicIntQueueSubscription<T> extends AtomicInteger implements AbstractC17828l<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
