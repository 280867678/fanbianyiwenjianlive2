package p114io.reactivex.internal.operators.observable;

import p114io.reactivex.Completable;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.internal.fuseable.FuseToObservable;

/* renamed from: io.reactivex.internal.operators.observable.ObservableIgnoreElementsCompletable */
public final class ObservableIgnoreElementsCompletable<T> extends Completable implements FuseToObservable<T> {
    public ObservableIgnoreElementsCompletable(ObservableSource<T> observableSource) {
    }
}
