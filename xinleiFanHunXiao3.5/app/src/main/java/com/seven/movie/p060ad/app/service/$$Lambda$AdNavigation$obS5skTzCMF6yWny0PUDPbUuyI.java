package com.seven.movie.p060ad.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.ad.app.service.-$$Lambda$AdNavigation$obS5-skTzCMF6yWny0PUDPbUuyI  reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class $$Lambda$AdNavigation$obS5skTzCMF6yWny0PUDPbUuyI implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$AdNavigation$obS5skTzCMF6yWny0PUDPbUuyI INSTANCE = new $$Lambda$AdNavigation$obS5skTzCMF6yWny0PUDPbUuyI();

    private /* synthetic */ $$Lambda$AdNavigation$obS5skTzCMF6yWny0PUDPbUuyI() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
