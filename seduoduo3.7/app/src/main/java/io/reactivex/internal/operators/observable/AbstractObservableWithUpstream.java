package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;

/* loaded from: classes2.dex */
public abstract class AbstractObservableWithUpstream<T, U> extends Observable<U> implements HasUpstreamObservableSource<T> {

    /* renamed from: a */
    public final ObservableSource<T> f37911a;

    public AbstractObservableWithUpstream(ObservableSource<T> observableSource) {
        this.f37911a = observableSource;
    }
}
