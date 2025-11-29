package com.seven.movie.commonres.utils.data;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ShareDataHelper$P1DKr6wXT3115Z7oa5dKMBjE5m4 implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$ShareDataHelper$P1DKr6wXT3115Z7oa5dKMBjE5m4 INSTANCE = new -$$Lambda$ShareDataHelper$P1DKr6wXT3115Z7oa5dKMBjE5m4();

    private /* synthetic */ -$$Lambda$ShareDataHelper$P1DKr6wXT3115Z7oa5dKMBjE5m4() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
    }
}
