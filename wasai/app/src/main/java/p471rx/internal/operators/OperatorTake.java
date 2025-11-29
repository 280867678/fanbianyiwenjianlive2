package p471rx.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import p471rx.Observable;
import p471rx.Producer;
import p471rx.Subscriber;

/* renamed from: rx.internal.operators.OperatorTake */
/* loaded from: classes2.dex */
public final class OperatorTake<T> implements Observable.Operator<T, T> {
    final int limit;

    @Override // p471rx.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    public OperatorTake(int i) {
        if (i >= 0) {
            this.limit = i;
            return;
        }
        throw new IllegalArgumentException("limit >= 0 required but it was " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.internal.operators.OperatorTake$1 */
    /* loaded from: classes2.dex */
    public class C72971 extends Subscriber<T> {
        boolean completed;
        int count;
        final /* synthetic */ Subscriber val$child;

        C72971(Subscriber subscriber) {
            this.val$child = subscriber;
        }

        @Override // p471rx.Observer
        public void onCompleted() {
            if (!this.completed) {
                this.completed = true;
                this.val$child.onCompleted();
            }
        }

        @Override // p471rx.Observer
        public void onError(Throwable th) {
            if (!this.completed) {
                this.completed = true;
                try {
                    this.val$child.onError(th);
                } finally {
                    unsubscribe();
                }
            }
        }

        @Override // p471rx.Observer
        public void onNext(T t) {
            if (!isUnsubscribed()) {
                int i = this.count;
                this.count = i + 1;
                if (i < OperatorTake.this.limit) {
                    boolean z = this.count == OperatorTake.this.limit;
                    this.val$child.onNext(t);
                    if (z && !this.completed) {
                        this.completed = true;
                        try {
                            this.val$child.onCompleted();
                        } finally {
                            unsubscribe();
                        }
                    }
                }
            }
        }

        @Override // p471rx.Subscriber, p471rx.observers.AssertableSubscriber
        public void setProducer(final Producer producer) {
            this.val$child.setProducer(new Producer() { // from class: rx.internal.operators.OperatorTake.1.1
                final AtomicLong requested = new AtomicLong(0);

                @Override // p471rx.Producer
                public void request(long j) {
                    long j2;
                    long min;
                    if (j > 0 && !C72971.this.completed) {
                        do {
                            j2 = this.requested.get();
                            min = Math.min(j, OperatorTake.this.limit - j2);
                            if (min == 0) {
                                return;
                            }
                        } while (!this.requested.compareAndSet(j2, j2 + min));
                        producer.request(min);
                    }
                }
            });
        }
    }

    public Subscriber<? super T> call(Subscriber<? super T> subscriber) {
        C72971 r0 = new C72971(subscriber);
        if (this.limit == 0) {
            subscriber.onCompleted();
            r0.unsubscribe();
        }
        subscriber.add(r0);
        return r0;
    }
}
