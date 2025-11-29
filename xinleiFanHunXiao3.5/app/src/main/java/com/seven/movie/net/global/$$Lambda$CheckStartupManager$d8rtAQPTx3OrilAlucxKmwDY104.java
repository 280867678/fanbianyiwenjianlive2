package com.seven.movie.net.global;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
/* renamed from: com.seven.movie.net.global.-$$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104  reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class $$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104 implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104 INSTANCE = new $$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104();

    private /* synthetic */ $$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
