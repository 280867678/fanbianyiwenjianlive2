package io1.reactivex;

import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.u */
/* loaded from: classes2.dex */
public interface SingleObserver<T> {
    void onError(Throwable th);

    void onSubscribe(Disposable bVar);

    void onSuccess(T t);
}
