package rxc.internal.operators;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import rxc.Observable;
import rxc.Producer;
import rxc.Subscriber;
import rxc.exceptions.Exceptions;

/* loaded from: classes6.dex */
public final class OnSubscribeFromIterable<T> implements Observable.OnSubscribe<T> {

    /* renamed from: is */
    final Iterable<? extends T> f67602is;

    @Override // rxc.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((Subscriber) ((Subscriber) obj));
    }

    public OnSubscribeFromIterable(Iterable<? extends T> iterable) {
        if (iterable != null) {
            this.f67602is = iterable;
            return;
        }
        throw new NullPointerException(CryptoBox.decrypt("9D6006E329F04807B65CFB8DA26EC127127A772D9321BD1CA44536CFA504848F"));
    }

    public void call(Subscriber<? super T> subscriber) {
        try {
            Iterator<? extends T> it2 = this.f67602is.iterator();
            boolean hasNext = it2.hasNext();
            if (subscriber.isUnsubscribed()) {
                return;
            }
            if (!hasNext) {
                subscriber.onCompleted();
            } else {
                subscriber.setProducer(new IterableProducer(subscriber, it2));
            }
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class IterableProducer<T> extends AtomicLong implements Producer {
        private static final long serialVersionUID = -8730475647105475802L;

        /* renamed from: it */
        private final Iterator<? extends T> f67603it;

        /* renamed from: o */
        private final Subscriber<? super T> f67604o;

        /* JADX INFO: Access modifiers changed from: package-private */
        public IterableProducer(Subscriber<? super T> subscriber, Iterator<? extends T> it2) {
            this.f67604o = subscriber;
            this.f67603it = it2;
        }

        @Override // rxc.Producer
        public void request(long j) {
            if (get() != Long.MAX_VALUE) {
                if (j == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                    fastPath();
                } else if (j > 0 && BackpressureUtils.getAndAddRequest(this, j) == 0) {
                    slowPath(j);
                }
            }
        }

        void slowPath(long j) {
            Subscriber<? super T> subscriber = this.f67604o;
            Iterator<? extends T> it2 = this.f67603it;
            long j2 = j;
            long j3 = 0;
            while (true) {
                if (j3 == j2) {
                    j2 = get();
                    if (j3 == j2) {
                        j2 = BackpressureUtils.produced(this, j3);
                        if (j2 != 0) {
                            j3 = 0;
                        } else {
                            return;
                        }
                    } else {
                        continue;
                    }
                } else if (!subscriber.isUnsubscribed()) {
                    try {
                        subscriber.onNext((T) it2.next());
                        if (!subscriber.isUnsubscribed()) {
                            try {
                                if (it2.hasNext()) {
                                    j3++;
                                } else if (!subscriber.isUnsubscribed()) {
                                    subscriber.onCompleted();
                                    return;
                                } else {
                                    return;
                                }
                            } catch (Throwable th) {
                                Exceptions.throwOrReport(th, subscriber);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.throwOrReport(th2, subscriber);
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        void fastPath() {
            Subscriber<? super T> subscriber = this.f67604o;
            Iterator<? extends T> it2 = this.f67603it;
            while (!subscriber.isUnsubscribed()) {
                try {
                    subscriber.onNext((T) it2.next());
                    if (!subscriber.isUnsubscribed()) {
                        try {
                            if (!it2.hasNext()) {
                                if (!subscriber.isUnsubscribed()) {
                                    subscriber.onCompleted();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, subscriber);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.throwOrReport(th2, subscriber);
                    return;
                }
            }
        }
    }
}
