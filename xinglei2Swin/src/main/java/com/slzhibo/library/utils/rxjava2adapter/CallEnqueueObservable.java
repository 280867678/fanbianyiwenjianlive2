package com.slzhibo.library.utils.rxjava2adapter;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

final class CallEnqueueObservable<T> extends Observable<Response<T>> {
    private final Call<T> originalCall;

    private static final class CallCallback<T> implements Disposable, Callback<T> {
        private final Call<?> call;
        private volatile boolean disposed;
        private final Observer<? super Response<T>> observer;
        boolean terminated = false;

        CallCallback(Call<?> call, Observer<? super Response<T>> observer) {
            this.call = call;
            this.observer = observer;
        }

        public void onResponse(Call<T> call, Response<T> response) {
            if (this.disposed == null) {
                try {
                    this.observer.onNext(response);
                    if (this.disposed == null) {
                        this.terminated = true;
                        this.observer.onComplete();
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    RxJavaPlugins.onError(new CompositeException(new Throwable[]{response, th}));
                }
            }
        }

        public void onFailure(Call<T> call, Throwable th) {
            if (call.isCanceled() == null) {
                try {
                    this.observer.onError(th);
                } catch (Call<T> call2) {
                    Exceptions.throwIfFatal(call2);
                    RxJavaPlugins.onError(new CompositeException(new Throwable[]{th, call2}));
                }
            }
        }

        public void dispose() {
            this.disposed = true;
            this.call.cancel();
        }

        public boolean isDisposed() {
            return this.disposed;
        }
    }

    CallEnqueueObservable(Call<T> call) {
        this.originalCall = call;
    }

    protected void subscribeActual(Observer<? super Response<T>> observer) {
        Call clone = this.originalCall.clone();
        Callback callCallback = new CallCallback(clone, observer);
        observer.onSubscribe(callCallback);
        if (callCallback.isDisposed() == null) {
            clone.enqueue(callCallback);
        }
    }
}
