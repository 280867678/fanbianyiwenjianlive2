package com.seven.movie.commonsdk.utils;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.commonsdk.utils.-$$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM  reason: invalid class name */
/* loaded from: classes10.dex */
public final /* synthetic */ class $$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM INSTANCE = new $$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM();

    private /* synthetic */ $$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource retryWhen;
        retryWhen = observable.retryWhen(new RetryWithDelay(2, 2));
        return retryWhen;
    }
}
