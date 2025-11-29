package com.seven.movie.net.global;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$CheckTokenManager$H6on5fQYxq5E1lDFZpRAyZbbZ_Y implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$CheckTokenManager$H6on5fQYxq5E1lDFZpRAyZbbZ_Y INSTANCE = new -$$Lambda$CheckTokenManager$H6on5fQYxq5E1lDFZpRAyZbbZ_Y();

    private /* synthetic */ -$$Lambda$CheckTokenManager$H6on5fQYxq5E1lDFZpRAyZbbZ_Y() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }
}
