package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public final class RunnableDisposable extends ReferenceDisposable<Runnable> {
    public RunnableDisposable(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + mo123d() + ", " + get() + ")";
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo5637a(@NonNull Runnable runnable) {
        runnable.run();
    }
}
