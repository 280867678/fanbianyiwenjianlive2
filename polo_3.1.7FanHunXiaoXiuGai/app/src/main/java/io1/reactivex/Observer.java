package io1.reactivex;

import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.r */
/* loaded from: classes2.dex */
public interface Observer<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(Disposable bVar);
}
