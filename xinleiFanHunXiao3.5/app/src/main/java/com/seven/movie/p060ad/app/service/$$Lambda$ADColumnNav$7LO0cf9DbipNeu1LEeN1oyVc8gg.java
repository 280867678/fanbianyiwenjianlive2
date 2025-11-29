package com.seven.movie.p060ad.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.ad.app.service.-$$Lambda$ADColumnNav$7LO0cf9DbipNeu1LEeN1oyVc8gg  reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class $$Lambda$ADColumnNav$7LO0cf9DbipNeu1LEeN1oyVc8gg implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$ADColumnNav$7LO0cf9DbipNeu1LEeN1oyVc8gg INSTANCE = new $$Lambda$ADColumnNav$7LO0cf9DbipNeu1LEeN1oyVc8gg();

    private /* synthetic */ $$Lambda$ADColumnNav$7LO0cf9DbipNeu1LEeN1oyVc8gg() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
