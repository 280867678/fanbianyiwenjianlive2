package io.reactivex;

import io.reactivex.disposables.b;

/* compiled from: MaybeObserver.java */
/* loaded from: classes2.dex */
public interface j<T> {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(b bVar);

    void onSuccess(T t);
}
