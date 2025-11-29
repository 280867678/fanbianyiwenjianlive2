package rxc.internal.operators;

import java.util.concurrent.TimeUnit;
import rxc.Observable;
import rxc.Scheduler;
import rxc.Subscriber;
import rxc.functions.Action0;

/* loaded from: classes6.dex */
public final class OperatorDelay<T> implements Observable.Operator<T, T> {
    final long delay;
    final Scheduler scheduler;
    final TimeUnit unit;

    @Override // rxc.functions.Func1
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
        return new C219981(subscriber, createWorker, subscriber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rxc.internal.operators.OperatorDelay$1 */
    /* loaded from: classes6.dex */
    public class C219981 extends Subscriber<T> {
        boolean done;
        final /* synthetic */ Subscriber val$child;
        final /* synthetic */ Scheduler.Worker val$worker;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C219981(Subscriber subscriber, Scheduler.Worker worker, Subscriber subscriber2) {
            super(subscriber);
            this.val$worker = worker;
            this.val$child = subscriber2;
        }

        @Override // rxc.Observer
        public void onCompleted() {
            this.val$worker.schedule(new Action0() { // from class: rxc.internal.operators.OperatorDelay.1.1
                @Override // rxc.functions.Action0
                public void call() {
                    if (!C219981.this.done) {
                        C219981 r0 = C219981.this;
                        r0.done = true;
                        r0.val$child.onCompleted();
                    }
                }
            }, OperatorDelay.this.delay, OperatorDelay.this.unit);
        }

        @Override // rxc.Observer
        public void onError(final Throwable th) {
            this.val$worker.schedule(new Action0() { // from class: rxc.internal.operators.OperatorDelay.1.2
                @Override // rxc.functions.Action0
                public void call() {
                    if (!C219981.this.done) {
                        C219981 r0 = C219981.this;
                        r0.done = true;
                        r0.val$child.onError(th);
                        C219981.this.val$worker.unsubscribe();
                    }
                }
            });
        }

        @Override // rxc.Observer
        public void onNext(final T t) {
            this.val$worker.schedule(new Action0() { // from class: rxc.internal.operators.OperatorDelay.1.3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // rxc.functions.Action0
                public void call() {
                    if (!C219981.this.done) {
                        C219981.this.val$child.onNext(t);
                    }
                }
            }, OperatorDelay.this.delay, OperatorDelay.this.unit);
        }
    }
}
