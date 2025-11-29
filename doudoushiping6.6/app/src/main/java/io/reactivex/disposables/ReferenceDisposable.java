package io.reactivex.disposables;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
abstract class ReferenceDisposable<T> extends AtomicReference<T> implements AbstractC17789b {
    private static final long serialVersionUID = 6537757548749041217L;

    protected abstract void onDisposed(@AbstractC17758e T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReferenceDisposable(T t) {
        super(C17871a.m16931a((Object) t, "value is null"));
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        T andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            onDisposed(andSet);
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return get() == null;
    }
}
