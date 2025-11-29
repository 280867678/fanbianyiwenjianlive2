package p114io.reactivex.internal.operators.observable;

import p114io.reactivex.Observable;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.internal.fuseable.HasUpstreamObservableSource;

/* access modifiers changed from: package-private */
/* renamed from: io.reactivex.internal.operators.observable.AbstractObservableWithUpstream */
public abstract class AbstractObservableWithUpstream<T, U> extends Observable<U> implements HasUpstreamObservableSource<T> {
    protected final ObservableSource<T> source;

    AbstractObservableWithUpstream(ObservableSource<T> observableSource) {
        this.source = observableSource;
    }
}
