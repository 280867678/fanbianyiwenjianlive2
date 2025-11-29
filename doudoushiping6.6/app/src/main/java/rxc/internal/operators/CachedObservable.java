package rxc.internal.operators;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rxc.Observable;
import rxc.Observer;
import rxc.Producer;
import rxc.Subscriber;
import rxc.Subscription;
import rxc.exceptions.Exceptions;
import rxc.exceptions.OnErrorThrowable;
import rxc.internal.util.LinkedArrayList;
import rxc.subscriptions.SerialSubscription;

/* loaded from: classes6.dex */
public final class CachedObservable<T> extends Observable<T> {
    private final CacheState<T> state;

    public static <T> CachedObservable<T> from(Observable<? extends T> observable) {
        return from(observable, 16);
    }

    public static <T> CachedObservable<T> from(Observable<? extends T> observable, int i) {
        if (i >= 1) {
            CacheState cacheState = new CacheState(observable, i);
            return new CachedObservable<>(new CachedSubscribe(cacheState), cacheState);
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("9C4B5BF8D9F10BF1768778E477F1680639B24B07D9394330C4C314E6CBA35DFC"));
    }

    private CachedObservable(Observable.OnSubscribe<T> onSubscribe, CacheState<T> cacheState) {
        super(onSubscribe);
        this.state = cacheState;
    }

    boolean isConnected() {
        return this.state.isConnected;
    }

    boolean hasObservers() {
        return this.state.producers.length != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class CacheState<T> extends LinkedArrayList implements Observer<T> {
        static final ReplayProducer<?>[] EMPTY = new ReplayProducer[0];
        volatile boolean isConnected;
        final Observable<? extends T> source;
        boolean sourceDone;
        volatile ReplayProducer<?>[] producers = EMPTY;

        /* renamed from: nl */
        final NotificationLite<T> f67592nl = NotificationLite.instance();
        final SerialSubscription connection = new SerialSubscription();

        public CacheState(Observable<? extends T> observable, int i) {
            super(i);
            this.source = observable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void addProducer(ReplayProducer<T> replayProducer) {
            synchronized (this.connection) {
                ReplayProducer<?>[] replayProducerArr = this.producers;
                int length = replayProducerArr.length;
                ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length + 1];
                System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, length);
                replayProducerArr2[length] = replayProducer;
                this.producers = replayProducerArr2;
            }
        }

        public void removeProducer(ReplayProducer<T> replayProducer) {
            synchronized (this.connection) {
                ReplayProducer<?>[] replayProducerArr = this.producers;
                int length = replayProducerArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (replayProducerArr[i2].equals(replayProducer)) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        this.producers = EMPTY;
                        return;
                    }
                    ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length - 1];
                    System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, i);
                    System.arraycopy(replayProducerArr, i + 1, replayProducerArr2, i, (length - i) - 1);
                    this.producers = replayProducerArr2;
                }
            }
        }

        public void connect() {
            Subscriber<T> subscriber = new Subscriber<T>() { // from class: rxc.internal.operators.CachedObservable.CacheState.1
                @Override // rxc.Observer
                public void onNext(T t) {
                    CacheState.this.onNext(t);
                }

                @Override // rxc.Observer
                public void onError(Throwable th) {
                    CacheState.this.onError(th);
                }

                @Override // rxc.Observer
                public void onCompleted() {
                    CacheState.this.onCompleted();
                }
            };
            this.connection.set(subscriber);
            this.source.unsafeSubscribe(subscriber);
            this.isConnected = true;
        }

        @Override // rxc.Observer
        public void onNext(T t) {
            if (!this.sourceDone) {
                add(this.f67592nl.next(t));
                dispatch();
            }
        }

        @Override // rxc.Observer
        public void onError(Throwable th) {
            if (!this.sourceDone) {
                this.sourceDone = true;
                add(this.f67592nl.error(th));
                this.connection.unsubscribe();
                dispatch();
            }
        }

        @Override // rxc.Observer
        public void onCompleted() {
            if (!this.sourceDone) {
                this.sourceDone = true;
                add(this.f67592nl.completed());
                this.connection.unsubscribe();
                dispatch();
            }
        }

        void dispatch() {
            for (ReplayProducer<?> replayProducer : this.producers) {
                replayProducer.replay();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class CachedSubscribe<T> extends AtomicBoolean implements Observable.OnSubscribe<T> {
        private static final long serialVersionUID = -2817751667698696782L;
        final CacheState<T> state;

        @Override // rxc.functions.Action1
        public /* bridge */ /* synthetic */ void call(Object obj) {
            call((Subscriber) ((Subscriber) obj));
        }

        public CachedSubscribe(CacheState<T> cacheState) {
            this.state = cacheState;
        }

        public void call(Subscriber<? super T> subscriber) {
            ReplayProducer<T> replayProducer = new ReplayProducer<>(subscriber, this.state);
            this.state.addProducer(replayProducer);
            subscriber.add(replayProducer);
            subscriber.setProducer(replayProducer);
            if (!get() && compareAndSet(false, true)) {
                this.state.connect();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class ReplayProducer<T> extends AtomicLong implements Producer, Subscription {
        private static final long serialVersionUID = -2557562030197141021L;
        final Subscriber<? super T> child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        boolean emitting;
        int index;
        boolean missed;
        final CacheState<T> state;

        public ReplayProducer(Subscriber<? super T> subscriber, CacheState<T> cacheState) {
            this.child = subscriber;
            this.state = cacheState;
        }

        @Override // rxc.Producer
        public void request(long j) {
            long j2;
            long j3;
            do {
                j2 = get();
                if (j2 >= 0) {
                    j3 = j2 + j;
                    if (j3 < 0) {
                        j3 = Long.MAX_VALUE;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(j2, j3));
            replay();
        }

        public long produced(long j) {
            return addAndGet(-j);
        }

        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return get() < 0;
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
            if (get() >= 0 && getAndSet(-1L) >= 0) {
                this.state.removeProducer(this);
            }
        }

        public void replay() {
            Throwable th;
            boolean z;
            Throwable th2;
            synchronized (this) {
                boolean z2 = true;
                if (this.emitting) {
                    this.missed = true;
                    return;
                }
                this.emitting = true;
                try {
                    NotificationLite<T> notificationLite = this.state.f67592nl;
                    Subscriber<? super T> subscriber = this.child;
                    while (true) {
                        long j = get();
                        if (j >= 0) {
                            int size = this.state.size();
                            try {
                                if (size != 0) {
                                    Object[] objArr = this.currentBuffer;
                                    if (objArr == null) {
                                        objArr = this.state.head();
                                        this.currentBuffer = objArr;
                                    }
                                    int length = objArr.length - 1;
                                    int i = this.index;
                                    int i2 = this.currentIndexInBuffer;
                                    if (j == 0) {
                                        Object obj = objArr[i2];
                                        if (notificationLite.isCompleted(obj)) {
                                            subscriber.onCompleted();
                                            unsubscribe();
                                            return;
                                        } else if (notificationLite.isError(obj)) {
                                            subscriber.onError(notificationLite.getError(obj));
                                            unsubscribe();
                                            return;
                                        }
                                    } else if (j > 0) {
                                        int i3 = 0;
                                        while (i < size && j > 0) {
                                            if (!subscriber.isUnsubscribed()) {
                                                if (i2 == length) {
                                                    objArr = (Object[]) objArr[length];
                                                    i2 = 0;
                                                }
                                                Object obj2 = objArr[i2];
                                                try {
                                                    if (notificationLite.accept(subscriber, obj2)) {
                                                        try {
                                                            unsubscribe();
                                                            return;
                                                        } catch (Throwable th3) {
                                                            th2 = th3;
                                                            z = true;
                                                            try {
                                                                Exceptions.throwIfFatal(th2);
                                                                unsubscribe();
                                                                if (!notificationLite.isError(obj2) && !notificationLite.isCompleted(obj2)) {
                                                                    subscriber.onError(OnErrorThrowable.addValueAsLastCause(th2, notificationLite.getValue(obj2)));
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                z2 = z;
                                                                if (!z2) {
                                                                    synchronized (this) {
                                                                        this.emitting = false;
                                                                    }
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    } else {
                                                        i2++;
                                                        i++;
                                                        j--;
                                                        i3++;
                                                    }
                                                } catch (Throwable th5) {
                                                    th2 = th5;
                                                    z = false;
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                        if (!subscriber.isUnsubscribed()) {
                                            this.index = i;
                                            this.currentIndexInBuffer = i2;
                                            this.currentBuffer = objArr;
                                            produced(i3);
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                try {
                                    synchronized (this) {
                                        try {
                                            if (!this.missed) {
                                                this.emitting = false;
                                                return;
                                            }
                                            this.missed = false;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } else {
                            return;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    z2 = false;
                }
            }
        }
    }
}
