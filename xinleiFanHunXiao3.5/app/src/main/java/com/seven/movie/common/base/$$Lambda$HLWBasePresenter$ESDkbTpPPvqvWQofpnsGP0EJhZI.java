package com.seven.movie.common.base;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.common.base.-$$Lambda$HLWBasePresenter$ESDkbTpPPvqvWQofpnsGP0EJhZI  reason: invalid class name */
/* loaded from: classes10.dex */
public final /* synthetic */ class $$Lambda$HLWBasePresenter$ESDkbTpPPvqvWQofpnsGP0EJhZI implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$HLWBasePresenter$ESDkbTpPPvqvWQofpnsGP0EJhZI INSTANCE = new $$Lambda$HLWBasePresenter$ESDkbTpPPvqvWQofpnsGP0EJhZI();

    private /* synthetic */ $$Lambda$HLWBasePresenter$ESDkbTpPPvqvWQofpnsGP0EJhZI() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource retryWhen;
        retryWhen = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2));
        return retryWhen;
    }
}
