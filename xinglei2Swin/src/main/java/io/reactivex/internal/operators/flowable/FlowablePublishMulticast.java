package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowablePublishMulticast<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final boolean delayError;
    final int prefetch;
    final Function<? super Flowable<T>, ? extends Publisher<? extends R>> selector;

    static final class MulticastProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>, Disposable {
        static final MulticastSubscription[] EMPTY = new MulticastSubscription[0];
        static final MulticastSubscription[] TERMINATED = new MulticastSubscription[0];
        int consumed;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        final int prefetch;
        volatile SimpleQueue<T> queue;
        int sourceMode;
        final AtomicReference<MulticastSubscription<T>[]> subscribers = new AtomicReference(EMPTY);
        final AtomicReference<Subscription> upstream = new AtomicReference();
        final AtomicInteger wip = new AtomicInteger();

        MulticastProcessor(int i, boolean z) {
            this.prefetch = i;
            this.limit = i - (i >> 2);
            this.delayError = z;
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this.upstream, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int requestFusion = queueSubscription.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = queueSubscription;
                        this.done = true;
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = queueSubscription;
                        QueueDrainHelper.request(subscription, this.prefetch);
                        return;
                    }
                }
                this.queue = QueueDrainHelper.createQueue(this.prefetch);
                QueueDrainHelper.request(subscription, this.prefetch);
            }
        }

        public void dispose() {
            SubscriptionHelper.cancel(this.upstream);
            if (this.wip.getAndIncrement() == 0) {
                SimpleQueue simpleQueue = this.queue;
                if (simpleQueue != null) {
                    simpleQueue.clear();
                }
            }
        }

        public boolean isDisposed() {
            return SubscriptionHelper.isCancelled((Subscription) this.upstream.get());
        }

        public void onNext(T t) {
            if (!this.done) {
                if (this.sourceMode == 0 && this.queue.offer(t) == null) {
                    ((Subscription) this.upstream.get()).cancel();
                    onError(new MissingBackpressureException());
                    return;
                }
                drain();
            }
        }

        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.onError(th);
                return;
            }
            this.error = th;
            this.done = true;
            drain();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        boolean add(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription[] multicastSubscriptionArr;
            Object obj;
            do {
                multicastSubscriptionArr = (MulticastSubscription[]) this.subscribers.get();
                if (multicastSubscriptionArr == TERMINATED) {
                    return false;
                }
                int length = multicastSubscriptionArr.length;
                obj = new MulticastSubscription[(length + 1)];
                System.arraycopy(multicastSubscriptionArr, 0, obj, 0, length);
                obj[length] = multicastSubscription;
            } while (!this.subscribers.compareAndSet(multicastSubscriptionArr, obj));
            return true;
        }

        void remove(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription[] multicastSubscriptionArr;
            Object obj;
            do {
                multicastSubscriptionArr = (MulticastSubscription[]) this.subscribers.get();
                int length = multicastSubscriptionArr.length;
                if (length != 0) {
                    int i = -1;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (multicastSubscriptionArr[i2] == multicastSubscription) {
                            i = i2;
                            break;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            obj = EMPTY;
                        } else {
                            Object obj2 = new MulticastSubscription[(length - 1)];
                            System.arraycopy(multicastSubscriptionArr, 0, obj2, 0, i);
                            System.arraycopy(multicastSubscriptionArr, i + 1, obj2, i, (length - i) - 1);
                            obj = obj2;
                        }
                    } else {
                        return;
                    }
                }
                return;
            } while (!this.subscribers.compareAndSet(multicastSubscriptionArr, obj));
        }

        protected void subscribeActual(Subscriber<? super T> subscriber) {
            MulticastSubscription multicastSubscription = new MulticastSubscription(subscriber, this);
            subscriber.onSubscribe(multicastSubscription);
            if (!add(multicastSubscription)) {
                Throwable th = this.error;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
            } else if (multicastSubscription.isCancelled() != null) {
                remove(multicastSubscription);
            } else {
                drain();
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        void drain() {
            /*
            r24 = this;
            r1 = r24;
            r0 = r1.wip;
            r0 = r0.getAndIncrement();
            if (r0 == 0) goto L_0x000b;
        L_0x000a:
            return;
        L_0x000b:
            r0 = r1.queue;
            r2 = r1.consumed;
            r3 = r1.limit;
            r4 = r1.sourceMode;
            r6 = 1;
            if (r4 == r6) goto L_0x0018;
        L_0x0016:
            r4 = 1;
            goto L_0x0019;
        L_0x0018:
            r4 = 0;
        L_0x0019:
            r7 = r1.subscribers;
            r8 = r7.get();
            r8 = (io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastSubscription[]) r8;
            r9 = r2;
            r2 = 1;
        L_0x0023:
            r10 = r8.length;
            if (r0 == 0) goto L_0x012c;
        L_0x0026:
            if (r10 == 0) goto L_0x012c;
        L_0x0028:
            r11 = r8.length;
            r12 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            r14 = r10;
            r15 = r12;
            r10 = 0;
        L_0x0031:
            r17 = -9223372036854775808;
            if (r10 >= r11) goto L_0x0054;
        L_0x0035:
            r5 = r8[r10];
            r19 = r5.get();
            r21 = r7;
            r6 = r5.emitted;
            r19 = r19 - r6;
            r5 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1));
            if (r5 == 0) goto L_0x004c;
        L_0x0045:
            r5 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1));
            if (r5 <= 0) goto L_0x004e;
        L_0x0049:
            r15 = r19;
            goto L_0x004e;
        L_0x004c:
            r14 = r14 + -1;
        L_0x004e:
            r10 = r10 + 1;
            r7 = r21;
            r6 = 1;
            goto L_0x0031;
        L_0x0054:
            r21 = r7;
            r5 = 0;
            if (r14 != 0) goto L_0x005b;
        L_0x005a:
            r15 = r5;
        L_0x005b:
            r7 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1));
            if (r7 == 0) goto L_0x00fa;
        L_0x005f:
            r7 = r24.isDisposed();
            if (r7 == 0) goto L_0x0069;
        L_0x0065:
            r0.clear();
            return;
        L_0x0069:
            r7 = r1.done;
            if (r7 == 0) goto L_0x0079;
        L_0x006d:
            r10 = r1.delayError;
            if (r10 != 0) goto L_0x0079;
        L_0x0071:
            r10 = r1.error;
            if (r10 == 0) goto L_0x0079;
        L_0x0075:
            r1.errorAll(r10);
            return;
        L_0x0079:
            r10 = r0.poll();	 Catch:{ all -> 0x00ec }
            if (r10 != 0) goto L_0x0081;
        L_0x007f:
            r11 = 1;
            goto L_0x0082;
        L_0x0081:
            r11 = 0;
        L_0x0082:
            if (r7 == 0) goto L_0x0092;
        L_0x0084:
            if (r11 == 0) goto L_0x0092;
        L_0x0086:
            r0 = r1.error;
            if (r0 == 0) goto L_0x008e;
        L_0x008a:
            r1.errorAll(r0);
            goto L_0x0091;
        L_0x008e:
            r24.completeAll();
        L_0x0091:
            return;
        L_0x0092:
            if (r11 == 0) goto L_0x0095;
        L_0x0094:
            goto L_0x00fa;
        L_0x0095:
            r7 = r8.length;
            r11 = 0;
            r14 = 0;
        L_0x0098:
            r19 = 1;
            if (r11 >= r7) goto L_0x00c1;
        L_0x009c:
            r5 = r8[r11];
            r22 = r5.get();
            r6 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1));
            if (r6 == 0) goto L_0x00b6;
        L_0x00a6:
            r6 = (r22 > r12 ? 1 : (r22 == r12 ? 0 : -1));
            if (r6 == 0) goto L_0x00b0;
        L_0x00aa:
            r12 = r5.emitted;
            r12 = r12 + r19;
            r5.emitted = r12;
        L_0x00b0:
            r5 = r5.downstream;
            r5.onNext(r10);
            goto L_0x00b7;
        L_0x00b6:
            r14 = 1;
        L_0x00b7:
            r11 = r11 + 1;
            r5 = 0;
            r12 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            goto L_0x0098;
        L_0x00c1:
            r15 = r15 - r19;
            if (r4 == 0) goto L_0x00d6;
        L_0x00c5:
            r9 = r9 + 1;
            if (r9 != r3) goto L_0x00d6;
        L_0x00c9:
            r5 = r1.upstream;
            r5 = r5.get();
            r5 = (org.reactivestreams.Subscription) r5;
            r6 = (long) r3;
            r5.request(r6);
            r9 = 0;
        L_0x00d6:
            r5 = r21.get();
            r5 = (io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastSubscription[]) r5;
            if (r14 != 0) goto L_0x00ea;
        L_0x00de:
            if (r5 == r8) goto L_0x00e1;
        L_0x00e0:
            goto L_0x00ea;
        L_0x00e1:
            r5 = 0;
            r12 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            goto L_0x005b;
        L_0x00ea:
            r8 = r5;
            goto L_0x0145;
        L_0x00ec:
            r0 = move-exception;
            r2 = r0;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r2);
            r0 = r1.upstream;
            io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r0);
            r1.errorAll(r2);
            return;
        L_0x00fa:
            r7 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1));
            if (r7 != 0) goto L_0x012e;
        L_0x00fe:
            r5 = r24.isDisposed();
            if (r5 == 0) goto L_0x0108;
        L_0x0104:
            r0.clear();
            return;
        L_0x0108:
            r5 = r1.done;
            if (r5 == 0) goto L_0x0118;
        L_0x010c:
            r6 = r1.delayError;
            if (r6 != 0) goto L_0x0118;
        L_0x0110:
            r6 = r1.error;
            if (r6 == 0) goto L_0x0118;
        L_0x0114:
            r1.errorAll(r6);
            return;
        L_0x0118:
            if (r5 == 0) goto L_0x012e;
        L_0x011a:
            r5 = r0.isEmpty();
            if (r5 == 0) goto L_0x012e;
        L_0x0120:
            r0 = r1.error;
            if (r0 == 0) goto L_0x0128;
        L_0x0124:
            r1.errorAll(r0);
            goto L_0x012b;
        L_0x0128:
            r24.completeAll();
        L_0x012b:
            return;
        L_0x012c:
            r21 = r7;
        L_0x012e:
            r1.consumed = r9;
            r5 = r1.wip;
            r2 = -r2;
            r2 = r5.addAndGet(r2);
            if (r2 != 0) goto L_0x013a;
        L_0x0139:
            return;
        L_0x013a:
            if (r0 != 0) goto L_0x013e;
        L_0x013c:
            r0 = r1.queue;
        L_0x013e:
            r5 = r21.get();
            r8 = r5;
            r8 = (io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastSubscription[]) r8;
        L_0x0145:
            r7 = r21;
            r6 = 1;
            goto L_0x0023;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastProcessor.drain():void");
        }

        void errorAll(Throwable th) {
            for (AtomicLong atomicLong : (MulticastSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
                if (atomicLong.get() != Long.MIN_VALUE) {
                    atomicLong.downstream.onError(th);
                }
            }
        }

        void completeAll() {
            for (AtomicLong atomicLong : (MulticastSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
                if (atomicLong.get() != Long.MIN_VALUE) {
                    atomicLong.downstream.onComplete();
                }
            }
        }
    }

    static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = 8664815189257569791L;
        final Subscriber<? super T> downstream;
        long emitted;
        final MulticastProcessor<T> parent;

        MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
            this.downstream = subscriber;
            this.parent = multicastProcessor;
        }

        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.addCancel(this, j);
                this.parent.drain();
            }
        }

        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.drain();
            }
        }

        public boolean isCancelled() {
            return get() == Long.MIN_VALUE;
        }
    }

    static final class OutputCanceller<R> implements FlowableSubscriber<R>, Subscription {
        final Subscriber<? super R> downstream;
        final MulticastProcessor<?> processor;
        Subscription upstream;

        OutputCanceller(Subscriber<? super R> subscriber, MulticastProcessor<?> multicastProcessor) {
            this.downstream = subscriber;
            this.processor = multicastProcessor;
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.processor.dispose();
        }

        public void onComplete() {
            this.downstream.onComplete();
            this.processor.dispose();
        }

        public void request(long j) {
            this.upstream.request(j);
        }

        public void cancel() {
            this.upstream.cancel();
            this.processor.dispose();
        }
    }

    public FlowablePublishMulticast(Flowable<T> flowable, Function<? super Flowable<T>, ? extends Publisher<? extends R>> function, int i, boolean z) {
        super(flowable);
        this.selector = function;
        this.prefetch = i;
        this.delayError = z;
    }

    protected void subscribeActual(Subscriber<? super R> subscriber) {
        FlowableSubscriber multicastProcessor = new MulticastProcessor(this.prefetch, this.delayError);
        try {
            ((Publisher) ObjectHelper.requireNonNull(this.selector.apply(multicastProcessor), "selector returned a null Publisher")).subscribe(new OutputCanceller(subscriber, multicastProcessor));
            this.source.subscribe(multicastProcessor);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptySubscription.error(th, subscriber);
        }
    }
}
