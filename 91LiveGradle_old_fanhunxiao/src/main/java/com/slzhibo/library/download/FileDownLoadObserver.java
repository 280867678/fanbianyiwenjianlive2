package com.slzhibo.library.download;

import p114io.reactivex.observers.DefaultObserver;

public abstract class FileDownLoadObserver<T> extends DefaultObserver<T> {
    @Override // p114io.reactivex.Observer
    public void onComplete() {
    }

    public abstract void onDownLoadFail(Throwable th);

    public abstract void onDownLoadSuccess(T t);

    @Override // p114io.reactivex.Observer
    public void onNext(T t) {
        onDownLoadSuccess(t);
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        onDownLoadFail(th);
    }
}
