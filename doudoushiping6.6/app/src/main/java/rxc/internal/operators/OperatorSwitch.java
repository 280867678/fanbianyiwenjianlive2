package rxc.internal.operators;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import rxc.Observable;
import rxc.Producer;
import rxc.Subscriber;
import rxc.Subscription;
import rxc.exceptions.CompositeException;
import rxc.functions.Action0;
import rxc.internal.util.RxRingBuffer;
import rxc.internal.util.atomic.SpscLinkedArrayQueue;
import rxc.plugins.RxJavaHooks;
import rxc.subscriptions.SerialSubscription;
import rxc.subscriptions.Subscriptions;

/* loaded from: classes6.dex */
public final class OperatorSwitch<T> implements Observable.Operator<T, Observable<? extends T>> {
    final boolean delayError;

    @Override // rxc.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class Holder {
        static final OperatorSwitch<Object> INSTANCE = new OperatorSwitch<>(false);

        Holder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class HolderDelayError {
        static final OperatorSwitch<Object> INSTANCE = new OperatorSwitch<>(true);

        HolderDelayError() {
        }
    }

    public static <T> OperatorSwitch<T> instance(boolean z) {
        if (z) {
            return (OperatorSwitch<T>) HolderDelayError.INSTANCE;
        }
        return (OperatorSwitch<T>) Holder.INSTANCE;
    }

    OperatorSwitch(boolean z) {
        this.delayError = z;
    }

    public Subscriber<? super Observable<? extends T>> call(Subscriber<? super T> subscriber) {
        SwitchSubscriber switchSubscriber = new SwitchSubscriber(subscriber, this.delayError);
        subscriber.add(switchSubscriber);
        switchSubscriber.init();
        return switchSubscriber;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class SwitchSubscriber<T> extends Subscriber<Observable<? extends T>> {
        static final Throwable TERMINAL_ERROR = new Throwable(CryptoBox.decrypt("356425B16089E0067D3650292A7E5D01"));
        final Subscriber<? super T> child;
        final boolean delayError;
        boolean emitting;
        Throwable error;
        boolean innerActive;
        volatile boolean mainDone;
        boolean missed;
        Producer producer;
        long requested;
        final SerialSubscription serial = new SerialSubscription();
        final AtomicLong index = new AtomicLong();
        final SpscLinkedArrayQueue<Object> queue = new SpscLinkedArrayQueue<>(RxRingBuffer.SIZE);

        /* renamed from: nl */
        final NotificationLite<T> f67622nl = NotificationLite.instance();

        @Override // rxc.Observer
        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            onNext((Observable) ((Observable) obj));
        }

        SwitchSubscriber(Subscriber<? super T> subscriber, boolean z) {
            this.child = subscriber;
            this.delayError = z;
        }

        void init() {
            this.child.add(this.serial);
            this.child.add(Subscriptions.create(new Action0() { // from class: rxc.internal.operators.OperatorSwitch.SwitchSubscriber.1
                @Override // rxc.functions.Action0
                public void call() {
                    SwitchSubscriber.this.clearProducer();
                }
            }));
            this.child.setProducer(new Producer() { // from class: rxc.internal.operators.OperatorSwitch.SwitchSubscriber.2
                @Override // rxc.Producer
                public void request(long j) {
                    if (j > 0) {
                        SwitchSubscriber.this.childRequested(j);
                    } else if (j < 0) {
                        throw new IllegalArgumentException(CryptoBox.decrypt("9F237E08B48BB2105D46ACF259B9D4908F0CE7DFF651C8353CAF2E263A6233B3") + j);
                    }
                }
            });
        }

        void clearProducer() {
            synchronized (this) {
                this.producer = null;
            }
        }

        public void onNext(Observable<? extends T> observable) {
            InnerSubscriber innerSubscriber;
            long incrementAndGet = this.index.incrementAndGet();
            Subscription subscription = this.serial.get();
            if (subscription != null) {
                subscription.unsubscribe();
            }
            synchronized (this) {
                innerSubscriber = new InnerSubscriber(incrementAndGet, this);
                this.innerActive = true;
                this.producer = null;
            }
            this.serial.set(innerSubscriber);
            observable.unsafeSubscribe(innerSubscriber);
        }

        @Override // rxc.Observer
        public void onError(Throwable th) {
            boolean updateError;
            synchronized (this) {
                updateError = updateError(th);
            }
            if (updateError) {
                this.mainDone = true;
                drain();
                return;
            }
            pluginError(th);
        }

        boolean updateError(Throwable th) {
            Throwable th2 = this.error;
            if (th2 == TERMINAL_ERROR) {
                return false;
            }
            if (th2 == null) {
                this.error = th;
            } else if (th2 instanceof CompositeException) {
                ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
                arrayList.add(th);
                this.error = new CompositeException(arrayList);
            } else {
                this.error = new CompositeException(th2, th);
            }
            return true;
        }

        @Override // rxc.Observer
        public void onCompleted() {
            this.mainDone = true;
            drain();
        }

        void emit(T t, InnerSubscriber<T> innerSubscriber) {
            synchronized (this) {
                if (this.index.get() == ((InnerSubscriber) innerSubscriber).f67621id) {
                    this.queue.offer(innerSubscriber, this.f67622nl.next(t));
                    drain();
                }
            }
        }

        void error(Throwable th, long j) {
            boolean z;
            synchronized (this) {
                if (this.index.get() == j) {
                    z = updateError(th);
                    this.innerActive = false;
                    this.producer = null;
                } else {
                    z = true;
                }
            }
            if (z) {
                drain();
            } else {
                pluginError(th);
            }
        }

        void complete(long j) {
            synchronized (this) {
                if (this.index.get() == j) {
                    this.innerActive = false;
                    this.producer = null;
                    drain();
                }
            }
        }

        void pluginError(Throwable th) {
            RxJavaHooks.onError(th);
        }

        void innerProducer(Producer producer, long j) {
            synchronized (this) {
                if (this.index.get() == j) {
                    long j2 = this.requested;
                    this.producer = producer;
                    producer.request(j2);
                }
            }
        }

        void childRequested(long j) {
            Producer producer;
            synchronized (this) {
                producer = this.producer;
                this.requested = BackpressureUtils.addCap(this.requested, j);
            }
            if (producer != null) {
                producer.request(j);
            }
            drain();
        }

        void drain() {
            synchronized (this) {
                if (this.emitting) {
                    this.missed = true;
                    return;
                }
                this.emitting = true;
                boolean z = this.innerActive;
                long j = this.requested;
                Throwable th = this.error;
                if (!(th == null || th == TERMINAL_ERROR || this.delayError)) {
                    this.error = TERMINAL_ERROR;
                }
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.queue;
                AtomicLong atomicLong = this.index;
                Subscriber<? super T> subscriber = this.child;
                long j2 = j;
                Throwable th2 = th;
                boolean z2 = this.mainDone;
                while (true) {
                    long j3 = 0;
                    while (j3 != j2) {
                        if (!subscriber.isUnsubscribed()) {
                            boolean isEmpty = spscLinkedArrayQueue.isEmpty();
                            if (!checkTerminated(z2, z, th2, spscLinkedArrayQueue, subscriber, isEmpty)) {
                                if (isEmpty) {
                                    break;
                                }
                                Object obj = (T) this.f67622nl.getValue(spscLinkedArrayQueue.poll());
                                if (atomicLong.get() == ((InnerSubscriber) spscLinkedArrayQueue.poll()).f67621id) {
                                    subscriber.onNext(obj);
                                    j3++;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    if (j3 == j2) {
                        if (!subscriber.isUnsubscribed()) {
                            if (checkTerminated(this.mainDone, z, th2, spscLinkedArrayQueue, subscriber, spscLinkedArrayQueue.isEmpty())) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    synchronized (this) {
                        long j4 = this.requested;
                        if (j4 != Long.MAX_VALUE) {
                            long j5 = j4 - j3;
                            this.requested = j5;
                            j2 = j5;
                        } else {
                            j2 = j4;
                        }
                        if (!this.missed) {
                            this.emitting = false;
                            return;
                        }
                        this.missed = false;
                        z2 = this.mainDone;
                        z = this.innerActive;
                        th2 = this.error;
                        if (!(th2 == null || th2 == TERMINAL_ERROR || this.delayError)) {
                            this.error = TERMINAL_ERROR;
                        }
                    }
                }
            }
        }

        protected boolean checkTerminated(boolean z, boolean z2, Throwable th, SpscLinkedArrayQueue<Object> spscLinkedArrayQueue, Subscriber<? super T> subscriber, boolean z3) {
            if (this.delayError) {
                if (!z || z2 || !z3) {
                    return false;
                }
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onCompleted();
                }
                return true;
            } else if (th != null) {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th);
                return true;
            } else if (!z || z2 || !z3) {
                return false;
            } else {
                subscriber.onCompleted();
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class InnerSubscriber<T> extends Subscriber<T> {

        /* renamed from: id */
        private final long f67621id;
        private final SwitchSubscriber<T> parent;

        InnerSubscriber(long j, SwitchSubscriber<T> switchSubscriber) {
            this.f67621id = j;
            this.parent = switchSubscriber;
        }

        @Override // rxc.Subscriber
        public void setProducer(Producer producer) {
            this.parent.innerProducer(producer, this.f67621id);
        }

        @Override // rxc.Observer
        public void onNext(T t) {
            this.parent.emit(t, this);
        }

        @Override // rxc.Observer
        public void onError(Throwable th) {
            this.parent.error(th, this.f67621id);
        }

        @Override // rxc.Observer
        public void onCompleted() {
            this.parent.complete(this.f67621id);
        }
    }
}
