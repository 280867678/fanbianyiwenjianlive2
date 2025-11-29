package com.seven.movie.operation.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY INSTANCE = new -$$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY();

    private /* synthetic */ -$$Lambda$PlayLogEventService$0hPhoYXEAagcZvOM5XG23Fu_MyY() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
    }
}
