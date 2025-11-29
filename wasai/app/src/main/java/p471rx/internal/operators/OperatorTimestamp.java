package p471rx.internal.operators;

import p471rx.Observable;
import p471rx.Scheduler;
import p471rx.Subscriber;
import p471rx.schedulers.Timestamped;

/* renamed from: rx.internal.operators.OperatorTimestamp */
/* loaded from: classes2.dex */
public final class OperatorTimestamp<T> implements Observable.Operator<Timestamped<T>, T> {
    final Scheduler scheduler;

    @Override // p471rx.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    public OperatorTimestamp(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    public Subscriber<? super T> call(final Subscriber<? super Timestamped<T>> subscriber) {
        return (Subscriber<T>) new Subscriber<T>(subscriber) { // from class: rx.internal.operators.OperatorTimestamp.1
            @Override // p471rx.Observer
            public void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // p471rx.Observer
            public void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // p471rx.Observer
            public void onNext(T t) {
                subscriber.onNext(new Timestamped(OperatorTimestamp.this.scheduler.now(), t));
            }
        };
    }
}
