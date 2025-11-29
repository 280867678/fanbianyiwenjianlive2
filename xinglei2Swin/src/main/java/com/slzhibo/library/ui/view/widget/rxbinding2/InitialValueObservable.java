package com.slzhibo.library.ui.view.widget.rxbinding2;

import io.reactivex.Observable;
import io.reactivex.Observer;

public abstract class InitialValueObservable<T> extends Observable<T> {

    private final class Skipped extends Observable<T> {
        Skipped() {
        }

        protected void subscribeActual(Observer<? super T> observer) {
            InitialValueObservable.this.subscribeListener(observer);
        }
    }

    protected abstract T getInitialValue();

    protected abstract void subscribeListener(Observer<? super T> observer);

    protected final void subscribeActual(Observer<? super T> observer) {
        subscribeListener(observer);
        observer.onNext(getInitialValue());
    }

    public final Observable<T> skipInitialValue() {
        return new Skipped();
    }
}
