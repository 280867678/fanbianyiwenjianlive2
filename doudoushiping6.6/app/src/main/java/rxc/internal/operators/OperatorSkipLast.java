package rxc.internal.operators;

import java.util.ArrayDeque;
import java.util.Deque;
import rxc.Observable;
import rxc.Subscriber;

/* loaded from: classes6.dex */
public class OperatorSkipLast<T> implements Observable.Operator<T, T> {
    final int count;

    @Override // rxc.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    public OperatorSkipLast(int i) {
        if (i >= 0) {
            this.count = i;
            return;
        }
        throw new IndexOutOfBoundsException(CryptoBox.decrypt("1AC69165EC7378307BB35D69A4E9034853D2E2733581722DEABC0FCBBAE247DC"));
    }

    public Subscriber<? super T> call(final Subscriber<? super T> subscriber) {
        return (Subscriber<T>) new Subscriber<T>(subscriber) { // from class: rxc.internal.operators.OperatorSkipLast.1

            /* renamed from: on */
            private final NotificationLite<T> f67620on = NotificationLite.instance();
            private final Deque<Object> deque = new ArrayDeque();

            @Override // rxc.Observer
            public void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rxc.Observer
            public void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rxc.Observer
            public void onNext(T t) {
                if (OperatorSkipLast.this.count == 0) {
                    subscriber.onNext(t);
                    return;
                }
                if (this.deque.size() == OperatorSkipLast.this.count) {
                    subscriber.onNext(this.f67620on.getValue(this.deque.removeFirst()));
                } else {
                    request(1L);
                }
                this.deque.offerLast(this.f67620on.next(t));
            }
        };
    }
}
