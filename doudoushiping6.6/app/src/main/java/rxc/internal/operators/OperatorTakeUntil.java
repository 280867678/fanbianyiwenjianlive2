package rxc.internal.operators;

import rxc.Observable;
import rxc.Subscriber;
import rxc.observers.SerializedSubscriber;

/* loaded from: classes6.dex */
public final class OperatorTakeUntil<T, E> implements Observable.Operator<T, T> {
    private final Observable<? extends E> other;

    @Override // rxc.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    public OperatorTakeUntil(Observable<? extends E> observable) {
        this.other = observable;
    }

    public Subscriber<? super T> call(Subscriber<? super T> subscriber) {
        final SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber, false);
        final Subscriber subscriber2 = (Subscriber<T>) new Subscriber<T>(serializedSubscriber, false) { // from class: rxc.internal.operators.OperatorTakeUntil.1
            @Override // rxc.Observer
            public void onNext(T t) {
                serializedSubscriber.onNext(t);
            }

            @Override // rxc.Observer
            public void onError(Throwable th) {
                try {
                    serializedSubscriber.onError(th);
                } finally {
                    serializedSubscriber.unsubscribe();
                }
            }

            @Override // rxc.Observer
            public void onCompleted() {
                try {
                    serializedSubscriber.onCompleted();
                } finally {
                    serializedSubscriber.unsubscribe();
                }
            }
        };
        Subscriber<E> subscriber3 = new Subscriber<E>() { // from class: rxc.internal.operators.OperatorTakeUntil.2
            @Override // rxc.Subscriber
            public void onStart() {
                request(Long.MAX_VALUE);
            }

            @Override // rxc.Observer
            public void onCompleted() {
                subscriber2.onCompleted();
            }

            @Override // rxc.Observer
            public void onError(Throwable th) {
                subscriber2.onError(th);
            }

            @Override // rxc.Observer
            public void onNext(E e) {
                onCompleted();
            }
        };
        serializedSubscriber.add(subscriber2);
        serializedSubscriber.add(subscriber3);
        subscriber.add(serializedSubscriber);
        this.other.unsafeSubscribe(subscriber3);
        return subscriber2;
    }
}
