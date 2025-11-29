package com.slzhibo.library.utils.rxjava2adapter;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Response;

final class CallExecuteObservable<T> extends Observable<Response<T>> {
    private final Call<T> originalCall;

    private static final class CallDisposable implements Disposable {
        private final Call<?> call;
        private volatile boolean disposed;

        CallDisposable(Call<?> call) {
            this.call = call;
        }

        public void dispose() {
            this.disposed = true;
            this.call.cancel();
        }

        public boolean isDisposed() {
            return this.disposed;
        }
    }

    CallExecuteObservable(Call<T> call) {
        this.originalCall = call;
    }

    protected void subscribeActual(Observer<? super Response<T>> observer) {
        Throwable th;
        Object obj;
        Call clone = this.originalCall.clone();
        CallDisposable callDisposable = new CallDisposable(clone);
        observer.onSubscribe(callDisposable);
        if (!callDisposable.isDisposed()) {
            try {
                Response execute = clone.execute();
                if (!callDisposable.isDisposed()) {
                    observer.onNext(execute);
                }
                if (!callDisposable.isDisposed()) {
                    try {
                        observer.onComplete();
                    } catch (Throwable th2) {
                        th = th2;
                        obj = 1;
                        Exceptions.throwIfFatal(th);
                        if (obj != null) {
                            RxJavaPlugins.onError(th);
                        } else if (!callDisposable.isDisposed()) {
                            try {
                                observer.onError(th);
                            } catch (Observer<? super Response<T>> observer2) {
                                Exceptions.throwIfFatal(observer2);
                                RxJavaPlugins.onError(new CompositeException(new Throwable[]{th, observer2}));
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                obj = null;
                Exceptions.throwIfFatal(th);
                if (obj != null) {
                    RxJavaPlugins.onError(th);
                } else if (callDisposable.isDisposed()) {
                    observer2.onError(th);
                }
            }
        }
    }
}
