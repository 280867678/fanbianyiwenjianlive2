package io.reactivex.internal.observers;

import f.a.b0.c.f;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements f<T> {
    public static final long serialVersionUID = -1001730202384742097L;

    @Override // f.a.b0.c.k
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
