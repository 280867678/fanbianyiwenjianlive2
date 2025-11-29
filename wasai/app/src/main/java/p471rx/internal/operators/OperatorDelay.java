package p471rx.internal.operators;

import java.util.concurrent.TimeUnit;
import p471rx.Observable;
import p471rx.Scheduler;
import p471rx.Subscriber;
import p471rx.functions.Action0;

/* renamed from: rx.internal.operators.OperatorDelay */
/* loaded from: classes2.dex */
public final class OperatorDelay<T> implements Observable.Operator<T, T> {
    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    @Override // p471rx.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    public OperatorDelay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.delay = j;
        this.unit = timeUnit;
        this.scheduler = scheduler;
    }

    public Subscriber<? super T> call(Subscriber<? super T> subscriber) {
        Scheduler.Worker createWorker = this.scheduler.createWorker();
        subscriber.add(createWorker);
        return new C72321(subscriber, createWorker, subscriber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.internal.operators.OperatorDelay$1 */
    /* loaded from: classes2.dex */
    public class C72321 extends Subscriber<T> {
        boolean done;
        final /* synthetic */ Subscriber val$child;
        final /* synthetic */ Scheduler.Worker val$worker;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C72321(Subscriber subscriber, Scheduler.Worker worker, Subscriber subscriber2) {
            super(subscriber);
            this.val$worker = worker;
            this.val$child = subscriber2;
        }

        @Override // p471rx.Observer
        public void onCompleted() {
            this.val$worker.schedule(new Action0() { // from class: rx.internal.operators.OperatorDelay.1.1
                @Override // p471rx.functions.Action0
                public void call() {
                    if (!C72321.this.done) {
                        C72321 r0 = C72321.this;
                        r0.done = true;
                        r0.val$child.onCompleted();
                    }
                }
            }, OperatorDelay.this.delay, OperatorDelay.this.unit);
        }

        @Override // p471rx.Observer
        public void onError(final Throwable th) {
            this.val$worker.schedule(new Action0() { // from class: rx.internal.operators.OperatorDelay.1.2
                @Override // p471rx.functions.Action0
                public void call() {
                    if (!C72321.this.done) {
                        C72321 r0 = C72321.this;
                        r0.done = true;
                        r0.val$child.onError(th);
                        C72321.this.val$worker.unsubscribe();
                    }
                }
            });
        }

        @Override // p471rx.Observer
        public void onNext(final T t) {
            this.val$worker.schedule(new Action0() { // from class: rx.internal.operators.OperatorDelay.1.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p471rx.functions.Action0
                public void call() {
                    if (!C72321.this.done) {
                        C72321.this.val$child.onNext(t);
                    }
                }
            }, OperatorDelay.this.delay, OperatorDelay.this.unit);
        }
    }
}
