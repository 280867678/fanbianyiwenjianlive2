package io.reactivex;

import io.reactivex.disposables.b;

/* compiled from: SingleObserver.java */
/* loaded from: classes2.dex */
public interface x<T> {
    void onError(Throwable th);

    void onSubscribe(b bVar);

    void onSuccess(T t);
}
