package com.seven.movie.p060ad.app.service;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.ad.app.service.-$$Lambda$AdNavigation$EEXNATkdBnrcAAQiBUGP3vfjGu0  reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class $$Lambda$AdNavigation$EEXNATkdBnrcAAQiBUGP3vfjGu0 implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$AdNavigation$EEXNATkdBnrcAAQiBUGP3vfjGu0 INSTANCE = new $$Lambda$AdNavigation$EEXNATkdBnrcAAQiBUGP3vfjGu0();

    private /* synthetic */ $$Lambda$AdNavigation$EEXNATkdBnrcAAQiBUGP3vfjGu0() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
