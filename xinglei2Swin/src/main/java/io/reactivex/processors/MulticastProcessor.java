package io.reactivex.processors;

import io.reactivex.Flowable;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

@BackpressureSupport(BackpressureKind.FULL)
@SchedulerSupport("none")
public final class MulticastProcessor<T> extends FlowableProcessor<T> {
    static final MulticastProcessor$MulticastSubscription[] EMPTY = new MulticastProcessor$MulticastSubscription[0];
    static final MulticastProcessor$MulticastSubscription[] TERMINATED = new MulticastProcessor$MulticastSubscription[0];
    final int bufferSize;
    int consumed;
    volatile boolean done;
    volatile Throwable error;
    int fusionMode;
    final int limit;
    final AtomicBoolean once;
    volatile SimpleQueue<T> queue;
    final boolean refcount;
    final AtomicReference<MulticastProcessor$MulticastSubscription<T>[]> subscribers = new AtomicReference(EMPTY);
    final AtomicReference<Subscription> upstream = new AtomicReference();
    final AtomicInteger wip = new AtomicInteger();

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create() {
        return new MulticastProcessor(Flowable.bufferSize(), false);
    }

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create(boolean z) {
        return new MulticastProcessor(Flowable.bufferSize(), z);
    }

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create(int i) {
        return new MulticastProcessor(i, false);
    }

    @CheckReturnValue
    @NonNull
    public static <T> MulticastProcessor<T> create(int i, boolean z) {
        return new MulticastProcessor(i, z);
    }

    MulticastProcessor(int i, boolean z) {
        ObjectHelper.verifyPositive(i, "bufferSize");
        this.bufferSize = i;
        this.limit = i - (i >> 2);
        this.refcount = z;
        this.once = new AtomicBoolean();
    }

    public void start() {
        if (SubscriptionHelper.setOnce(this.upstream, EmptySubscription.INSTANCE)) {
            this.queue = new SpscArrayQueue(this.bufferSize);
        }
    }

    public void startUnbounded() {
        if (SubscriptionHelper.setOnce(this.upstream, EmptySubscription.INSTANCE)) {
            this.queue = new SpscLinkedArrayQueue(this.bufferSize);
        }
    }

    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.setOnce(this.upstream, subscription)) {
            if (subscription instanceof QueueSubscription) {
                QueueSubscription queueSubscription = (QueueSubscription) subscription;
                int requestFusion = queueSubscription.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = queueSubscription;
                    this.done = true;
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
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
        if (!this.once.get()) {
            if (this.fusionMode == 0) {
                ObjectHelper.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                if (this.queue.offer(t) == null) {
                    SubscriptionHelper.cancel(this.upstream);
                    onError(new MissingBackpressureException());
                    return;
                }
            }
            drain();
        }
    }

    public boolean offer(T t) {
        if (this.once.get()) {
            return false;
        }
        ObjectHelper.requireNonNull(t, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.fusionMode != 0 || this.queue.offer(t) == null) {
            return false;
        }
        drain();
        return true;
    }

    public void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.once.compareAndSet(false, true)) {
            this.error = th;
            this.done = true;
            drain();
            return;
        }
        RxJavaPlugins.onError(th);
    }

    public void onComplete() {
        if (this.once.compareAndSet(false, true)) {
            this.done = true;
            drain();
        }
    }

    public boolean hasSubscribers() {
        return ((MulticastProcessor$MulticastSubscription[]) this.subscribers.get()).length != 0;
    }

    public boolean hasThrowable() {
        return this.once.get() && this.error != null;
    }

    public boolean hasComplete() {
        return this.once.get() && this.error == null;
    }

    public Throwable getThrowable() {
        return this.once.get() ? this.error : null;
    }

    protected void subscribeActual(Subscriber<? super T> subscriber) {
        AtomicLong multicastProcessor$MulticastSubscription = new MulticastProcessor$MulticastSubscription(subscriber, this);
        subscriber.onSubscribe(multicastProcessor$MulticastSubscription);
        if (!add(multicastProcessor$MulticastSubscription)) {
            if (this.once.get() || !this.refcount) {
                Throwable th = this.error;
                if (th != null) {
                    subscriber.onError(th);
                    return;
                }
            }
            subscriber.onComplete();
        } else if (multicastProcessor$MulticastSubscription.get() == Long.MIN_VALUE) {
            remove(multicastProcessor$MulticastSubscription);
        } else {
            drain();
        }
    }

    boolean add(MulticastProcessor$MulticastSubscription<T> multicastProcessor$MulticastSubscription) {
        MulticastProcessor$MulticastSubscription[] multicastProcessor$MulticastSubscriptionArr;
        Object obj;
        do {
            multicastProcessor$MulticastSubscriptionArr = (MulticastProcessor$MulticastSubscription[]) this.subscribers.get();
            if (multicastProcessor$MulticastSubscriptionArr == TERMINATED) {
                return false;
            }
            int length = multicastProcessor$MulticastSubscriptionArr.length;
            obj = new MulticastProcessor$MulticastSubscription[(length + 1)];
            System.arraycopy(multicastProcessor$MulticastSubscriptionArr, 0, obj, 0, length);
            obj[length] = multicastProcessor$MulticastSubscription;
        } while (!this.subscribers.compareAndSet(multicastProcessor$MulticastSubscriptionArr, obj));
        return true;
    }

    void remove(MulticastProcessor$MulticastSubscription<T> multicastProcessor$MulticastSubscription) {
        while (true) {
            MulticastProcessor$MulticastSubscription[] multicastProcessor$MulticastSubscriptionArr = (MulticastProcessor$MulticastSubscription[]) this.subscribers.get();
            int length = multicastProcessor$MulticastSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (multicastProcessor$MulticastSubscriptionArr[i2] == multicastProcessor$MulticastSubscription) {
                        i = i2;
                        break;
                    }
                }
                if (i < 0) {
                    break;
                } else if (length != 1) {
                    Object obj = new MulticastProcessor$MulticastSubscription[(length - 1)];
                    System.arraycopy(multicastProcessor$MulticastSubscriptionArr, 0, obj, 0, i);
                    System.arraycopy(multicastProcessor$MulticastSubscriptionArr, i + 1, obj, i, (length - i) - 1);
                    if (this.subscribers.compareAndSet(multicastProcessor$MulticastSubscriptionArr, obj)) {
                        break;
                    }
                } else if (this.refcount) {
                    if (this.subscribers.compareAndSet(multicastProcessor$MulticastSubscriptionArr, TERMINATED)) {
                        break;
                    }
                } else if (this.subscribers.compareAndSet(multicastProcessor$MulticastSubscriptionArr, EMPTY)) {
                    break;
                }
            } else {
                return;
            }
        }
        SubscriptionHelper.cancel(this.upstream);
        this.once.set(true);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void drain() {
        /*
        r22 = this;
        r1 = r22;
        r0 = r1.wip;
        r0 = r0.getAndIncrement();
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        return;
    L_0x000b:
        r2 = r1.subscribers;
        r0 = r1.consumed;
        r3 = r1.limit;
        r4 = r1.fusionMode;
        r5 = 1;
        r6 = 1;
    L_0x0015:
        r7 = r1.queue;
        if (r7 == 0) goto L_0x0130;
    L_0x0019:
        r8 = r2.get();
        r8 = (io.reactivex.processors.MulticastProcessor$MulticastSubscription[]) r8;
        r9 = r8.length;
        if (r9 == 0) goto L_0x0130;
    L_0x0022:
        r9 = r8.length;
        r10 = -1;
        r14 = r10;
        r13 = 0;
    L_0x0027:
        r16 = 0;
        if (r13 >= r9) goto L_0x004e;
    L_0x002b:
        r12 = r8[r13];
        r18 = r12.get();
        r20 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1));
        if (r20 < 0) goto L_0x0049;
    L_0x0035:
        r16 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1));
        if (r16 != 0) goto L_0x0040;
    L_0x0039:
        r14 = r12.emitted;
        r18 = r18 - r14;
        r14 = r18;
        goto L_0x0049;
    L_0x0040:
        r10 = r12.emitted;
        r10 = r18 - r10;
        r10 = java.lang.Math.min(r14, r10);
        r14 = r10;
    L_0x0049:
        r13 = r13 + 1;
        r10 = -1;
        goto L_0x0027;
    L_0x004e:
        r9 = r0;
    L_0x004f:
        r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1));
        if (r0 <= 0) goto L_0x00e1;
    L_0x0053:
        r0 = r2.get();
        r0 = (io.reactivex.processors.MulticastProcessor$MulticastSubscription[]) r0;
        r10 = TERMINATED;
        if (r0 != r10) goto L_0x0061;
    L_0x005d:
        r7.clear();
        return;
    L_0x0061:
        if (r8 == r0) goto L_0x0065;
    L_0x0063:
        goto L_0x00f5;
    L_0x0065:
        r0 = r1.done;
        r10 = r7.poll();	 Catch:{ all -> 0x0071 }
        r21 = r10;
        r10 = r0;
        r0 = r21;
        goto L_0x0081;
    L_0x0071:
        r0 = move-exception;
        r10 = r0;
        io.reactivex.exceptions.Exceptions.throwIfFatal(r10);
        r0 = r1.upstream;
        io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r0);
        r0 = 0;
        r1.error = r10;
        r1.done = r5;
        r10 = 1;
    L_0x0081:
        if (r0 != 0) goto L_0x0085;
    L_0x0083:
        r11 = 1;
        goto L_0x0086;
    L_0x0085:
        r11 = 0;
    L_0x0086:
        if (r10 == 0) goto L_0x00b7;
    L_0x0088:
        if (r11 == 0) goto L_0x00b7;
    L_0x008a:
        r0 = r1.error;
        if (r0 == 0) goto L_0x00a2;
    L_0x008e:
        r3 = TERMINATED;
        r2 = r2.getAndSet(r3);
        r2 = (io.reactivex.processors.MulticastProcessor$MulticastSubscription[]) r2;
        r3 = r2.length;
        r4 = 0;
    L_0x0098:
        if (r4 >= r3) goto L_0x00b6;
    L_0x009a:
        r5 = r2[r4];
        r5.onError(r0);
        r4 = r4 + 1;
        goto L_0x0098;
    L_0x00a2:
        r0 = TERMINATED;
        r0 = r2.getAndSet(r0);
        r0 = (io.reactivex.processors.MulticastProcessor$MulticastSubscription[]) r0;
        r2 = r0.length;
        r3 = 0;
    L_0x00ac:
        if (r3 >= r2) goto L_0x00b6;
    L_0x00ae:
        r4 = r0[r3];
        r4.onComplete();
        r3 = r3 + 1;
        goto L_0x00ac;
    L_0x00b6:
        return;
    L_0x00b7:
        if (r11 == 0) goto L_0x00ba;
    L_0x00b9:
        goto L_0x00e1;
    L_0x00ba:
        r10 = r8.length;
        r11 = 0;
    L_0x00bc:
        if (r11 >= r10) goto L_0x00c6;
    L_0x00be:
        r12 = r8[r11];
        r12.onNext(r0);
        r11 = r11 + 1;
        goto L_0x00bc;
    L_0x00c6:
        r10 = 1;
        r14 = r14 - r10;
        if (r4 == r5) goto L_0x004f;
    L_0x00cb:
        r12 = r9 + 1;
        if (r12 != r3) goto L_0x00de;
    L_0x00cf:
        r0 = r1.upstream;
        r0 = r0.get();
        r0 = (org.reactivestreams.Subscription) r0;
        r9 = (long) r3;
        r0.request(r9);
        r9 = 0;
        goto L_0x004f;
    L_0x00de:
        r9 = r12;
        goto L_0x004f;
    L_0x00e1:
        r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1));
        if (r0 != 0) goto L_0x012f;
    L_0x00e5:
        r0 = r2.get();
        r0 = (io.reactivex.processors.MulticastProcessor$MulticastSubscription[]) r0;
        r10 = TERMINATED;
        if (r0 != r10) goto L_0x00f3;
    L_0x00ef:
        r7.clear();
        return;
    L_0x00f3:
        if (r8 == r0) goto L_0x00f8;
    L_0x00f5:
        r0 = r9;
        goto L_0x0015;
    L_0x00f8:
        r0 = r1.done;
        if (r0 == 0) goto L_0x012f;
    L_0x00fc:
        r0 = r7.isEmpty();
        if (r0 == 0) goto L_0x012f;
    L_0x0102:
        r0 = r1.error;
        if (r0 == 0) goto L_0x011a;
    L_0x0106:
        r3 = TERMINATED;
        r2 = r2.getAndSet(r3);
        r2 = (io.reactivex.processors.MulticastProcessor$MulticastSubscription[]) r2;
        r3 = r2.length;
        r4 = 0;
    L_0x0110:
        if (r4 >= r3) goto L_0x012e;
    L_0x0112:
        r5 = r2[r4];
        r5.onError(r0);
        r4 = r4 + 1;
        goto L_0x0110;
    L_0x011a:
        r0 = TERMINATED;
        r0 = r2.getAndSet(r0);
        r0 = (io.reactivex.processors.MulticastProcessor$MulticastSubscription[]) r0;
        r2 = r0.length;
        r3 = 0;
    L_0x0124:
        if (r3 >= r2) goto L_0x012e;
    L_0x0126:
        r4 = r0[r3];
        r4.onComplete();
        r3 = r3 + 1;
        goto L_0x0124;
    L_0x012e:
        return;
    L_0x012f:
        r0 = r9;
    L_0x0130:
        r7 = r1.wip;
        r6 = -r6;
        r6 = r7.addAndGet(r6);
        if (r6 != 0) goto L_0x0015;
    L_0x0139:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.MulticastProcessor.drain():void");
    }
}
