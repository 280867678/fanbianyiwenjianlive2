package io.reactivex.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class FutureDisposable extends AtomicReference<Future<?>> implements Disposable {

    /* renamed from: a */
    public final boolean f35557a;

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        Future<?> andSet = getAndSet(null);
        if (andSet != null) {
            andSet.cancel(this.f35557a);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        Future<?> future = get();
        return future == null || future.isDone();
    }
}
