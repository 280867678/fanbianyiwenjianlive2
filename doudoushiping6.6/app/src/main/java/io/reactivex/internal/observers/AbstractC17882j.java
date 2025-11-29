package io.reactivex.internal.observers;

/* renamed from: io.reactivex.internal.observers.j */
/* loaded from: classes.dex */
public interface AbstractC17882j<T> {
    void drain();

    void innerComplete(InnerQueuedObserver<T> innerQueuedObserver);

    void innerError(InnerQueuedObserver<T> innerQueuedObserver, Throwable th);

    void innerNext(InnerQueuedObserver<T> innerQueuedObserver, T t);
}
