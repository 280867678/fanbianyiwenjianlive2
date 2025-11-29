package com.seven.movie.commonsdk.utils;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM INSTANCE = new -$$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM();

    private /* synthetic */ -$$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }
}
