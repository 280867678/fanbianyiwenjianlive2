package com.seven.movie.commonservice.common;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.commonservice.common.-$$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI  reason: invalid class name */
/* loaded from: classes10.dex */
public final /* synthetic */ class $$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI INSTANCE = new $$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI();

    private /* synthetic */ $$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe($$Lambda$HBizService$BCnQBBlEOm6A98uRnQgQ3IU8Pw.INSTANCE).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
