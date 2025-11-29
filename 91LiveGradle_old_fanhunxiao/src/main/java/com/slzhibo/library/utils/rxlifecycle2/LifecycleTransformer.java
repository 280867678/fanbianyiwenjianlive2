package com.slzhibo.library.utils.rxlifecycle2;

import com.slzhibo.library.utils.rxlifecycle2.internal.Preconditions;
import org.reactivestreams.Publisher;
import p114io.reactivex.BackpressureStrategy;
import p114io.reactivex.Completable;
import p114io.reactivex.CompletableSource;
import p114io.reactivex.CompletableTransformer;
import p114io.reactivex.Flowable;
import p114io.reactivex.FlowableTransformer;
import p114io.reactivex.Maybe;
import p114io.reactivex.MaybeSource;
import p114io.reactivex.MaybeTransformer;
import p114io.reactivex.Observable;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.ObservableTransformer;
import p114io.reactivex.Single;
import p114io.reactivex.SingleSource;
import p114io.reactivex.SingleTransformer;

public final class LifecycleTransformer<T> implements ObservableTransformer<T, T>, FlowableTransformer<T, T>, SingleTransformer<T, T>, MaybeTransformer<T, T>, CompletableTransformer {
    final Observable<?> observable;

    LifecycleTransformer(Observable<?> observable2) {
        Preconditions.checkNotNull(observable2, "observable == null");
        this.observable = observable2;
    }

    @Override // p114io.reactivex.ObservableTransformer
    public ObservableSource<T> apply(Observable<T> observable2) {
        return observable2.takeUntil(this.observable);
    }

    public Publisher<T> apply(Flowable<T> flowable) {
        return flowable.takeUntil(this.observable.toFlowable(BackpressureStrategy.LATEST));
    }

    public SingleSource<T> apply(Single<T> single) {
        return single.takeUntil(this.observable.firstOrError());
    }

    public MaybeSource<T> apply(Maybe<T> maybe) {
        return maybe.takeUntil(this.observable.firstElement());
    }

    public CompletableSource apply(Completable completable) {
        return Completable.ambArray(completable, this.observable.flatMapCompletable(Functions.CANCEL_COMPLETABLE));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LifecycleTransformer.class != obj.getClass()) {
            return false;
        }
        return this.observable.equals(((LifecycleTransformer) obj).observable);
    }

    public int hashCode() {
        return this.observable.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.observable + '}';
    }
}
