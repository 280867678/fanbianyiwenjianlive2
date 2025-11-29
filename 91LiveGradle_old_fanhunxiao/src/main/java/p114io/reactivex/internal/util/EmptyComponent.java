package p114io.reactivex.internal.util;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p114io.reactivex.CompletableObserver;
import p114io.reactivex.FlowableSubscriber;
import p114io.reactivex.MaybeObserver;
import p114io.reactivex.Observer;
import p114io.reactivex.SingleObserver;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.plugins.RxJavaPlugins;

/* renamed from: io.reactivex.internal.util.EmptyComponent */
public enum EmptyComponent implements FlowableSubscriber<Object>, Observer<Object>, MaybeObserver<Object>, SingleObserver<Object>, CompletableObserver, Subscription, Disposable {
    INSTANCE;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // p114io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // p114io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return true;
    }

    @Override // p114io.reactivex.MaybeObserver, p114io.reactivex.CompletableObserver, p114io.reactivex.Observer, org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override // p114io.reactivex.Observer, org.reactivestreams.Subscriber
    public void onNext(Object obj) {
    }

    @Override // p114io.reactivex.MaybeObserver, p114io.reactivex.SingleObserver
    public void onSuccess(Object obj) {
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
    }

    public static <T> Subscriber<T> asSubscriber() {
        return INSTANCE;
    }

    public static <T> Observer<T> asObserver() {
        return INSTANCE;
    }

    @Override // p114io.reactivex.MaybeObserver, p114io.reactivex.SingleObserver, p114io.reactivex.CompletableObserver, p114io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        disposable.dispose();
    }

    @Override // p114io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        subscription.cancel();
    }

    @Override // p114io.reactivex.MaybeObserver, p114io.reactivex.SingleObserver, p114io.reactivex.CompletableObserver, p114io.reactivex.Observer, org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        RxJavaPlugins.onError(th);
    }
}
