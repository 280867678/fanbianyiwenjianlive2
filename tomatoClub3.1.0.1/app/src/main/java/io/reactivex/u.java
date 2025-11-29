package io.reactivex;

import io.reactivex.disposables.b;

/* compiled from: Observer.java */
/* loaded from: classes2.dex */
public interface u<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(b bVar);
}
