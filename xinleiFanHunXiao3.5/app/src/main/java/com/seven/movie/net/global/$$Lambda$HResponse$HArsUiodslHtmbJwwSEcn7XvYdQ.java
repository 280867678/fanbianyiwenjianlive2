package com.seven.movie.net.global;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;

/* compiled from: lambda */
/* renamed from: com.seven.movie.net.global.-$$Lambda$HResponse$HArsUiodslHtmbJwwSEcn7XvYdQ  reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class $$Lambda$HResponse$HArsUiodslHtmbJwwSEcn7XvYdQ implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$HResponse$HArsUiodslHtmbJwwSEcn7XvYdQ INSTANCE = new $$Lambda$HResponse$HArsUiodslHtmbJwwSEcn7XvYdQ();

    private /* synthetic */ $$Lambda$HResponse$HArsUiodslHtmbJwwSEcn7XvYdQ() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        HResponse.lambda$startup$0(observable);
        return observable;
    }
}
