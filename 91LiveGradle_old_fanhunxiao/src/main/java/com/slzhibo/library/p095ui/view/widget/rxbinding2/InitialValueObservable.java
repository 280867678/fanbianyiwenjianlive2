package com.slzhibo.library.p095ui.view.widget.rxbinding2;

import p114io.reactivex.Observable;
import p114io.reactivex.Observer;

/* renamed from: com.slzhibo.library.ui.view.widget.rxbinding2.InitialValueObservable */
public abstract class InitialValueObservable<T> extends Observable<T> {
    /* access modifiers changed from: protected */
    public abstract T getInitialValue();

    /* access modifiers changed from: protected */
    public abstract void subscribeListener(Observer<? super T> observer);

    /* access modifiers changed from: protected */
    @Override // p114io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        subscribeListener(observer);
        observer.onNext(getInitialValue());
    }
}
