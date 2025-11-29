package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableMergeWithMaybe<T> extends AbstractFlowableWithUpstream<T, T> {
    final MaybeSource<? extends T> other;

    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
        static final int OTHER_STATE_HAS_VALUE = 1;
        private static final long serialVersionUID = -4592979584110982903L;
        volatile boolean cancelled;
        int consumed;
        final Subscriber<? super T> downstream;
        long emitted;
        final AtomicThrowable error = new AtomicThrowable();
        final int limit;
        volatile boolean mainDone;
        final AtomicReference<Subscription> mainSubscription = new AtomicReference();
        final OtherObserver<T> otherObserver = new OtherObserver(this);
        volatile int otherState;
        final int prefetch = Flowable.bufferSize();
        volatile SimplePlainQueue<T> queue;
        final AtomicLong requested = new AtomicLong();
        T singleItem;

        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<T> parent;

            OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.parent = mergeWithObserver;
            }

            public void onSubscribe(Disposable disposable) {
                DisposableHelper.setOnce(this, disposable);
            }

            public void onSuccess(T t) {
                this.parent.otherSuccess(t);
            }

            public void onError(Throwable th) {
                this.parent.otherError(th);
            }

            public void onComplete() {
                this.parent.otherComplete();
            }
        }

        MergeWithObserver(Subscriber<? super T> subscriber) {
            this.downstream = subscriber;
            subscriber = this.prefetch;
            this.limit = subscriber - (subscriber >> 2);
        }

        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this.mainSubscription, subscription, (long) this.prefetch);
        }

        public void onNext(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.emitted;
                if (this.requested.get() != j) {
                    SimpleQueue simpleQueue = this.queue;
                    if (simpleQueue != null) {
                        if (!simpleQueue.isEmpty()) {
                            simpleQueue.offer(t);
                        }
                    }
                    this.emitted = j + 1;
                    this.downstream.onNext(t);
                    t = this.consumed + 1;
                    if (t == this.limit) {
                        this.consumed = 0;
                        ((Subscription) this.mainSubscription.get()).request((long) t);
                    } else {
                        this.consumed = t;
                    }
                } else {
                    getOrCreateQueue().offer(t);
                }
                if (decrementAndGet() == null) {
                    return;
                }
            }
            getOrCreateQueue().offer(t);
            if (getAndIncrement() != null) {
                return;
            }
            drainLoop();
        }

        public void onError(Throwable th) {
            if (this.error.addThrowable(th)) {
                SubscriptionHelper.cancel(this.mainSubscription);
                drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        public void onComplete() {
            this.mainDone = true;
            drain();
        }

        public void request(long j) {
            BackpressureHelper.add(this.requested, j);
            drain();
        }

        public void cancel() {
            this.cancelled = true;
            SubscriptionHelper.cancel(this.mainSubscription);
            DisposableHelper.dispose(this.otherObserver);
            if (getAndIncrement() == 0) {
                this.queue = null;
                this.singleItem = null;
            }
        }

        void otherSuccess(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.emitted;
                if (this.requested.get() != j) {
                    this.emitted = j + 1;
                    this.downstream.onNext(t);
                    this.otherState = 2;
                } else {
                    this.singleItem = t;
                    this.otherState = 1;
                    if (decrementAndGet() == null) {
                        return;
                    }
                }
            }
            this.singleItem = t;
            this.otherState = 1;
            if (getAndIncrement() != null) {
                return;
            }
            drainLoop();
        }

        void otherError(Throwable th) {
            if (this.error.addThrowable(th)) {
                SubscriptionHelper.cancel(this.mainSubscription);
                drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        void otherComplete() {
            this.otherState = 2;
            drain();
        }

        SimplePlainQueue<T> getOrCreateQueue() {
            SimplePlainQueue<T> simplePlainQueue = this.queue;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            simplePlainQueue = new SpscArrayQueue(Flowable.bufferSize());
            this.queue = simplePlainQueue;
            return simplePlainQueue;
        }

        void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        void drainLoop() {
            Subscriber subscriber = this.downstream;
            long j = this.emitted;
            int i = this.consumed;
            int i2 = this.limit;
            int i3 = 1;
            long j2 = j;
            int i4 = 1;
            while (true) {
                boolean z;
                long j3 = r0.requested.get();
                while (j2 != j3) {
                    if (r0.cancelled) {
                        r0.singleItem = null;
                        r0.queue = null;
                        return;
                    } else if (r0.error.get() != null) {
                        r0.singleItem = null;
                        r0.queue = null;
                        subscriber.onError(r0.error.terminate());
                        return;
                    } else {
                        int i5 = r0.otherState;
                        if (i5 == i3) {
                            Object obj = r0.singleItem;
                            r0.singleItem = null;
                            r0.otherState = 2;
                            subscriber.onNext(obj);
                            j2++;
                        } else {
                            z = r0.mainDone;
                            SimplePlainQueue simplePlainQueue = r0.queue;
                            Object poll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                            Object obj2 = poll == null ? 1 : null;
                            if (z && obj2 != null && i5 == 2) {
                                r0.queue = null;
                                subscriber.onComplete();
                                return;
                            } else if (obj2 != null) {
                                break;
                            } else {
                                subscriber.onNext(poll);
                                j2++;
                                i++;
                                if (i == i2) {
                                    ((Subscription) r0.mainSubscription.get()).request((long) i2);
                                    i = 0;
                                }
                                i3 = 1;
                            }
                        }
                    }
                }
                if (j2 == j3) {
                    if (r0.cancelled) {
                        r0.singleItem = null;
                        r0.queue = null;
                        return;
                    } else if (r0.error.get() != null) {
                        r0.singleItem = null;
                        r0.queue = null;
                        subscriber.onError(r0.error.terminate());
                        return;
                    } else {
                        Object obj3;
                        z = r0.mainDone;
                        SimpleQueue simpleQueue = r0.queue;
                        if (simpleQueue != null) {
                            if (!simpleQueue.isEmpty()) {
                                obj3 = null;
                                if (z && r16 != null && r0.otherState == 2) {
                                    r0.queue = null;
                                    subscriber.onComplete();
                                    return;
                                }
                            }
                        }
                        obj3 = 1;
                        r0.queue = null;
                        subscriber.onComplete();
                        return;
                    }
                }
                r0.emitted = j2;
                r0.consumed = i;
                i4 = addAndGet(-i4);
                if (i4 != 0) {
                    i3 = 1;
                } else {
                    return;
                }
            }
        }
    }

    public FlowableMergeWithMaybe(Flowable<T> flowable, MaybeSource<? extends T> maybeSource) {
        super(flowable);
        this.other = maybeSource;
    }

    protected void subscribeActual(Subscriber<? super T> subscriber) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(subscriber);
        subscriber.onSubscribe(mergeWithObserver);
        this.source.subscribe(mergeWithObserver);
        this.other.subscribe(mergeWithObserver.otherObserver);
    }
}
