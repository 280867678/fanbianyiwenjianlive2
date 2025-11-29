package io.reactivex.internal.subscribers;

/* renamed from: io.reactivex.internal.subscribers.g */
/* loaded from: classes.dex */
public interface AbstractC18512g<T> {
    void drain();

    void innerComplete(InnerQueuedSubscriber<T> innerQueuedSubscriber);

    void innerError(InnerQueuedSubscriber<T> innerQueuedSubscriber, Throwable th);

    void innerNext(InnerQueuedSubscriber<T> innerQueuedSubscriber, T t);
}
