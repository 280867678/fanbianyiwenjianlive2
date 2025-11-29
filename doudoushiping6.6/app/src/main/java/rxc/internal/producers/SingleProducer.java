package rxc.internal.producers;

import java.util.concurrent.atomic.AtomicBoolean;
import rxc.Producer;
import rxc.Subscriber;
import rxc.exceptions.Exceptions;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class SingleProducer<T> extends AtomicBoolean implements Producer {
    private static final long serialVersionUID = -3353584923995471404L;
    final Subscriber<? super T> child;
    final T value;

    public SingleProducer(Subscriber<? super T> subscriber, T t) {
        this.child = subscriber;
        this.value = t;
    }

    @Override // rxc.Producer
    public void request(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(CryptoBox.decrypt("0F90828E79B2E8B08A89D6C8FC57E49F"));
        } else if (j != 0 && compareAndSet(false, true)) {
            Subscriber<? super T> subscriber = this.child;
            if (!subscriber.isUnsubscribed()) {
                Object obj = (T) this.value;
                try {
                    subscriber.onNext(obj);
                    if (!subscriber.isUnsubscribed()) {
                        subscriber.onCompleted();
                    }
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber, obj);
                }
            }
        }
    }
}
