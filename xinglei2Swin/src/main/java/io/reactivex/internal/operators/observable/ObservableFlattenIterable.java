package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

public final class ObservableFlattenIterable<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Function<? super T, ? extends Iterable<? extends R>> mapper;

    static final class FlattenIterableObserver<T, R> implements Observer<T>, Disposable {
        final Observer<? super R> downstream;
        final Function<? super T, ? extends Iterable<? extends R>> mapper;
        Disposable upstream;

        FlattenIterableObserver(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.downstream = observer;
            this.mapper = function;
        }

        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public void onNext(T t) {
            if (this.upstream != DisposableHelper.DISPOSED) {
                try {
                    Observer observer = this.downstream;
                    for (Object requireNonNull : (Iterable) this.mapper.apply(t)) {
                        try {
                            try {
                                observer.onNext(ObjectHelper.requireNonNull(requireNonNull, "The iterator returned a null value"));
                            } catch (T t2) {
                                Exceptions.throwIfFatal(t2);
                                this.upstream.dispose();
                                onError(t2);
                            }
                        } catch (T t22) {
                            Exceptions.throwIfFatal(t22);
                            this.upstream.dispose();
                            onError(t22);
                            return;
                        }
                    }
                } catch (T t222) {
                    Exceptions.throwIfFatal(t222);
                    this.upstream.dispose();
                    onError(t222);
                }
            }
        }

        public void onError(Throwable th) {
            Disposable disposable = this.upstream;
            Disposable disposable2 = DisposableHelper.DISPOSED;
            if (disposable == disposable2) {
                RxJavaPlugins.onError(th);
                return;
            }
            this.upstream = disposable2;
            this.downstream.onError(th);
        }

        public void onComplete() {
            Disposable disposable = this.upstream;
            Disposable disposable2 = DisposableHelper.DISPOSED;
            if (disposable != disposable2) {
                this.upstream = disposable2;
                this.downstream.onComplete();
            }
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
    }

    public ObservableFlattenIterable(ObservableSource<T> observableSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        super(observableSource);
        this.mapper = function;
    }

    protected void subscribeActual(Observer<? super R> observer) {
        this.source.subscribe(new FlattenIterableObserver(observer, this.mapper));
    }
}
