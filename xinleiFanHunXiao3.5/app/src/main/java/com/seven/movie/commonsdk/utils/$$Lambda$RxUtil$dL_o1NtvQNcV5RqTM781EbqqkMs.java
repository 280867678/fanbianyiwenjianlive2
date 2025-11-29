package com.seven.movie.commonsdk.utils;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
/* renamed from: com.seven.movie.commonsdk.utils.-$$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs  reason: invalid class name */
/* loaded from: classes10.dex */
public final /* synthetic */ class $$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs INSTANCE = new $$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs();

    private /* synthetic */ $$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).observeOn(Schedulers.m107io());
        return observeOn;
    }
}
