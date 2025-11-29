package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowablePublish<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T> {
    static final long CANCELLED = Long.MIN_VALUE;
    final int bufferSize;
    final AtomicReference<PublishSubscriber<T>> current;
    final Publisher<T> onSubscribe;
    final Flowable<T> source;

    static final class FlowablePublisher<T> implements Publisher<T> {
        private final int bufferSize;
        private final AtomicReference<PublishSubscriber<T>> curr;

        FlowablePublisher(AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
            this.curr = atomicReference;
            this.bufferSize = i;
        }

        public void subscribe(Subscriber<? super T> subscriber) {
            AtomicLong innerSubscriber = new InnerSubscriber(subscriber);
            subscriber.onSubscribe(innerSubscriber);
            while (true) {
                subscriber = (PublishSubscriber) this.curr.get();
                if (subscriber == null || subscriber.isDisposed()) {
                    PublishSubscriber publishSubscriber = new PublishSubscriber(this.curr, this.bufferSize);
                    if (this.curr.compareAndSet(subscriber, publishSubscriber) != null) {
                        subscriber = publishSubscriber;
                    }
                }
                if (subscriber.add(innerSubscriber)) {
                    break;
                }
            }
            if (innerSubscriber.get() == Long.MIN_VALUE) {
                subscriber.remove(innerSubscriber);
            } else {
                innerSubscriber.parent = subscriber;
            }
            subscriber.dispatch();
        }
    }

    static final class InnerSubscriber<T> extends AtomicLong implements Subscription {
        private static final long serialVersionUID = -4453897557930727610L;
        final Subscriber<? super T> child;
        long emitted;
        volatile PublishSubscriber<T> parent;

        InnerSubscriber(Subscriber<? super T> subscriber) {
            this.child = subscriber;
        }

        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.addCancel(this, j);
                j = this.parent;
                if (j != null) {
                    j.dispatch();
                }
            }
        }

        public void cancel() {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                PublishSubscriber publishSubscriber = this.parent;
                if (publishSubscriber != null) {
                    publishSubscriber.remove(this);
                    publishSubscriber.dispatch();
                }
            }
        }
    }

    static final class PublishSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
        static final InnerSubscriber[] EMPTY = new InnerSubscriber[0];
        static final InnerSubscriber[] TERMINATED = new InnerSubscriber[0];
        private static final long serialVersionUID = -202316842419149694L;
        final int bufferSize;
        final AtomicReference<PublishSubscriber<T>> current;
        volatile SimpleQueue<T> queue;
        final AtomicBoolean shouldConnect;
        int sourceMode;
        final AtomicReference<InnerSubscriber<T>[]> subscribers = new AtomicReference(EMPTY);
        volatile Object terminalEvent;
        final AtomicReference<Subscription> upstream = new AtomicReference();

        PublishSubscriber(AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
            this.current = atomicReference;
            this.shouldConnect = new AtomicBoolean();
            this.bufferSize = i;
        }

        public void dispose() {
            Object obj = this.subscribers.get();
            Object obj2 = TERMINATED;
            if (obj != obj2 && ((InnerSubscriber[]) this.subscribers.getAndSet(obj2)) != TERMINATED) {
                this.current.compareAndSet(this, null);
                SubscriptionHelper.cancel(this.upstream);
            }
        }

        public boolean isDisposed() {
            return this.subscribers.get() == TERMINATED;
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this.upstream, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int requestFusion = queueSubscription.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = queueSubscription;
                        this.terminalEvent = NotificationLite.complete();
                        dispatch();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = queueSubscription;
                        subscription.request((long) this.bufferSize);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.bufferSize);
                subscription.request((long) this.bufferSize);
            }
        }

        public void onNext(T t) {
            if (this.sourceMode == 0 && this.queue.offer(t) == null) {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            } else {
                dispatch();
            }
        }

        public void onError(Throwable th) {
            if (this.terminalEvent == null) {
                this.terminalEvent = NotificationLite.error(th);
                dispatch();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        public void onComplete() {
            if (this.terminalEvent == null) {
                this.terminalEvent = NotificationLite.complete();
                dispatch();
            }
        }

        boolean add(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            Object obj;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                if (innerSubscriberArr == TERMINATED) {
                    return false;
                }
                int length = innerSubscriberArr.length;
                obj = new InnerSubscriber[(length + 1)];
                System.arraycopy(innerSubscriberArr, 0, obj, 0, length);
                obj[length] = innerSubscriber;
            } while (!this.subscribers.compareAndSet(innerSubscriberArr, obj));
            return true;
        }

        void remove(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            Object obj;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.subscribers.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    break;
                }
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (innerSubscriberArr[i2].equals(innerSubscriber)) {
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
            } while (!this.subscribers.compareAndSet(innerSubscriberArr, obj));
        }

        boolean checkTerminated(Object obj, boolean z) {
            int i = 0;
            if (obj != null) {
                if (!NotificationLite.isComplete(obj)) {
                    obj = NotificationLite.getError(obj);
                    this.current.compareAndSet(this, null);
                    InnerSubscriber[] innerSubscriberArr = (InnerSubscriber[]) this.subscribers.getAndSet(TERMINATED);
                    if (innerSubscriberArr.length != 0) {
                        int length = innerSubscriberArr.length;
                        while (i < length) {
                            innerSubscriberArr[i].child.onError(obj);
                            i++;
                        }
                    } else {
                        RxJavaPlugins.onError(obj);
                    }
                    return true;
                } else if (z) {
                    this.current.compareAndSet(this, null);
                    InnerSubscriber[] innerSubscriberArr2 = (InnerSubscriber[]) this.subscribers.getAndSet(TERMINATED);
                    z = innerSubscriberArr2.length;
                    boolean z2;
                    while (z2 < z) {
                        innerSubscriberArr2[z2].child.onComplete();
                        z2++;
                    }
                    return true;
                }
            }
            return false;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        void dispatch() {
            /*
            r25 = this;
            r1 = r25;
            r0 = r25.getAndIncrement();
            if (r0 == 0) goto L_0x0009;
        L_0x0008:
            return;
        L_0x0009:
            r2 = r1.subscribers;
            r0 = r2.get();
            r0 = (io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[]) r0;
            r3 = 1;
            r4 = r0;
            r5 = 1;
        L_0x0014:
            r0 = r1.terminalEvent;
            r6 = r1.queue;
            if (r6 == 0) goto L_0x0023;
        L_0x001a:
            r8 = r6.isEmpty();
            if (r8 == 0) goto L_0x0021;
        L_0x0020:
            goto L_0x0023;
        L_0x0021:
            r8 = 0;
            goto L_0x0024;
        L_0x0023:
            r8 = 1;
        L_0x0024:
            r0 = r1.checkTerminated(r0, r8);
            if (r0 == 0) goto L_0x002b;
        L_0x002a:
            return;
        L_0x002b:
            if (r8 != 0) goto L_0x0141;
        L_0x002d:
            r0 = r4.length;
            r9 = r4.length;
            r12 = 0;
            r13 = 0;
            r14 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
        L_0x0036:
            r16 = -9223372036854775808;
            if (r12 >= r9) goto L_0x0053;
        L_0x003a:
            r7 = r4[r12];
            r18 = r7.get();
            r20 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1));
            if (r20 == 0) goto L_0x004e;
        L_0x0044:
            r10 = r7.emitted;
            r10 = r18 - r10;
            r10 = java.lang.Math.min(r14, r10);
            r14 = r10;
            goto L_0x0050;
        L_0x004e:
            r13 = r13 + 1;
        L_0x0050:
            r12 = r12 + 1;
            goto L_0x0036;
        L_0x0053:
            r9 = 1;
            if (r0 != r13) goto L_0x0093;
        L_0x0057:
            r0 = r1.terminalEvent;
            r7 = r6.poll();	 Catch:{ all -> 0x005e }
            goto L_0x0075;
        L_0x005e:
            r0 = move-exception;
            r6 = r0;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r6);
            r0 = r1.upstream;
            r0 = r0.get();
            r0 = (org.reactivestreams.Subscription) r0;
            r0.cancel();
            r0 = io.reactivex.internal.util.NotificationLite.error(r6);
            r1.terminalEvent = r0;
            r7 = 0;
        L_0x0075:
            if (r7 != 0) goto L_0x0079;
        L_0x0077:
            r6 = 1;
            goto L_0x007a;
        L_0x0079:
            r6 = 0;
        L_0x007a:
            r0 = r1.checkTerminated(r0, r6);
            if (r0 == 0) goto L_0x0081;
        L_0x0080:
            return;
        L_0x0081:
            r0 = r1.sourceMode;
            if (r0 == r3) goto L_0x0090;
        L_0x0085:
            r0 = r1.upstream;
            r0 = r0.get();
            r0 = (org.reactivestreams.Subscription) r0;
            r0.request(r9);
        L_0x0090:
            r6 = 1;
            goto L_0x0140;
        L_0x0093:
            r0 = r8;
            r8 = 0;
        L_0x0095:
            r11 = (long) r8;
            r13 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1));
            if (r13 >= 0) goto L_0x0124;
        L_0x009a:
            r0 = r1.terminalEvent;
            r13 = r6.poll();	 Catch:{ all -> 0x00a1 }
            goto L_0x00b8;
        L_0x00a1:
            r0 = move-exception;
            r13 = r0;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r13);
            r0 = r1.upstream;
            r0 = r0.get();
            r0 = (org.reactivestreams.Subscription) r0;
            r0.cancel();
            r0 = io.reactivex.internal.util.NotificationLite.error(r13);
            r1.terminalEvent = r0;
            r13 = 0;
        L_0x00b8:
            if (r13 != 0) goto L_0x00bc;
        L_0x00ba:
            r7 = 1;
            goto L_0x00bd;
        L_0x00bc:
            r7 = 0;
        L_0x00bd:
            r0 = r1.checkTerminated(r0, r7);
            if (r0 == 0) goto L_0x00c4;
        L_0x00c3:
            return;
        L_0x00c4:
            if (r7 == 0) goto L_0x00c8;
        L_0x00c6:
            r0 = r7;
            goto L_0x0124;
        L_0x00c8:
            r0 = io.reactivex.internal.util.NotificationLite.getValue(r13);
            r11 = r4.length;
            r12 = 0;
            r13 = 0;
        L_0x00cf:
            if (r12 >= r11) goto L_0x0105;
        L_0x00d1:
            r3 = r4[r12];
            r22 = r3.get();
            r24 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1));
            if (r24 == 0) goto L_0x00f3;
        L_0x00db:
            r20 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            r24 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1));
            r22 = r6;
            r23 = r7;
            if (r24 == 0) goto L_0x00ed;
        L_0x00e8:
            r6 = r3.emitted;
            r6 = r6 + r9;
            r3.emitted = r6;
        L_0x00ed:
            r3 = r3.child;
            r3.onNext(r0);
            goto L_0x00fd;
        L_0x00f3:
            r22 = r6;
            r23 = r7;
            r20 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            r13 = 1;
        L_0x00fd:
            r12 = r12 + 1;
            r6 = r22;
            r7 = r23;
            r3 = 1;
            goto L_0x00cf;
        L_0x0105:
            r22 = r6;
            r23 = r7;
            r20 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            r8 = r8 + 1;
            r0 = r2.get();
            r0 = (io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[]) r0;
            if (r13 != 0) goto L_0x0122;
        L_0x0118:
            if (r0 == r4) goto L_0x011b;
        L_0x011a:
            goto L_0x0122;
        L_0x011b:
            r6 = r22;
            r0 = r23;
            r3 = 1;
            goto L_0x0095;
        L_0x0122:
            r4 = r0;
            goto L_0x0151;
        L_0x0124:
            if (r8 <= 0) goto L_0x0137;
        L_0x0126:
            r3 = r1.sourceMode;
            r6 = 1;
            if (r3 == r6) goto L_0x0138;
        L_0x012b:
            r3 = r1.upstream;
            r3 = r3.get();
            r3 = (org.reactivestreams.Subscription) r3;
            r3.request(r11);
            goto L_0x0138;
        L_0x0137:
            r6 = 1;
        L_0x0138:
            r7 = 0;
            r3 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1));
            if (r3 == 0) goto L_0x0142;
        L_0x013e:
            if (r0 != 0) goto L_0x0142;
        L_0x0140:
            goto L_0x0151;
        L_0x0141:
            r6 = 1;
        L_0x0142:
            r0 = -r5;
            r5 = r1.addAndGet(r0);
            if (r5 != 0) goto L_0x014a;
        L_0x0149:
            return;
        L_0x014a:
            r0 = r2.get();
            r4 = r0;
            r4 = (io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[]) r4;
        L_0x0151:
            r3 = 1;
            goto L_0x0014;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublish.PublishSubscriber.dispatch():void");
        }
    }

    public static <T> ConnectableFlowable<T> create(Flowable<T> flowable, int i) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.onAssembly(new FlowablePublish(new FlowablePublisher(atomicReference, i), flowable, atomicReference, i));
    }

    private FlowablePublish(Publisher<T> publisher, Flowable<T> flowable, AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
        this.onSubscribe = publisher;
        this.source = flowable;
        this.current = atomicReference;
        this.bufferSize = i;
    }

    public Publisher<T> source() {
        return this.source;
    }

    protected void subscribeActual(Subscriber<? super T> subscriber) {
        this.onSubscribe.subscribe(subscriber);
    }

    public void connect(Consumer<? super Disposable> consumer) {
        FlowableSubscriber flowableSubscriber;
        PublishSubscriber publishSubscriber;
        while (true) {
            flowableSubscriber = (PublishSubscriber) this.current.get();
            if (flowableSubscriber != null && !flowableSubscriber.isDisposed()) {
                break;
            }
            publishSubscriber = new PublishSubscriber(this.current, this.bufferSize);
            if (this.current.compareAndSet(flowableSubscriber, publishSubscriber)) {
                break;
            }
        }
        flowableSubscriber = publishSubscriber;
        boolean z = true;
        if (flowableSubscriber.shouldConnect.get() || !flowableSubscriber.shouldConnect.compareAndSet(false, true)) {
            z = false;
        }
        try {
            consumer.accept(flowableSubscriber);
            if (z) {
                this.source.subscribe(flowableSubscriber);
            }
        } catch (Consumer<? super Disposable> consumer2) {
            Exceptions.throwIfFatal(consumer2);
            consumer2 = ExceptionHelper.wrapOrThrow(consumer2);
        }
    }
}
