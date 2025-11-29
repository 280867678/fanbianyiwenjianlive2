package com.one.tomato.utils;

import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.LifecycleTransformer;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p114io.reactivex.Observable;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.ObservableTransformer;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.schedulers.Schedulers;

public class RxUtils {
    public static <T> LifecycleTransformer<T> bindToLifecycler(RxAppCompatActivity rxAppCompatActivity) {
        return rxAppCompatActivity.bindToLifecycle();
    }

    public static <T> LifecycleTransformer<T> bindToLifecycler(RxFragment rxFragment) {
        return rxFragment.bindToLifecycle();
    }

    public static <T> LifecycleTransformer<T> bindToLifecycler(LifecycleProvider lifecycleProvider) {
        return lifecycleProvider.bindToLifecycle();
    }

    public static <T> ObservableTransformer<T, T> schedulersTransformer() {
        return new ObservableTransformer<T, T>() {
            /* class com.one.tomato.utils.RxUtils.C26621 */

            @Override // p114io.reactivex.ObservableTransformer
            public ObservableSource<T> apply(Observable<T> observable) {
                return observable.subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread());
            }
        };
    }
}
