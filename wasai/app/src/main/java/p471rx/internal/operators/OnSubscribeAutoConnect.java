package p471rx.internal.operators;

import java.util.concurrent.atomic.AtomicInteger;
import p471rx.Observable;
import p471rx.Subscriber;
import p471rx.Subscription;
import p471rx.functions.Action1;
import p471rx.observables.ConnectableObservable;
import p471rx.observers.Subscribers;

/* renamed from: rx.internal.operators.OnSubscribeAutoConnect */
/* loaded from: classes2.dex */
public final class OnSubscribeAutoConnect<T> extends AtomicInteger implements Observable.OnSubscribe<T> {
    final Action1<? super Subscription> connection;
    final int numberOfSubscribers;
    final ConnectableObservable<? extends T> source;

    @Override // p471rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((Subscriber) ((Subscriber) obj));
    }

    public OnSubscribeAutoConnect(ConnectableObservable<? extends T> connectableObservable, int i, Action1<? super Subscription> action1) {
        if (i > 0) {
            this.source = connectableObservable;
            this.numberOfSubscribers = i;
            this.connection = action1;
            return;
        }
        throw new IllegalArgumentException("numberOfSubscribers > 0 required");
    }

    public void call(Subscriber<? super T> subscriber) {
        this.source.unsafeSubscribe(Subscribers.wrap(subscriber));
        if (incrementAndGet() == this.numberOfSubscribers) {
            this.source.connect(this.connection);
        }
    }
}
