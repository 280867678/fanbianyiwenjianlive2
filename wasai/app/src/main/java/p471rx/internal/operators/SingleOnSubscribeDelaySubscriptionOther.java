package p471rx.internal.operators;

import p471rx.Observable;
import p471rx.Single;
import p471rx.SingleSubscriber;
import p471rx.Subscriber;
import p471rx.plugins.RxJavaHooks;
import p471rx.subscriptions.SerialSubscription;

/* renamed from: rx.internal.operators.SingleOnSubscribeDelaySubscriptionOther */
/* loaded from: classes2.dex */
public final class SingleOnSubscribeDelaySubscriptionOther<T> implements Single.OnSubscribe<T> {
    final Single<? extends T> main;
    final Observable<?> other;

    @Override // p471rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((SingleSubscriber) ((SingleSubscriber) obj));
    }

    public SingleOnSubscribeDelaySubscriptionOther(Single<? extends T> single, Observable<?> observable) {
        this.main = single;
        this.other = observable;
    }

    public void call(final SingleSubscriber<? super T> singleSubscriber) {
        final SingleSubscriber<T> singleSubscriber2 = new SingleSubscriber<T>() { // from class: rx.internal.operators.SingleOnSubscribeDelaySubscriptionOther.1
            @Override // p471rx.SingleSubscriber
            public void onSuccess(T t) {
                singleSubscriber.onSuccess(t);
            }

            @Override // p471rx.SingleSubscriber
            public void onError(Throwable th) {
                singleSubscriber.onError(th);
            }
        };
        final SerialSubscription serialSubscription = new SerialSubscription();
        singleSubscriber.add(serialSubscription);
        Subscriber<? super Object> subscriber = new Subscriber<Object>() { // from class: rx.internal.operators.SingleOnSubscribeDelaySubscriptionOther.2
            boolean done;

            @Override // p471rx.Observer
            public void onNext(Object obj) {
                onCompleted();
            }

            @Override // p471rx.Observer
            public void onError(Throwable th) {
                if (this.done) {
                    RxJavaHooks.onError(th);
                    return;
                }
                this.done = true;
                singleSubscriber2.onError(th);
            }

            @Override // p471rx.Observer
            public void onCompleted() {
                if (!this.done) {
                    this.done = true;
                    serialSubscription.set(singleSubscriber2);
                    SingleOnSubscribeDelaySubscriptionOther.this.main.subscribe(singleSubscriber2);
                }
            }
        };
        serialSubscription.set(subscriber);
        this.other.subscribe(subscriber);
    }
}
