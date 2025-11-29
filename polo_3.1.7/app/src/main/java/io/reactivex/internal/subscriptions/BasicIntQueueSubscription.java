package io.reactivex.internal.subscriptions;

import f.a.b0.c.h;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public abstract class BasicIntQueueSubscription<T> extends AtomicInteger implements h<T> {
    public static final long serialVersionUID = -6671519529404341862L;

    @Override // f.a.b0.c.k
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
