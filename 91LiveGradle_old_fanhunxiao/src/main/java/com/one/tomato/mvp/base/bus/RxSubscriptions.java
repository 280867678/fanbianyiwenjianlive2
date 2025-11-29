package com.one.tomato.mvp.base.bus;

import p114io.reactivex.disposables.CompositeDisposable;
import p114io.reactivex.disposables.Disposable;

public class RxSubscriptions {
    private static CompositeDisposable mSubscriptions = new CompositeDisposable();

    public static void add(Disposable disposable) {
        if (disposable != null) {
            mSubscriptions.add(disposable);
        }
    }

    public static void remove(Disposable disposable) {
        if (disposable != null) {
            mSubscriptions.remove(disposable);
        }
    }
}
