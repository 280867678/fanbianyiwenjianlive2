package com.seven.movie.ad.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$AdNavigation$obS5-skTzCMF6yWny0PUDPbUuyI implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$AdNavigation$obS5-skTzCMF6yWny0PUDPbUuyI INSTANCE = new -$$Lambda$AdNavigation$obS5-skTzCMF6yWny0PUDPbUuyI();

    private /* synthetic */ -$$Lambda$AdNavigation$obS5-skTzCMF6yWny0PUDPbUuyI() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
    }
}
