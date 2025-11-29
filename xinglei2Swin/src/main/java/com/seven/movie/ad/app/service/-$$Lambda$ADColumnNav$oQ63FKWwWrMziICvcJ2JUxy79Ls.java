package com.seven.movie.ad.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls INSTANCE = new -$$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls();

    private /* synthetic */ -$$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
    }
}
