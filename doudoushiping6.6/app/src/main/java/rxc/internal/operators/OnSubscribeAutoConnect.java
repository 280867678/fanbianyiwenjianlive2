package rxc.internal.operators;

import java.util.concurrent.atomic.AtomicInteger;
import rxc.Observable;
import rxc.Subscriber;
import rxc.Subscription;
import rxc.functions.Action1;
import rxc.observables.ConnectableObservable;
import rxc.observers.Subscribers;

/* loaded from: classes6.dex */
public final class OnSubscribeAutoConnect<T> extends AtomicInteger implements Observable.OnSubscribe<T> {
    final Action1<? super Subscription> connection;
    final int numberOfSubscribers;
    final ConnectableObservable<? extends T> source;

    @Override // rxc.functions.Action1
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
        throw new IllegalArgumentException(CryptoBox.decrypt("64DA1B427767AC987FE486EAC1F6E3CB560BAFE2DAE0EE2A7676ABF66985D08F640261FA4312604B"));
    }

    public void call(Subscriber<? super T> subscriber) {
        this.source.unsafeSubscribe(Subscribers.wrap(subscriber));
        if (incrementAndGet() == this.numberOfSubscribers) {
            this.source.connect(this.connection);
        }
    }
}
