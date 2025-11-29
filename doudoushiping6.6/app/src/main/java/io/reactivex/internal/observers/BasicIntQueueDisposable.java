package io.reactivex.internal.observers;

import io.reactivex.internal.p472a.AbstractC17826j;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements AbstractC17826j<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
