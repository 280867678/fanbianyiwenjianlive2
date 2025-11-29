package com.seven.movie.operation.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.operation.app.service.-$$Lambda$SecondEventService$f5GPiINtCtqp6FJIMMEgDa3EDDI  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$SecondEventService$f5GPiINtCtqp6FJIMMEgDa3EDDI implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$SecondEventService$f5GPiINtCtqp6FJIMMEgDa3EDDI INSTANCE = new $$Lambda$SecondEventService$f5GPiINtCtqp6FJIMMEgDa3EDDI();

    private /* synthetic */ $$Lambda$SecondEventService$f5GPiINtCtqp6FJIMMEgDa3EDDI() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
