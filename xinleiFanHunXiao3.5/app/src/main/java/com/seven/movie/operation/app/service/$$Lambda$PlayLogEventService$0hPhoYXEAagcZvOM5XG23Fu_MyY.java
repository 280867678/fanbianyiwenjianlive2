package com.seven.movie.operation.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.operation.app.service.-$$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY INSTANCE = new $$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY();

    private /* synthetic */ $$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
