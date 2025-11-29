package com.seven.movie.net.global;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104 implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104 INSTANCE = new -$$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104();

    private /* synthetic */ -$$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }
}
