package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableFlatMap<T, U> extends AbstractFlowableWithUpstream<T, U> {
    final int bufferSize;
    final boolean delayErrors;
    final Function<? super T, ? extends Publisher<? extends U>> mapper;
    final int maxConcurrency;

    static final class InnerSubscriber<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<U>, Disposable {
        private static final long serialVersionUID = -4606175640614850599L;
        final int bufferSize;
        volatile boolean done;
        int fusionMode;
        final long id;
        final int limit = (this.bufferSize >> 2);
        final MergeSubscriber<T, U> parent;
        long produced;
        volatile SimpleQueue<U> queue;

        InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, long j) {
            this.id = j;
            this.parent = mergeSubscriber;
            this.bufferSize = mergeSubscriber.bufferSize;
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int requestFusion = queueSubscription.requestFusion(7);
                    if (requestFusion == 1) {
                        this.fusionMode = requestFusion;
                        this.queue = queueSubscription;
                        this.done = true;
                        this.parent.drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.fusionMode = requestFusion;
                        this.queue = queueSubscription;
                    }
                }
                subscription.request((long) this.bufferSize);
            }
        }

        public void onNext(U u) {
            if (this.fusionMode != 2) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        public void onError(Throwable th) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.innerError(this, th);
        }

        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        void requestMore(long j) {
            if (this.fusionMode != 1) {
                long j2 = this.produced + j;
                if (j2 >= ((long) this.limit)) {
                    this.produced = 0;
                    ((Subscription) get()).request(j2);
                    return;
                }
                this.produced = j2;
            }
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }
    }

    static final class MergeSubscriber<T, U> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        static final InnerSubscriber<?, ?>[] CANCELLED = new InnerSubscriber[0];
        static final InnerSubscriber<?, ?>[] EMPTY = new InnerSubscriber[0];
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Subscriber<? super U> downstream;
        final AtomicThrowable errs = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final Function<? super T, ? extends Publisher<? extends U>> mapper;
        final int maxConcurrency;
        volatile SimplePlainQueue<U> queue;
        final AtomicLong requested = new AtomicLong();
        int scalarEmitted;
        final int scalarLimit;
        final AtomicReference<InnerSubscriber<?, ?>[]> subscribers = new AtomicReference();
        long uniqueId;
        Subscription upstream;

        MergeSubscriber(Subscriber<? super U> subscriber, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
            this.downstream = subscriber;
            this.mapper = function;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            this.scalarLimit = Math.max(1, i >> 1);
            this.subscribers.lazySet(EMPTY);
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                if (!this.cancelled) {
                    int i = this.maxConcurrency;
                    if (i == Integer.MAX_VALUE) {
                        subscription.request(Long.MAX_VALUE);
                    } else {
                        subscription.request((long) i);
                    }
                }
            }
        }

        public void onNext(T t) {
            if (!this.done) {
                try {
                    Publisher publisher = (Publisher) ObjectHelper.requireNonNull(this.mapper.apply(t), "The mapper returned a null Publisher");
                    if (publisher instanceof Callable) {
                        try {
                            t = ((Callable) publisher).call();
                            if (t != null) {
                                tryEmitScalar(t);
                            } else if (this.maxConcurrency != 2147483647 && this.cancelled == null) {
                                t = this.scalarEmitted + 1;
                                this.scalarEmitted = t;
                                T t2 = this.scalarLimit;
                                if (t == t2) {
                                    this.scalarEmitted = null;
                                    this.upstream.request((long) t2);
                                }
                            }
                        } catch (T t3) {
                            Exceptions.throwIfFatal(t3);
                            this.errs.addThrowable(t3);
                            drain();
                            return;
                        }
                    }
                    long j = this.uniqueId;
                    this.uniqueId = 1 + j;
                    Subscriber innerSubscriber = new InnerSubscriber(this, j);
                    if (addInner(innerSubscriber)) {
                        publisher.subscribe(innerSubscriber);
                    }
                } catch (T t32) {
                    Exceptions.throwIfFatal(t32);
                    this.upstream.cancel();
                    onError(t32);
                }
            }
        }

        boolean addInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            Object obj;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                if (innerSubscriberArr == CANCELLED) {
                    innerSubscriber.dispose();
                    return false;
                }
                int length = innerSubscriberArr.length;
                obj = new InnerSubscriber[(length + 1)];
                System.arraycopy(innerSubscriberArr, 0, obj, 0, length);
                obj[length] = innerSubscriber;
            } while (!this.subscribers.compareAndSet(innerSubscriberArr, obj));
            return true;
        }

        void removeInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            Object obj;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (length != 0) {
                    int i = -1;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (innerSubscriberArr[i2] == innerSubscriber) {
                            i = i2;
                            break;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            obj = EMPTY;
                        } else {
                            Object obj2 = new InnerSubscriber[(length - 1)];
                            System.arraycopy(innerSubscriberArr, 0, obj2, 0, i);
                            System.arraycopy(innerSubscriberArr, i + 1, obj2, i, (length - i) - 1);
                            obj = obj2;
                        }
                    } else {
                        return;
                    }
                }
                return;
            } while (!this.subscribers.compareAndSet(innerSubscriberArr, obj));
        }

        SimpleQueue<U> getMainQueue() {
            SimpleQueue<U> simpleQueue = this.queue;
            if (simpleQueue == null) {
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    simpleQueue = new SpscLinkedArrayQueue(this.bufferSize);
                } else {
                    simpleQueue = new SpscArrayQueue(i);
                }
                this.queue = simpleQueue;
            }
            return simpleQueue;
        }

        void tryEmitScalar(U u) {
            String str = "Scalar queue full?!";
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.requested.get();
                SimpleQueue simpleQueue = this.queue;
                if (j == 0 || !(simpleQueue == null || simpleQueue.isEmpty())) {
                    if (simpleQueue == null) {
                        simpleQueue = getMainQueue();
                    }
                    if (simpleQueue.offer(u) == null) {
                        onError(new IllegalStateException(str));
                        return;
                    }
                }
                this.downstream.onNext(u);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                if (this.maxConcurrency != 2147483647 && this.cancelled == null) {
                    u = this.scalarEmitted + 1;
                    this.scalarEmitted = u;
                    U u2 = this.scalarLimit;
                    if (u == u2) {
                        this.scalarEmitted = 0;
                        this.upstream.request((long) u2);
                    }
                }
                if (decrementAndGet() == null) {
                    return;
                }
            } else if (getMainQueue().offer(u) == null) {
                onError(new IllegalStateException(str));
                return;
            } else if (getAndIncrement() != null) {
                return;
            }
            drainLoop();
        }

        SimpleQueue<U> getInnerQueue(InnerSubscriber<T, U> innerSubscriber) {
            SimpleQueue<U> simpleQueue = innerSubscriber.queue;
            if (simpleQueue != null) {
                return simpleQueue;
            }
            simpleQueue = new SpscArrayQueue(this.bufferSize);
            innerSubscriber.queue = simpleQueue;
            return simpleQueue;
        }

        void tryEmit(U u, InnerSubscriber<T, U> innerSubscriber) {
            String str = "Inner queue full?!";
            SimpleQueue simpleQueue;
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.requested.get();
                simpleQueue = innerSubscriber.queue;
                if (j == 0 || !(simpleQueue == null || simpleQueue.isEmpty())) {
                    if (simpleQueue == null) {
                        simpleQueue = getInnerQueue(innerSubscriber);
                    }
                    if (simpleQueue.offer(u) == null) {
                        onError(new MissingBackpressureException(str));
                        return;
                    }
                }
                this.downstream.onNext(u);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                innerSubscriber.requestMore(1);
                if (decrementAndGet() == null) {
                    return;
                }
            }
            simpleQueue = innerSubscriber.queue;
            if (simpleQueue == null) {
                simpleQueue = new SpscArrayQueue(this.bufferSize);
                innerSubscriber.queue = simpleQueue;
            }
            if (simpleQueue.offer(u) == null) {
                onError(new MissingBackpressureException(str));
                return;
            } else if (getAndIncrement() != null) {
                return;
            }
            drainLoop();
        }

        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.onError(th);
                return;
            }
            if (this.errs.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.onError(th);
            }
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.add(this.requested, j);
                drain();
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                disposeAll();
                if (getAndIncrement() == 0) {
                    SimpleQueue simpleQueue = this.queue;
                    if (simpleQueue != null) {
                        simpleQueue.clear();
                    }
                }
            }
        }

        void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        void drainLoop() {
            Subscriber subscriber = this.downstream;
            int i = 1;
            while (!checkTerminate()) {
                SimplePlainQueue simplePlainQueue = r1.queue;
                long j = r1.requested.get();
                Object obj = j == Long.MAX_VALUE ? 1 : null;
                long j2 = 0;
                long j3 = 0;
                if (simplePlainQueue != null) {
                    while (true) {
                        long j4 = 0;
                        Object obj2 = null;
                        while (j != 0) {
                            Object poll = simplePlainQueue.poll();
                            if (!checkTerminate()) {
                                if (poll == null) {
                                    obj2 = poll;
                                    break;
                                }
                                subscriber.onNext(poll);
                                j3++;
                                j4++;
                                j--;
                                obj2 = poll;
                            } else {
                                return;
                            }
                        }
                        if (j4 != 0) {
                            if (obj != null) {
                                j = Long.MAX_VALUE;
                            } else {
                                j = r1.requested.addAndGet(-j4);
                            }
                        }
                        if (j == 0) {
                            break;
                        } else if (obj2 == null) {
                            break;
                        }
                    }
                }
                boolean z = r1.done;
                SimpleQueue simpleQueue = r1.queue;
                InnerSubscriber[] innerSubscriberArr = (InnerSubscriber[]) r1.subscribers.get();
                int length = innerSubscriberArr.length;
                Throwable terminate;
                if (z && ((simpleQueue == null || simpleQueue.isEmpty()) && length == 0)) {
                    terminate = r1.errs.terminate();
                    if (terminate != ExceptionHelper.TERMINATED) {
                        if (terminate == null) {
                            subscriber.onComplete();
                        } else {
                            subscriber.onError(terminate);
                        }
                    }
                    return;
                }
                long j5;
                Object obj3;
                int i2 = i;
                if (length != 0) {
                    InnerSubscriber[] innerSubscriberArr2;
                    j5 = r1.lastId;
                    int i3 = r1.lastIndex;
                    if (length <= i3 || innerSubscriberArr[i3].id != j5) {
                        if (length <= i3) {
                            i3 = 0;
                        }
                        int i4 = i3;
                        for (i3 = 0; i3 < length; i3++) {
                            if (innerSubscriberArr[i4].id == j5) {
                                break;
                            }
                            i4++;
                            if (i4 == length) {
                                i4 = 0;
                            }
                        }
                        r1.lastIndex = i4;
                        r1.lastId = innerSubscriberArr[i4].id;
                        i3 = i4;
                    }
                    i = i3;
                    obj3 = null;
                    int i5 = 0;
                    while (i5 < length) {
                        if (!checkTerminate()) {
                            InnerSubscriber innerSubscriber = innerSubscriberArr[i];
                            Object obj4 = null;
                            while (!checkTerminate()) {
                                int i6;
                                SimpleQueue simpleQueue2 = innerSubscriber.queue;
                                if (simpleQueue2 == null) {
                                    innerSubscriberArr2 = innerSubscriberArr;
                                    i6 = length;
                                } else {
                                    i6 = length;
                                    Object obj5 = obj4;
                                    innerSubscriberArr2 = innerSubscriberArr;
                                    long j6 = j2;
                                    while (j != j2) {
                                        try {
                                            Object poll2 = simpleQueue2.poll();
                                            if (poll2 == null) {
                                                obj5 = poll2;
                                                j2 = 0;
                                                break;
                                            }
                                            subscriber.onNext(poll2);
                                            if (!checkTerminate()) {
                                                j--;
                                                j6++;
                                                obj5 = poll2;
                                                j2 = 0;
                                            } else {
                                                return;
                                            }
                                        } catch (Throwable terminate2) {
                                            Throwable th = terminate2;
                                            Exceptions.throwIfFatal(th);
                                            innerSubscriber.dispose();
                                            r1.errs.addThrowable(th);
                                            if (!r1.delayErrors) {
                                                r1.upstream.cancel();
                                            }
                                            if (!checkTerminate()) {
                                                removeInner(innerSubscriber);
                                                i5++;
                                                obj3 = 1;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                    if (j6 != j2) {
                                        j = obj == null ? r1.requested.addAndGet(-j6) : Long.MAX_VALUE;
                                        innerSubscriber.requestMore(j6);
                                        j6 = 0;
                                    } else {
                                        j6 = j2;
                                    }
                                    if (j != j6) {
                                        if (obj5 != null) {
                                            innerSubscriberArr = innerSubscriberArr2;
                                            length = i6;
                                            obj4 = obj5;
                                            j2 = 0;
                                        }
                                    }
                                }
                                boolean z2 = innerSubscriber.done;
                                SimpleQueue simpleQueue3 = innerSubscriber.queue;
                                if (z2 && (simpleQueue3 == null || simpleQueue3.isEmpty())) {
                                    removeInner(innerSubscriber);
                                    if (!checkTerminate()) {
                                        j3++;
                                        obj3 = 1;
                                    } else {
                                        return;
                                    }
                                }
                                if (j == 0) {
                                    break;
                                }
                                length = i + 1;
                                i = length == i6 ? 0 : length;
                                i5++;
                                innerSubscriberArr = innerSubscriberArr2;
                                length = i6;
                                j2 = 0;
                            }
                            return;
                        }
                        return;
                    }
                    innerSubscriberArr2 = innerSubscriberArr;
                    r1.lastIndex = i;
                    r1.lastId = innerSubscriberArr2[i].id;
                    j5 = j3;
                    j = 0;
                } else {
                    j = 0;
                    j5 = j3;
                    obj3 = null;
                }
                if (!(j5 == j || r1.cancelled)) {
                    r1.upstream.request(j5);
                }
                if (obj3 != null) {
                    i = i2;
                } else {
                    i = addAndGet(-i2);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }

        boolean checkTerminate() {
            if (this.cancelled) {
                clearScalarQueue();
                return true;
            } else if (this.delayErrors || this.errs.get() == null) {
                return false;
            } else {
                clearScalarQueue();
                Throwable terminate = this.errs.terminate();
                if (terminate != ExceptionHelper.TERMINATED) {
                    this.downstream.onError(terminate);
                }
                return true;
            }
        }

        void clearScalarQueue() {
            SimpleQueue simpleQueue = this.queue;
            if (simpleQueue != null) {
                simpleQueue.clear();
            }
        }

        void disposeAll() {
            Object obj = (InnerSubscriber[]) this.subscribers.get();
            Object obj2 = CANCELLED;
            if (obj != obj2) {
                InnerSubscriber[] innerSubscriberArr = (InnerSubscriber[]) this.subscribers.getAndSet(obj2);
                if (innerSubscriberArr != CANCELLED) {
                    for (InnerSubscriber dispose : innerSubscriberArr) {
                        dispose.dispose();
                    }
                    Throwable terminate = this.errs.terminate();
                    if (terminate != null && terminate != ExceptionHelper.TERMINATED) {
                        RxJavaPlugins.onError(terminate);
                    }
                }
            }
        }

        void innerError(InnerSubscriber<T, U> innerSubscriber, Throwable th) {
            if (this.errs.addThrowable(th)) {
                innerSubscriber.done = true;
                if (this.delayErrors == null) {
                    this.upstream.cancel();
                    for (InnerSubscriber dispose : (InnerSubscriber[]) this.subscribers.getAndSet(CANCELLED)) {
                        dispose.dispose();
                    }
                }
                drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }
    }

    public FlowableFlatMap(Flowable<T> flowable, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
        super(flowable);
        this.mapper = function;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
    }

    protected void subscribeActual(Subscriber<? super U> subscriber) {
        if (!FlowableScalarXMap.tryScalarXMapSubscribe(this.source, subscriber, this.mapper)) {
            this.source.subscribe(subscribe(subscriber, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
        }
    }

    public static <T, U> FlowableSubscriber<T> subscribe(Subscriber<? super U> subscriber, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
        return new MergeSubscriber(subscriber, function, z, i, i2);
    }
}
