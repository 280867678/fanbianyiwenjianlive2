package com.tomatolive.library.download;

import io.reactivex.observers.b;

/* loaded from: classes2.dex */
public abstract class FileDownLoadObserver<T> extends b<T> {
    @Override // io.reactivex.u
    public void onComplete() {
    }

    public abstract void onDownLoadFail(Throwable th);

    public abstract void onDownLoadSuccess(T t);

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        onDownLoadFail(th);
    }

    @Override // io.reactivex.u
    public void onNext(T t) {
        onDownLoadSuccess(t);
    }

    public abstract void onProgress(int i, long j);
}
