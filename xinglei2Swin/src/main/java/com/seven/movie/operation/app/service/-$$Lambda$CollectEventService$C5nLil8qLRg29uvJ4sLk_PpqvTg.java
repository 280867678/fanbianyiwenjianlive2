package com.seven.movie.operation.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CollectEventService$C5nLil8qLRg29uvJ4sLk_PpqvTg implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$CollectEventService$C5nLil8qLRg29uvJ4sLk_PpqvTg INSTANCE = new -$$Lambda$CollectEventService$C5nLil8qLRg29uvJ4sLk_PpqvTg();

    private /* synthetic */ -$$Lambda$CollectEventService$C5nLil8qLRg29uvJ4sLk_PpqvTg() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
    }
}
