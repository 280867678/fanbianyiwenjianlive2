package io1.reactivex;

import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.j */
/* loaded from: classes2.dex */
public interface MaybeObserver<T> {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(Disposable bVar);
}
