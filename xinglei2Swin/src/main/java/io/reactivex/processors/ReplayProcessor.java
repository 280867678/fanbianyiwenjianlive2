package io.reactivex.processors;

import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ReplayProcessor<T> extends FlowableProcessor<T> {
    static final ReplaySubscription[] EMPTY = new ReplaySubscription[0];
    private static final Object[] EMPTY_ARRAY = new Object[0];
    static final ReplaySubscription[] TERMINATED = new ReplaySubscription[0];
    final ReplayBuffer<T> buffer;
    boolean done;
    final AtomicReference<ReplaySubscription<T>[]> subscribers = new AtomicReference(EMPTY);

    static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        Node(T t) {
            this.value = t;
        }
    }

    interface ReplayBuffer<T> {
        void complete();

        void error(Throwable th);

        Throwable getError();

        @Nullable
        T getValue();

        T[] getValues(T[] tArr);

        boolean isDone();

        void next(T t);

        void replay(ReplaySubscription<T> replaySubscription);

        int size();

        void trimHead();
    }

    static final class ReplaySubscription<T> extends AtomicInteger implements Subscription {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final Subscriber<? super T> downstream;
        long emitted;
        Object index;
        final AtomicLong requested = new AtomicLong();
        final ReplayProcessor<T> state;

        ReplaySubscription(Subscriber<? super T> subscriber, ReplayProcessor<T> replayProcessor) {
            this.downstream = subscriber;
            this.state = replayProcessor;
        }

        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.add(this.requested, j);
                this.state.buffer.replay(this);
            }
        }

        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.remove(this);
            }
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        volatile boolean done;
        Throwable error;
        volatile TimedNode<T> head;
        final long maxAge;
        final int maxSize;
        final Scheduler scheduler;
        int size;
        TimedNode<T> tail;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.maxSize = ObjectHelper.verifyPositive(i, "maxSize");
            this.maxAge = ObjectHelper.verifyPositive(j, "maxAge");
            this.unit = (TimeUnit) ObjectHelper.requireNonNull(timeUnit, "unit is null");
            this.scheduler = (Scheduler) ObjectHelper.requireNonNull(scheduler, "scheduler is null");
            i = new TimedNode(0, 0);
            this.tail = i;
            this.head = i;
        }

        void trim() {
            int i = this.size;
            if (i > this.maxSize) {
                this.size = i - 1;
                this.head = (TimedNode) this.head.get();
            }
            long now = this.scheduler.now(this.unit) - this.maxAge;
            AtomicReference atomicReference = this.head;
            while (true) {
                AtomicReference atomicReference2 = (TimedNode) atomicReference.get();
                if (atomicReference2 == null) {
                    this.head = atomicReference;
                    return;
                } else if (atomicReference2.time > now) {
                    this.head = atomicReference;
                    return;
                } else {
                    atomicReference = atomicReference2;
                }
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        void trimFinal() {
            /*
            r10 = this;
            r0 = r10.scheduler;
            r1 = r10.unit;
            r0 = r0.now(r1);
            r2 = r10.maxAge;
            r0 = r0 - r2;
            r2 = r10.head;
        L_0x000d:
            r3 = r2.get();
            r3 = (io.reactivex.processors.ReplayProcessor.TimedNode) r3;
            r4 = 0;
            r6 = 0;
            if (r3 != 0) goto L_0x0027;
        L_0x0018:
            r0 = r2.value;
            if (r0 == 0) goto L_0x0024;
        L_0x001c:
            r0 = new io.reactivex.processors.ReplayProcessor$TimedNode;
            r0.<init>(r6, r4);
            r10.head = r0;
            goto L_0x0042;
        L_0x0024:
            r10.head = r2;
            goto L_0x0042;
        L_0x0027:
            r7 = r3.time;
            r9 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
            if (r9 <= 0) goto L_0x0043;
        L_0x002d:
            r0 = r2.value;
            if (r0 == 0) goto L_0x0040;
        L_0x0031:
            r0 = new io.reactivex.processors.ReplayProcessor$TimedNode;
            r0.<init>(r6, r4);
            r1 = r2.get();
            r0.lazySet(r1);
            r10.head = r0;
            goto L_0x0042;
        L_0x0040:
            r10.head = r2;
        L_0x0042:
            return;
        L_0x0043:
            r2 = r3;
            goto L_0x000d;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.ReplayProcessor.SizeAndTimeBoundReplayBuffer.trimFinal():void");
        }

        public void trimHead() {
            if (this.head.value != null) {
                AtomicReference timedNode = new TimedNode(null, 0);
                timedNode.lazySet(this.head.get());
                this.head = timedNode;
            }
        }

        public void next(T t) {
            TimedNode timedNode = new TimedNode(t, this.scheduler.now(this.unit));
            t = this.tail;
            this.tail = timedNode;
            this.size++;
            t.set(timedNode);
            trim();
        }

        public void error(Throwable th) {
            trimFinal();
            this.error = th;
            this.done = true;
        }

        public void complete() {
            trimFinal();
            this.done = true;
        }

        @Nullable
        public T getValue() {
            AtomicReference atomicReference = this.head;
            while (true) {
                AtomicReference atomicReference2 = (TimedNode) atomicReference.get();
                if (atomicReference2 == null) {
                    break;
                }
                atomicReference = atomicReference2;
            }
            if (atomicReference.time < this.scheduler.now(this.unit) - this.maxAge) {
                return null;
            }
            return atomicReference.value;
        }

        public T[] getValues(T[] tArr) {
            AtomicReference head = getHead();
            int size = size(head);
            int i = 0;
            if (size != 0) {
                if (tArr.length < size) {
                    tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size);
                }
                while (i != size) {
                    TimedNode timedNode = (TimedNode) head.get();
                    tArr[i] = timedNode.value;
                    i++;
                }
                if (tArr.length > size) {
                    tArr[size] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        TimedNode<T> getHead() {
            AtomicReference atomicReference = this.head;
            long now = this.scheduler.now(this.unit) - this.maxAge;
            AtomicReference atomicReference2 = (TimedNode) atomicReference.get();
            while (true) {
                AtomicReference atomicReference3 = atomicReference2;
                atomicReference2 = atomicReference;
                atomicReference = atomicReference3;
                if (atomicReference == null) {
                    break;
                } else if (atomicReference.time > now) {
                    break;
                } else {
                    TimedNode timedNode = (TimedNode) atomicReference.get();
                }
            }
            return atomicReference2;
        }

        public void replay(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() == 0) {
                Subscriber subscriber = replaySubscription.downstream;
                TimedNode timedNode = (TimedNode) replaySubscription.index;
                if (timedNode == null) {
                    timedNode = getHead();
                }
                long j = replaySubscription.emitted;
                int i = 1;
                do {
                    long j2 = replaySubscription.requested.get();
                    while (j != j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z = this.done;
                        TimedNode timedNode2 = (TimedNode) timedNode.get();
                        Object obj = timedNode2 == null ? 1 : null;
                        if (z && obj != null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            replaySubscription = this.error;
                            if (replaySubscription == null) {
                                subscriber.onComplete();
                            } else {
                                subscriber.onError(replaySubscription);
                            }
                            return;
                        } else if (obj != null) {
                            break;
                        } else {
                            subscriber.onNext(timedNode2.value);
                            j++;
                            timedNode = timedNode2;
                        }
                    }
                    if (j == j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else if (this.done && timedNode.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            replaySubscription = this.error;
                            if (replaySubscription == null) {
                                subscriber.onComplete();
                            } else {
                                subscriber.onError(replaySubscription);
                            }
                            return;
                        }
                    }
                    replaySubscription.index = timedNode;
                    replaySubscription.emitted = j;
                    i = replaySubscription.addAndGet(-i);
                } while (i != 0);
            }
        }

        public int size() {
            return size(getHead());
        }

        int size(TimedNode<T> timedNode) {
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                timedNode = (TimedNode) timedNode.get();
                if (timedNode == null) {
                    break;
                }
                i++;
            }
            return i;
        }

        public Throwable getError() {
            return this.error;
        }

        public boolean isDone() {
            return this.done;
        }
    }

    static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        volatile boolean done;
        Throwable error;
        volatile Node<T> head;
        final int maxSize;
        int size;
        Node<T> tail;

        SizeBoundReplayBuffer(int i) {
            this.maxSize = ObjectHelper.verifyPositive(i, "maxSize");
            i = new Node(null);
            this.tail = i;
            this.head = i;
        }

        void trim() {
            int i = this.size;
            if (i > this.maxSize) {
                this.size = i - 1;
                this.head = (Node) this.head.get();
            }
        }

        public void next(T t) {
            Node node = new Node(t);
            t = this.tail;
            this.tail = node;
            this.size++;
            t.set(node);
            trim();
        }

        public void error(Throwable th) {
            this.error = th;
            trimHead();
            this.done = true;
        }

        public void complete() {
            trimHead();
            this.done = true;
        }

        public void trimHead() {
            if (this.head.value != null) {
                AtomicReference node = new Node(null);
                node.lazySet(this.head.get());
                this.head = node;
            }
        }

        public boolean isDone() {
            return this.done;
        }

        public Throwable getError() {
            return this.error;
        }

        public T getValue() {
            AtomicReference atomicReference = this.head;
            while (true) {
                AtomicReference atomicReference2 = (Node) atomicReference.get();
                if (atomicReference2 == null) {
                    return atomicReference.value;
                }
                atomicReference = atomicReference2;
            }
        }

        public T[] getValues(T[] tArr) {
            AtomicReference atomicReference = this.head;
            int i = 0;
            AtomicReference atomicReference2 = atomicReference;
            int i2 = 0;
            while (true) {
                Node node = (Node) atomicReference2.get();
                if (node == null) {
                    break;
                }
                i2++;
            }
            if (tArr.length < i2) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i2);
            }
            while (i < i2) {
                Node node2 = (Node) atomicReference.get();
                tArr[i] = node2.value;
                i++;
            }
            if (tArr.length > i2) {
                tArr[i2] = null;
            }
            return tArr;
        }

        public void replay(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() == 0) {
                Subscriber subscriber = replaySubscription.downstream;
                Node node = (Node) replaySubscription.index;
                if (node == null) {
                    node = this.head;
                }
                long j = replaySubscription.emitted;
                int i = 1;
                do {
                    long j2 = replaySubscription.requested.get();
                    while (j != j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z = this.done;
                        Node node2 = (Node) node.get();
                        Object obj = node2 == null ? 1 : null;
                        if (z && obj != null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            replaySubscription = this.error;
                            if (replaySubscription == null) {
                                subscriber.onComplete();
                            } else {
                                subscriber.onError(replaySubscription);
                            }
                            return;
                        } else if (obj != null) {
                            break;
                        } else {
                            subscriber.onNext(node2.value);
                            j++;
                            node = node2;
                        }
                    }
                    if (j == j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        } else if (this.done && node.get() == null) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            replaySubscription = this.error;
                            if (replaySubscription == null) {
                                subscriber.onComplete();
                            } else {
                                subscriber.onError(replaySubscription);
                            }
                            return;
                        }
                    }
                    replaySubscription.index = node;
                    replaySubscription.emitted = j;
                    i = replaySubscription.addAndGet(-i);
                } while (i != 0);
            }
        }

        public int size() {
            AtomicReference atomicReference = this.head;
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                Node node = (Node) atomicReference.get();
                if (node == null) {
                    break;
                }
                i++;
            }
            return i;
        }
    }

    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final long time;
        final T value;

        TimedNode(T t, long j) {
            this.value = t;
            this.time = j;
        }
    }

    static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T> {
        final List<T> buffer;
        volatile boolean done;
        Throwable error;
        volatile int size;

        public void trimHead() {
        }

        UnboundedReplayBuffer(int i) {
            this.buffer = new ArrayList(ObjectHelper.verifyPositive(i, "capacityHint"));
        }

        public void next(T t) {
            this.buffer.add(t);
            this.size++;
        }

        public void error(Throwable th) {
            this.error = th;
            this.done = true;
        }

        public void complete() {
            this.done = true;
        }

        @Nullable
        public T getValue() {
            int i = this.size;
            if (i == 0) {
                return null;
            }
            return this.buffer.get(i - 1);
        }

        public T[] getValues(T[] tArr) {
            int i = this.size;
            int i2 = 0;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List list = this.buffer;
            if (tArr.length < i) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i);
            }
            while (i2 < i) {
                tArr[i2] = list.get(i2);
                i2++;
            }
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }

        public void replay(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() == 0) {
                List list = this.buffer;
                Subscriber subscriber = replaySubscription.downstream;
                Integer num = (Integer) replaySubscription.index;
                int i = 0;
                if (num != null) {
                    i = num.intValue();
                } else {
                    replaySubscription.index = Integer.valueOf(0);
                }
                long j = replaySubscription.emitted;
                int i2 = 1;
                do {
                    long j2 = replaySubscription.requested.get();
                    while (j != j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z = this.done;
                        int i3 = this.size;
                        if (z && i == i3) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            replaySubscription = this.error;
                            if (replaySubscription == null) {
                                subscriber.onComplete();
                            } else {
                                subscriber.onError(replaySubscription);
                            }
                            return;
                        } else if (i == i3) {
                            break;
                        } else {
                            subscriber.onNext(list.get(i));
                            i++;
                            j++;
                        }
                    }
                    if (j == j2) {
                        if (replaySubscription.cancelled) {
                            replaySubscription.index = null;
                            return;
                        }
                        boolean z2 = this.done;
                        int i4 = this.size;
                        if (z2 && i == i4) {
                            replaySubscription.index = null;
                            replaySubscription.cancelled = true;
                            replaySubscription = this.error;
                            if (replaySubscription == null) {
                                subscriber.onComplete();
                            } else {
                                subscriber.onError(replaySubscription);
                            }
                            return;
                        }
                    }
                    replaySubscription.index = Integer.valueOf(i);
                    replaySubscription.emitted = j;
                    i2 = replaySubscription.addAndGet(-i2);
                } while (i2 != 0);
            }
        }

        public int size() {
            return this.size;
        }

        public boolean isDone() {
            return this.done;
        }

        public Throwable getError() {
            return this.error;
        }
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> create() {
        return new ReplayProcessor(new UnboundedReplayBuffer(16));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> create(int i) {
        return new ReplayProcessor(new UnboundedReplayBuffer(i));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> createWithSize(int i) {
        return new ReplayProcessor(new SizeBoundReplayBuffer(i));
    }

    static <T> ReplayProcessor<T> createUnbounded() {
        return new ReplayProcessor(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> createWithTime(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new ReplayProcessor(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, j, timeUnit, scheduler));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplayProcessor<T> createWithTimeAndSize(long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return new ReplayProcessor(new SizeAndTimeBoundReplayBuffer(i, j, timeUnit, scheduler));
    }

    ReplayProcessor(ReplayBuffer<T> replayBuffer) {
        this.buffer = replayBuffer;
    }

    protected void subscribeActual(Subscriber<? super T> subscriber) {
        ReplaySubscription replaySubscription = new ReplaySubscription(subscriber, this);
        subscriber.onSubscribe(replaySubscription);
        if (add(replaySubscription) == null || replaySubscription.cancelled == null) {
            this.buffer.replay(replaySubscription);
        } else {
            remove(replaySubscription);
        }
    }

    public void onSubscribe(Subscription subscription) {
        if (this.done) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    public void onNext(T t) {
        ObjectHelper.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.done) {
            ReplayBuffer replayBuffer = this.buffer;
            replayBuffer.next(t);
            for (ReplaySubscription replay : (ReplaySubscription[]) this.subscribers.get()) {
                replayBuffer.replay(replay);
            }
        }
    }

    public void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.done) {
            RxJavaPlugins.onError(th);
            return;
        }
        this.done = true;
        ReplayBuffer replayBuffer = this.buffer;
        replayBuffer.error(th);
        for (ReplaySubscription replay : (ReplaySubscription[]) this.subscribers.getAndSet(TERMINATED)) {
            replayBuffer.replay(replay);
        }
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            ReplayBuffer replayBuffer = this.buffer;
            replayBuffer.complete();
            for (ReplaySubscription replay : (ReplaySubscription[]) this.subscribers.getAndSet(TERMINATED)) {
                replayBuffer.replay(replay);
            }
        }
    }

    public boolean hasSubscribers() {
        return ((ReplaySubscription[]) this.subscribers.get()).length != 0;
    }

    int subscriberCount() {
        return ((ReplaySubscription[]) this.subscribers.get()).length;
    }

    @Nullable
    public Throwable getThrowable() {
        ReplayBuffer replayBuffer = this.buffer;
        return replayBuffer.isDone() ? replayBuffer.getError() : null;
    }

    public void cleanupBuffer() {
        this.buffer.trimHead();
    }

    public T getValue() {
        return this.buffer.getValue();
    }

    public Object[] getValues() {
        Object[] values = getValues(EMPTY_ARRAY);
        return values == EMPTY_ARRAY ? new Object[0] : values;
    }

    public T[] getValues(T[] tArr) {
        return this.buffer.getValues(tArr);
    }

    public boolean hasComplete() {
        ReplayBuffer replayBuffer = this.buffer;
        return replayBuffer.isDone() && replayBuffer.getError() == null;
    }

    public boolean hasThrowable() {
        ReplayBuffer replayBuffer = this.buffer;
        return replayBuffer.isDone() && replayBuffer.getError() != null;
    }

    public boolean hasValue() {
        return this.buffer.size() != 0;
    }

    int size() {
        return this.buffer.size();
    }

    boolean add(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription[] replaySubscriptionArr;
        Object obj;
        do {
            replaySubscriptionArr = (ReplaySubscription[]) this.subscribers.get();
            if (replaySubscriptionArr == TERMINATED) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            obj = new ReplaySubscription[(length + 1)];
            System.arraycopy(replaySubscriptionArr, 0, obj, 0, length);
            obj[length] = replaySubscription;
        } while (!this.subscribers.compareAndSet(replaySubscriptionArr, obj));
        return true;
    }

    void remove(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription[] replaySubscriptionArr;
        Object obj;
        do {
            replaySubscriptionArr = (ReplaySubscription[]) this.subscribers.get();
            if (replaySubscriptionArr == TERMINATED) {
                break;
            } else if (replaySubscriptionArr == EMPTY) {
                break;
            } else {
                int length = replaySubscriptionArr.length;
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (replaySubscriptionArr[i2] == replaySubscription) {
                        i = i2;
                        break;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        obj = EMPTY;
                    } else {
                        Object obj2 = new ReplaySubscription[(length - 1)];
                        System.arraycopy(replaySubscriptionArr, 0, obj2, 0, i);
                        System.arraycopy(replaySubscriptionArr, i + 1, obj2, i, (length - i) - 1);
                        obj = obj2;
                    }
                } else {
                    return;
                }
            }
        } while (!this.subscribers.compareAndSet(replaySubscriptionArr, obj));
    }
}
