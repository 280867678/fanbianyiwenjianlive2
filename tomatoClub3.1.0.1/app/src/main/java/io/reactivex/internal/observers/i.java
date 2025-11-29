package io.reactivex.internal.observers;

/* compiled from: InnerQueuedObserverSupport.java */
/* loaded from: classes2.dex */
public interface i<T> {
    void drain();

    void innerComplete(InnerQueuedObserver<T> innerQueuedObserver);

    void innerError(InnerQueuedObserver<T> innerQueuedObserver, Throwable th);

    void innerNext(InnerQueuedObserver<T> innerQueuedObserver, T t);
}
