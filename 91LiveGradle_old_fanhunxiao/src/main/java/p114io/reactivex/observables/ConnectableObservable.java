package p114io.reactivex.observables;

import p114io.reactivex.Observable;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;
import p114io.reactivex.internal.operators.observable.ObservablePublishAlt;
import p114io.reactivex.internal.operators.observable.ObservablePublishClassic;
import p114io.reactivex.internal.operators.observable.ObservableRefCount;
import p114io.reactivex.plugins.RxJavaPlugins;

/* renamed from: io.reactivex.observables.ConnectableObservable */
public abstract class ConnectableObservable<T> extends Observable<T> {
    public abstract void connect(Consumer<? super Disposable> consumer);

    private ConnectableObservable<T> onRefCount() {
        return this instanceof ObservablePublishClassic ? RxJavaPlugins.onAssembly((ConnectableObservable) new ObservablePublishAlt(((ObservablePublishClassic) this).publishSource())) : this;
    }

    public Observable<T> refCount() {
        return RxJavaPlugins.onAssembly(new ObservableRefCount(onRefCount()));
    }
}
