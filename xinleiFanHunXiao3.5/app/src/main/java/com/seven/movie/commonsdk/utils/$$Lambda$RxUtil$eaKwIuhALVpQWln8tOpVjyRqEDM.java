package com.seven.movie.commonsdk.utils;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
/* renamed from: com.seven.movie.commonsdk.utils.-$$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM  reason: invalid class name */
/* loaded from: classes10.dex */
public final /* synthetic */ class $$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM INSTANCE = new $$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM();

    private /* synthetic */ $$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
