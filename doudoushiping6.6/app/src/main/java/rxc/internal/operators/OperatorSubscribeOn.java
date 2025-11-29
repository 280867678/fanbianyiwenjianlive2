package rxc.internal.operators;

import rxc.Observable;
import rxc.Producer;
import rxc.Scheduler;
import rxc.Subscriber;
import rxc.functions.Action0;

/* loaded from: classes6.dex */
public final class OperatorSubscribeOn<T> implements Observable.OnSubscribe<T> {
    final Scheduler scheduler;
    final Observable<T> source;

    @Override // rxc.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((Subscriber) ((Subscriber) obj));
    }

    public OperatorSubscribeOn(Observable<T> observable, Scheduler scheduler) {
        this.scheduler = scheduler;
        this.source = observable;
    }

    public void call(Subscriber<? super T> subscriber) {
        Scheduler.Worker createWorker = this.scheduler.createWorker();
        subscriber.add(createWorker);
        createWorker.schedule(new C220591(subscriber, createWorker));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rxc.internal.operators.OperatorSubscribeOn$1 */
    /* loaded from: classes6.dex */
    public class C220591 implements Action0 {
        final /* synthetic */ Scheduler.Worker val$inner;
        final /* synthetic */ Subscriber val$subscriber;

        C220591(Subscriber subscriber, Scheduler.Worker worker) {
            this.val$subscriber = subscriber;
            this.val$inner = worker;
        }

        @Override // rxc.functions.Action0
        public void call() {
            final Thread currentThread = Thread.currentThread();
            OperatorSubscribeOn.this.source.unsafeSubscribe(new Subscriber<T>(this.val$subscriber) { // from class: rxc.internal.operators.OperatorSubscribeOn.1.1
                @Override // rxc.Observer
                public void onNext(T t) {
                    C220591.this.val$subscriber.onNext(t);
                }

                @Override // rxc.Observer
                public void onError(Throwable th) {
                    try {
                        C220591.this.val$subscriber.onError(th);
                    } finally {
                        C220591.this.val$inner.unsubscribe();
                    }
                }

                @Override // rxc.Observer
                public void onCompleted() {
                    try {
                        C220591.this.val$subscriber.onCompleted();
                    } finally {
                        C220591.this.val$inner.unsubscribe();
                    }
                }

                @Override // rxc.Subscriber
                public void setProducer(final Producer producer) {
                    C220591.this.val$subscriber.setProducer(new Producer() { // from class: rxc.internal.operators.OperatorSubscribeOn.1.1.1
                        @Override // rxc.Producer
                        public void request(final long j) {
                            if (currentThread == Thread.currentThread()) {
                                producer.request(j);
                            } else {
                                C220591.this.val$inner.schedule(new Action0() { // from class: rxc.internal.operators.OperatorSubscribeOn.1.1.1.1
                                    @Override // rxc.functions.Action0
                                    public void call() {
                                        producer.request(j);
                                    }
                                });
                            }
                        }
                    });
                }
            });
        }
    }
}
