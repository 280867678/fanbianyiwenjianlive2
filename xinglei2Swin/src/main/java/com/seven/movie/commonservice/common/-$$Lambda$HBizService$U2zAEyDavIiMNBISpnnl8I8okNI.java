package com.seven.movie.commonservice.common;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI INSTANCE = new -$$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI();

    private /* synthetic */ -$$Lambda$HBizService$U2zAEyDavIiMNBISpnnl8I8okNI() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(-$$Lambda$HBizService$BCnQBBlEOm6A98u-RnQgQ3IU8Pw.INSTANCE).observeOn(AndroidSchedulers.mainThread());
    }
}
