package com.seven.movie.live.mvp.presenter;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.live.mvp.presenter.-$$Lambda$HLiveHomePresenter$UKSs-PqfoeZcBllr9hw7QOAitcA  reason: invalid class name */
/* loaded from: classes13.dex */
public final /* synthetic */ class $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA INSTANCE = new $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA();

    private /* synthetic */ $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe($$Lambda$HLiveHomePresenter$LD_2rTmpMFZ_fqu5RoF8n3Fwo8.INSTANCE).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
