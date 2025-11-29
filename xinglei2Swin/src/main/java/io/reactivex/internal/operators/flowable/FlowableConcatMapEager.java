package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapEager<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;

    static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, InnerQueuedSubscriberSupport<R> {
        private static final long serialVersionUID = -4255299542215038287L;
        volatile boolean cancelled;
        volatile InnerQueuedSubscriber<R> current;
        volatile boolean done;
        final Subscriber<? super R> downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final int maxConcurrency;
        final int prefetch;
        final AtomicLong requested = new AtomicLong();
        final SpscLinkedArrayQueue<InnerQueuedSubscriber<R>> subscribers;
        Subscription upstream;

        ConcatMapEagerDelayErrorSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.downstream = subscriber;
            this.mapper = function;
            this.maxConcurrency = i;
            this.prefetch = i2;
            this.errorMode = errorMode;
            this.subscribers = new SpscLinkedArrayQueue(Math.min(i2, i));
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                int i = this.maxConcurrency;
                subscription.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i);
            }
        }

        public void onNext(T t) {
            try {
                Publisher publisher = (Publisher) ObjectHelper.requireNonNull(this.mapper.apply(t), "The mapper returned a null Publisher");
                Object innerQueuedSubscriber = new InnerQueuedSubscriber(this, this.prefetch);
                if (!this.cancelled) {
                    this.subscribers.offer(innerQueuedSubscriber);
                    publisher.subscribe(innerQueuedSubscriber);
                    if (this.cancelled != null) {
                        innerQueuedSubscriber.cancel();
                        drainAndCancel();
                    }
                }
            } catch (T t2) {
                Exceptions.throwIfFatal(t2);
                this.upstream.cancel();
                onError(t2);
            }
        }

        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                drainAndCancel();
            }
        }

        void drainAndCancel() {
            if (getAndIncrement() == 0) {
                do {
                    cancelAll();
                } while (decrementAndGet() != 0);
            }
        }

        void cancelAll() {
            while (true) {
                InnerQueuedSubscriber innerQueuedSubscriber = (InnerQueuedSubscriber) this.subscribers.poll();
                if (innerQueuedSubscriber != null) {
                    innerQueuedSubscriber.cancel();
                } else {
                    return;
                }
            }
        }

        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.add(this.requested, j);
                drain();
            }
        }

        public void innerNext(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r) {
            if (innerQueuedSubscriber.queue().offer(r) != null) {
                drain();
                return;
            }
            innerQueuedSubscriber.cancel();
            innerError(innerQueuedSubscriber, new MissingBackpressureException());
        }

        public void innerError(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th) {
            if (this.errors.addThrowable(th)) {
                innerQueuedSubscriber.setDone();
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        public void innerComplete(InnerQueuedSubscriber<R> innerQueuedSubscriber) {
            innerQueuedSubscriber.setDone();
            drain();
        }

        public void drain() {
            AtomicInteger atomicInteger = this;
            if (getAndIncrement() == 0) {
                InnerQueuedSubscriber innerQueuedSubscriber = atomicInteger.current;
                Subscriber subscriber = atomicInteger.downstream;
                ErrorMode errorMode = atomicInteger.errorMode;
                int i = 1;
                while (true) {
                    InnerQueuedSubscriber innerQueuedSubscriber2;
                    int i2;
                    long j;
                    Object obj;
                    long j2 = atomicInteger.requested.get();
                    if (innerQueuedSubscriber != null) {
                        innerQueuedSubscriber2 = innerQueuedSubscriber;
                    } else if (errorMode == ErrorMode.END || ((Throwable) atomicInteger.errors.get()) == null) {
                        innerQueuedSubscriber2 = (InnerQueuedSubscriber) atomicInteger.subscribers.poll();
                        if (atomicInteger.done && innerQueuedSubscriber2 == null) {
                            break;
                        } else if (innerQueuedSubscriber2 != null) {
                            atomicInteger.current = innerQueuedSubscriber2;
                        }
                    } else {
                        cancelAll();
                        subscriber.onError(atomicInteger.errors.terminate());
                        return;
                    }
                    if (innerQueuedSubscriber2 != null) {
                        SimpleQueue queue = innerQueuedSubscriber2.queue();
                        if (queue != null) {
                            boolean isDone;
                            i2 = i;
                            j = 0;
                            while (j != j2) {
                                if (atomicInteger.cancelled) {
                                    cancelAll();
                                    return;
                                } else if (errorMode != ErrorMode.IMMEDIATE || ((Throwable) atomicInteger.errors.get()) == null) {
                                    isDone = innerQueuedSubscriber2.isDone();
                                    try {
                                        Object poll = queue.poll();
                                        Object obj2 = poll == null ? 1 : null;
                                        if (isDone && obj2 != null) {
                                            atomicInteger.current = null;
                                            atomicInteger.upstream.request(1);
                                            innerQueuedSubscriber2 = null;
                                            obj = 1;
                                            break;
                                        } else if (obj2 != null) {
                                            break;
                                        } else {
                                            subscriber.onNext(poll);
                                            j++;
                                            innerQueuedSubscriber2.requestOne();
                                        }
                                    } catch (Throwable th) {
                                        Throwable th2 = th;
                                        Exceptions.throwIfFatal(th2);
                                        atomicInteger.current = null;
                                        innerQueuedSubscriber2.cancel();
                                        cancelAll();
                                        subscriber.onError(th2);
                                        return;
                                    }
                                } else {
                                    atomicInteger.current = null;
                                    innerQueuedSubscriber2.cancel();
                                    cancelAll();
                                    subscriber.onError(atomicInteger.errors.terminate());
                                    return;
                                }
                            }
                            obj = null;
                            if (j == j2) {
                                if (atomicInteger.cancelled) {
                                    cancelAll();
                                    return;
                                } else if (errorMode != ErrorMode.IMMEDIATE || ((Throwable) atomicInteger.errors.get()) == null) {
                                    isDone = innerQueuedSubscriber2.isDone();
                                    boolean isEmpty = queue.isEmpty();
                                    if (isDone && isEmpty) {
                                        atomicInteger.current = null;
                                        atomicInteger.upstream.request(1);
                                        innerQueuedSubscriber = null;
                                        obj = 1;
                                        if (!(j == 0 || j2 == Long.MAX_VALUE)) {
                                            atomicInteger.requested.addAndGet(-j);
                                        }
                                        if (obj != null) {
                                            i = i2;
                                        } else {
                                            i = addAndGet(-i2);
                                            if (i != 0) {
                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    atomicInteger.current = null;
                                    innerQueuedSubscriber2.cancel();
                                    cancelAll();
                                    subscriber.onError(atomicInteger.errors.terminate());
                                    return;
                                }
                            }
                            innerQueuedSubscriber = innerQueuedSubscriber2;
                            atomicInteger.requested.addAndGet(-j);
                            if (obj != null) {
                                i = addAndGet(-i2);
                                if (i != 0) {
                                    return;
                                }
                            } else {
                                i = i2;
                            }
                        }
                    }
                    i2 = i;
                    innerQueuedSubscriber = innerQueuedSubscriber2;
                    j = 0;
                    obj = null;
                    atomicInteger.requested.addAndGet(-j);
                    if (obj != null) {
                        i = i2;
                    } else {
                        i = addAndGet(-i2);
                        if (i != 0) {
                            return;
                        }
                    }
                }
                Throwable th3 = atomicInteger.errors.terminate();
                if (th3 != null) {
                    subscriber.onError(th3);
                } else {
                    subscriber.onComplete();
                }
            }
        }
    }

    public FlowableConcatMapEager(Flowable<T> flowable, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
        super(flowable);
        this.mapper = function;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode;
    }

    protected void subscribeActual(Subscriber<? super R> subscriber) {
        this.source.subscribe(new ConcatMapEagerDelayErrorSubscriber(subscriber, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode));
    }
}
