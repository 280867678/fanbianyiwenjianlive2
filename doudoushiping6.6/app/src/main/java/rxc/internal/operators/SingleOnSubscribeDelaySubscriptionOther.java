package rxc.internal.operators;

import rxc.Observable;
import rxc.Single;
import rxc.SingleSubscriber;
import rxc.Subscriber;
import rxc.plugins.RxJavaHooks;
import rxc.subscriptions.SerialSubscription;

/* loaded from: classes6.dex */
public final class SingleOnSubscribeDelaySubscriptionOther<T> implements Single.OnSubscribe<T> {
    final Single<? extends T> main;
    final Observable<?> other;

    @Override // rxc.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((SingleSubscriber) ((SingleSubscriber) obj));
    }

    public SingleOnSubscribeDelaySubscriptionOther(Single<? extends T> single, Observable<?> observable) {
        this.main = single;
        this.other = observable;
    }

    public void call(final SingleSubscriber<? super T> singleSubscriber) {
        final SingleSubscriber<T> singleSubscriber2 = new SingleSubscriber<T>() { // from class: rxc.internal.operators.SingleOnSubscribeDelaySubscriptionOther.1
            @Override // rxc.SingleSubscriber
            public void onSuccess(T t) {
                singleSubscriber.onSuccess(t);
            }

            @Override // rxc.SingleSubscriber
            public void onError(Throwable th) {
                singleSubscriber.onError(th);
            }
        };
        final SerialSubscription serialSubscription = new SerialSubscription();
        singleSubscriber.add(serialSubscription);
        Subscriber<? super Object> subscriber = new Subscriber<Object>() { // from class: rxc.internal.operators.SingleOnSubscribeDelaySubscriptionOther.2
            boolean done;

            @Override // rxc.Observer
            public void onNext(Object obj) {
                onCompleted();
            }

            @Override // rxc.Observer
            public void onError(Throwable th) {
                if (this.done) {
                    RxJavaHooks.onError(th);
                    return;
                }
                this.done = true;
                singleSubscriber2.onError(th);
            }

            @Override // rxc.Observer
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
