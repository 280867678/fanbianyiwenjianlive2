package com.slzhibo.library.http;

import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.schedulers.Schedulers;

public class HttpRxObservable {
    public static Observable getObservable(Observable observable) {
        return observable.map(new ServerResultFunction()).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread());
    }

    public static Observable getObservable(Observable observable, LifecycleProvider lifecycleProvider) {
        if (lifecycleProvider != null) {
            return observable.map(new ServerResultFunction()).compose(lifecycleProvider.bindToLifecycle()).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread());
        }
        return getObservable(observable);
    }
}
