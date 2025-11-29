package p114io.reactivex.internal.operators.observable;

import p114io.reactivex.Completable;
import p114io.reactivex.CompletableSource;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.functions.Function;
import p114io.reactivex.internal.fuseable.FuseToObservable;

/* renamed from: io.reactivex.internal.operators.observable.ObservableFlatMapCompletableCompletable */
public final class ObservableFlatMapCompletableCompletable<T> extends Completable implements FuseToObservable<T> {
    public ObservableFlatMapCompletableCompletable(ObservableSource<T> observableSource, Function<? super T, ? extends CompletableSource> function, boolean z) {
    }
}
