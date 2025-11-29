package com.seven.movie.commonsdk.utils;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs INSTANCE = new -$$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs();

    private /* synthetic */ -$$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
    }
}
