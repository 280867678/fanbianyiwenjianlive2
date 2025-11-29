package com.tomatolive.library.download;

import io.reactivex.observers.AbstractC18549a;

/* loaded from: classes5.dex */
public abstract class FileDownLoadObserver<T> extends AbstractC18549a<T> {
    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
    }

    public abstract void onDownLoadFail(Throwable th);

    public abstract void onDownLoadSuccess(T t);

    public abstract void onProgress(int i, long j);

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        onDownLoadSuccess(t);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        onDownLoadFail(th);
    }
}
