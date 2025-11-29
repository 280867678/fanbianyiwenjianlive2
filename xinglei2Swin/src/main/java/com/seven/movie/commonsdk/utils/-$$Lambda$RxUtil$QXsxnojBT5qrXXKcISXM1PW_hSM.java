package com.seven.movie.commonsdk.utils;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM INSTANCE = new -$$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM();

    private /* synthetic */ -$$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.retryWhen(new RetryWithDelay(2, 2));
    }
}
