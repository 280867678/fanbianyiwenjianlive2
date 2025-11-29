package com.seven.movie.ad.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.ad.app.service.-$$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls  reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class $$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls INSTANCE = new $$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls();

    private /* synthetic */ $$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
