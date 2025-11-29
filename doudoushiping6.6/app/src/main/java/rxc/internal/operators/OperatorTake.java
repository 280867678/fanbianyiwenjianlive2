package rxc.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import rxc.Observable;
import rxc.Producer;
import rxc.Subscriber;

/* loaded from: classes6.dex */
public final class OperatorTake<T> implements Observable.Operator<T, T> {
    final int limit;

    @Override // rxc.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    public OperatorTake(int i) {
        if (i >= 0) {
            this.limit = i;
            return;
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("AF8A0113856E1FAF88CA1AA0C35482B7756CB8F6A808430B9BAB03B989EAE43B") + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rxc.internal.operators.OperatorTake$1 */
    /* loaded from: classes6.dex */
    public class C220651 extends Subscriber<T> {
        boolean completed;
        int count;
        final /* synthetic */ Subscriber val$child;

        C220651(Subscriber subscriber) {
            this.val$child = subscriber;
        }

        @Override // rxc.Observer
        public void onCompleted() {
            if (!this.completed) {
                this.completed = true;
                this.val$child.onCompleted();
            }
        }

        @Override // rxc.Observer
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

        @Override // rxc.Observer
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

        @Override // rxc.Subscriber
        public void setProducer(final Producer producer) {
            this.val$child.setProducer(new Producer() { // from class: rxc.internal.operators.OperatorTake.1.1
                final AtomicLong requested = new AtomicLong(0);

                @Override // rxc.Producer
                public void request(long j) {
                    long j2;
                    long min;
                    if (j > 0 && !C220651.this.completed) {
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
        C220651 r0 = new C220651(subscriber);
        if (this.limit == 0) {
            subscriber.onCompleted();
            r0.unsubscribe();
        }
        subscriber.add(r0);
        return r0;
    }
}
