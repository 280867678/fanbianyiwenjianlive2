package com.tomatolive.library.utils.live;

import io.reactivex.disposables.b;
import io.reactivex.u;

/* loaded from: classes2.dex */
public abstract class SimpleRxObserver<T> implements u<T> {
    public abstract void accept(T t);

    @Override // io.reactivex.u
    public void onComplete() {
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        th.printStackTrace();
    }

    @Override // io.reactivex.u
    public void onNext(T t) {
        accept(t);
    }

    @Override // io.reactivex.u
    public void onSubscribe(b bVar) {
    }
}
