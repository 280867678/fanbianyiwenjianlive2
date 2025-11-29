package p471rx.internal.util;

import p471rx.Observer;
import p471rx.Subscriber;

/* renamed from: rx.internal.util.ObserverSubscriber */
/* loaded from: classes2.dex */
public final class ObserverSubscriber<T> extends Subscriber<T> {
    final Observer<? super T> observer;

    public ObserverSubscriber(Observer<? super T> observer) {
        this.observer = observer;
    }

    @Override // p471rx.Observer
    public void onNext(T t) {
        this.observer.onNext(t);
    }

    @Override // p471rx.Observer
    public void onError(Throwable th) {
        this.observer.onError(th);
    }

    @Override // p471rx.Observer
    public void onCompleted() {
        this.observer.onCompleted();
    }
}
