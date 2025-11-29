package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ReplaySubject<T> extends Subject<T> {
    static final ReplayDisposable[] EMPTY = new ReplayDisposable[0];
    private static final Object[] EMPTY_ARRAY = new Object[0];
    static final ReplayDisposable[] TERMINATED = new ReplayDisposable[0];
    final ReplayBuffer<T> buffer;
    boolean done;
    final AtomicReference<ReplayDisposable<T>[]> observers = new AtomicReference(EMPTY);

    static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        Node(T t) {
            this.value = t;
        }
    }

    interface ReplayBuffer<T> {
        void add(T t);

        void addFinal(Object obj);

        boolean compareAndSet(Object obj, Object obj2);

        Object get();

        @Nullable
        T getValue();

        T[] getValues(T[] tArr);

        void replay(ReplayDisposable<T> replayDisposable);

        int size();

        void trimHead();
    }

    static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = 466549804534799122L;
        volatile boolean cancelled;
        final Observer<? super T> downstream;
        Object index;
        final ReplaySubject<T> state;

        ReplayDisposable(Observer<? super T> observer, ReplaySubject<T> replaySubject) {
            this.downstream = observer;
            this.state = replaySubject;
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.remove(this);
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = -8056260896137901749L;
        volatile boolean done;
        volatile TimedNode<Object> head;
        final long maxAge;
        final int maxSize;
        final Scheduler scheduler;
        int size;
        TimedNode<Object> tail;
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
            r3 = (io.reactivex.subjects.ReplaySubject.TimedNode) r3;
            r4 = r3.get();
            r5 = 0;
            r7 = 0;
            if (r4 != 0) goto L_0x0032;
        L_0x001c:
            r0 = r2.value;
            if (r0 == 0) goto L_0x002f;
        L_0x0020:
            r0 = new io.reactivex.subjects.ReplaySubject$TimedNode;
            r0.<init>(r7, r5);
            r1 = r2.get();
            r0.lazySet(r1);
            r10.head = r0;
            goto L_0x004d;
        L_0x002f:
            r10.head = r2;
            goto L_0x004d;
        L_0x0032:
            r8 = r3.time;
            r4 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1));
            if (r4 <= 0) goto L_0x004e;
        L_0x0038:
            r0 = r2.value;
            if (r0 == 0) goto L_0x004b;
        L_0x003c:
            r0 = new io.reactivex.subjects.ReplaySubject$TimedNode;
            r0.<init>(r7, r5);
            r1 = r2.get();
            r0.lazySet(r1);
            r10.head = r0;
            goto L_0x004d;
        L_0x004b:
            r10.head = r2;
        L_0x004d:
            return;
        L_0x004e:
            r2 = r3;
            goto L_0x000d;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.ReplaySubject.SizeAndTimeBoundReplayBuffer.trimFinal():void");
        }

        public void add(T t) {
            TimedNode timedNode = new TimedNode(t, this.scheduler.now(this.unit));
            t = this.tail;
            this.tail = timedNode;
            this.size++;
            t.set(timedNode);
            trim();
        }

        public void addFinal(Object obj) {
            TimedNode timedNode = new TimedNode(obj, Long.MAX_VALUE);
            obj = this.tail;
            this.tail = timedNode;
            this.size++;
            obj.lazySet(timedNode);
            trimFinal();
            this.done = true;
        }

        public void trimHead() {
            AtomicReference atomicReference = this.head;
            if (atomicReference.value != null) {
                AtomicReference timedNode = new TimedNode(null, 0);
                timedNode.lazySet(atomicReference.get());
                this.head = timedNode;
            }
        }

        @Nullable
        public T getValue() {
            AtomicReference atomicReference = this.head;
            TimedNode timedNode = null;
            while (true) {
                AtomicReference atomicReference2 = (TimedNode) atomicReference.get();
                if (atomicReference2 == null) {
                    break;
                }
                AtomicReference atomicReference3 = atomicReference;
                atomicReference = atomicReference2;
            }
            if (atomicReference.time < this.scheduler.now(this.unit) - this.maxAge) {
                return null;
            }
            T t = atomicReference.value;
            if (t == null) {
                return null;
            }
            if (!NotificationLite.isComplete(t)) {
                if (!NotificationLite.isError(t)) {
                    return t;
                }
            }
            return timedNode.value;
        }

        TimedNode<Object> getHead() {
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

        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                Observer observer = replayDisposable.downstream;
                TimedNode timedNode = (TimedNode) replayDisposable.index;
                if (timedNode == null) {
                    timedNode = getHead();
                }
                int i = 1;
                while (!replayDisposable.cancelled) {
                    while (!replayDisposable.cancelled) {
                        TimedNode timedNode2 = (TimedNode) timedNode.get();
                        if (timedNode2 != null) {
                            Object obj = timedNode2.value;
                            if (this.done && timedNode2.get() == null) {
                                if (NotificationLite.isComplete(obj)) {
                                    observer.onComplete();
                                } else {
                                    observer.onError(NotificationLite.getError(obj));
                                }
                                replayDisposable.index = null;
                                replayDisposable.cancelled = true;
                                return;
                            }
                            observer.onNext(obj);
                            timedNode = timedNode2;
                        } else if (timedNode.get() == null) {
                            replayDisposable.index = timedNode;
                            i = replayDisposable.addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        }
                    }
                    replayDisposable.index = null;
                    return;
                }
                replayDisposable.index = null;
            }
        }

        public int size() {
            return size(getHead());
        }

        int size(TimedNode<Object> timedNode) {
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                TimedNode<Object> timedNode2 = (TimedNode) timedNode.get();
                if (timedNode2 == null) {
                    timedNode = timedNode.value;
                    return (NotificationLite.isComplete(timedNode) || NotificationLite.isError(timedNode) != null) ? i - 1 : i;
                } else {
                    i++;
                    timedNode = timedNode2;
                }
            }
            return i;
        }
    }

    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        volatile boolean done;
        volatile Node<Object> head;
        final int maxSize;
        int size;
        Node<Object> tail;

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

        public void add(T t) {
            Node node = new Node(t);
            t = this.tail;
            this.tail = node;
            this.size++;
            t.set(node);
            trim();
        }

        public void addFinal(Object obj) {
            Node node = new Node(obj);
            obj = this.tail;
            this.tail = node;
            this.size++;
            obj.lazySet(node);
            trimHead();
            this.done = true;
        }

        public void trimHead() {
            AtomicReference atomicReference = this.head;
            if (atomicReference.value != null) {
                AtomicReference node = new Node(null);
                node.lazySet(atomicReference.get());
                this.head = node;
            }
        }

        @Nullable
        public T getValue() {
            AtomicReference atomicReference = this.head;
            Node node = null;
            while (true) {
                AtomicReference atomicReference2 = (Node) atomicReference.get();
                if (atomicReference2 == null) {
                    break;
                }
                AtomicReference atomicReference3 = atomicReference;
                atomicReference = atomicReference2;
            }
            T t = atomicReference.value;
            if (t == null) {
                return null;
            }
            if (!NotificationLite.isComplete(t)) {
                if (!NotificationLite.isError(t)) {
                    return t;
                }
            }
            return node.value;
        }

        public T[] getValues(T[] tArr) {
            AtomicReference atomicReference = this.head;
            int size = size();
            int i = 0;
            if (size != 0) {
                if (tArr.length < size) {
                    tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), size);
                }
                while (i != size) {
                    Node node = (Node) atomicReference.get();
                    tArr[i] = node.value;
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

        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                Observer observer = replayDisposable.downstream;
                AtomicReference atomicReference = (Node) replayDisposable.index;
                if (atomicReference == null) {
                    atomicReference = this.head;
                }
                int i = 1;
                while (!replayDisposable.cancelled) {
                    AtomicReference atomicReference2 = (Node) atomicReference.get();
                    if (atomicReference2 != null) {
                        Object obj = atomicReference2.value;
                        if (this.done && atomicReference2.get() == null) {
                            if (NotificationLite.isComplete(obj)) {
                                observer.onComplete();
                            } else {
                                observer.onError(NotificationLite.getError(obj));
                            }
                            replayDisposable.index = null;
                            replayDisposable.cancelled = true;
                            return;
                        }
                        observer.onNext(obj);
                        atomicReference = atomicReference2;
                    } else if (atomicReference.get() == null) {
                        replayDisposable.index = atomicReference;
                        i = replayDisposable.addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.index = null;
            }
        }

        public int size() {
            AtomicReference atomicReference = this.head;
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                AtomicReference atomicReference2 = (Node) atomicReference.get();
                if (atomicReference2 == null) {
                    Object obj = atomicReference.value;
                    return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i - 1 : i;
                } else {
                    i++;
                    atomicReference = atomicReference2;
                }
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

    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;

        public void trimHead() {
        }

        UnboundedReplayBuffer(int i) {
            this.buffer = new ArrayList(ObjectHelper.verifyPositive(i, "capacityHint"));
        }

        public void add(T t) {
            this.buffer.add(t);
            this.size++;
        }

        public void addFinal(Object obj) {
            this.buffer.add(obj);
            trimHead();
            this.size += 1;
            this.done = true;
        }

        @Nullable
        public T getValue() {
            int i = this.size;
            if (i == 0) {
                return null;
            }
            List list = this.buffer;
            T t = list.get(i - 1);
            if (!NotificationLite.isComplete(t)) {
                if (!NotificationLite.isError(t)) {
                    return t;
                }
            }
            if (i == 1) {
                return null;
            }
            return list.get(i - 2);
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
            Object obj = list.get(i - 1);
            if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
                i--;
                if (i == 0) {
                    if (tArr.length != 0) {
                        tArr[0] = null;
                    }
                    return tArr;
                }
            }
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

        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                List list = this.buffer;
                Observer observer = replayDisposable.downstream;
                Integer num = (Integer) replayDisposable.index;
                int i = 0;
                if (num != null) {
                    i = num.intValue();
                } else {
                    replayDisposable.index = Integer.valueOf(0);
                }
                int i2 = 1;
                while (!replayDisposable.cancelled) {
                    int i3 = this.size;
                    while (i3 != i) {
                        if (replayDisposable.cancelled) {
                            replayDisposable.index = null;
                            return;
                        }
                        Object obj = list.get(i);
                        if (this.done) {
                            int i4 = i + 1;
                            if (i4 == i3) {
                                i3 = this.size;
                                if (i4 == i3) {
                                    if (NotificationLite.isComplete(obj)) {
                                        observer.onComplete();
                                    } else {
                                        observer.onError(NotificationLite.getError(obj));
                                    }
                                    replayDisposable.index = null;
                                    replayDisposable.cancelled = true;
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                        observer.onNext(obj);
                        i++;
                    }
                    if (i == this.size) {
                        replayDisposable.index = Integer.valueOf(i);
                        i2 = replayDisposable.addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.index = null;
            }
        }

        public int size() {
            int i = this.size;
            if (i == 0) {
                return 0;
            }
            int i2 = i - 1;
            Object obj = this.buffer.get(i2);
            if (!NotificationLite.isComplete(obj)) {
                if (!NotificationLite.isError(obj)) {
                    return i;
                }
            }
            return i2;
        }
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> create() {
        return new ReplaySubject(new UnboundedReplayBuffer(16));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> create(int i) {
        return new ReplaySubject(new UnboundedReplayBuffer(i));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> createWithSize(int i) {
        return new ReplaySubject(new SizeBoundReplayBuffer(i));
    }

    static <T> ReplaySubject<T> createUnbounded() {
        return new ReplaySubject(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> createWithTime(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return new ReplaySubject(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, j, timeUnit, scheduler));
    }

    @CheckReturnValue
    @NonNull
    public static <T> ReplaySubject<T> createWithTimeAndSize(long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return new ReplaySubject(new SizeAndTimeBoundReplayBuffer(i, j, timeUnit, scheduler));
    }

    ReplaySubject(ReplayBuffer<T> replayBuffer) {
        this.buffer = replayBuffer;
    }

    protected void subscribeActual(Observer<? super T> observer) {
        ReplayDisposable replayDisposable = new ReplayDisposable(observer, this);
        observer.onSubscribe(replayDisposable);
        if (replayDisposable.cancelled == null) {
            if (add(replayDisposable) == null || replayDisposable.cancelled == null) {
                this.buffer.replay(replayDisposable);
            } else {
                remove(replayDisposable);
            }
        }
    }

    public void onSubscribe(Disposable disposable) {
        if (this.done) {
            disposable.dispose();
        }
    }

    public void onNext(T t) {
        ObjectHelper.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.done) {
            ReplayBuffer replayBuffer = this.buffer;
            replayBuffer.add(t);
            for (ReplayDisposable replay : (ReplayDisposable[]) this.observers.get()) {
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
        th = NotificationLite.error(th);
        ReplayBuffer replayBuffer = this.buffer;
        replayBuffer.addFinal(th);
        for (ReplayDisposable replay : terminate(th)) {
            replayBuffer.replay(replay);
        }
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            Object complete = NotificationLite.complete();
            ReplayBuffer replayBuffer = this.buffer;
            replayBuffer.addFinal(complete);
            for (ReplayDisposable replay : terminate(complete)) {
                replayBuffer.replay(replay);
            }
        }
    }

    public boolean hasObservers() {
        return ((ReplayDisposable[]) this.observers.get()).length != 0;
    }

    int observerCount() {
        return ((ReplayDisposable[]) this.observers.get()).length;
    }

    @Nullable
    public Throwable getThrowable() {
        Object obj = this.buffer.get();
        return NotificationLite.isError(obj) ? NotificationLite.getError(obj) : null;
    }

    @Nullable
    public T getValue() {
        return this.buffer.getValue();
    }

    public void cleanupBuffer() {
        this.buffer.trimHead();
    }

    public Object[] getValues() {
        Object[] values = getValues(EMPTY_ARRAY);
        return values == EMPTY_ARRAY ? new Object[0] : values;
    }

    public T[] getValues(T[] tArr) {
        return this.buffer.getValues(tArr);
    }

    public boolean hasComplete() {
        return NotificationLite.isComplete(this.buffer.get());
    }

    public boolean hasThrowable() {
        return NotificationLite.isError(this.buffer.get());
    }

    public boolean hasValue() {
        return this.buffer.size() != 0;
    }

    int size() {
        return this.buffer.size();
    }

    boolean add(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable[] replayDisposableArr;
        Object obj;
        do {
            replayDisposableArr = (ReplayDisposable[]) this.observers.get();
            if (replayDisposableArr == TERMINATED) {
                return false;
            }
            int length = replayDisposableArr.length;
            obj = new ReplayDisposable[(length + 1)];
            System.arraycopy(replayDisposableArr, 0, obj, 0, length);
            obj[length] = replayDisposable;
        } while (!this.observers.compareAndSet(replayDisposableArr, obj));
        return true;
    }

    void remove(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable[] replayDisposableArr;
        Object obj;
        do {
            replayDisposableArr = (ReplayDisposable[]) this.observers.get();
            if (replayDisposableArr == TERMINATED) {
                break;
            } else if (replayDisposableArr == EMPTY) {
                break;
            } else {
                int length = replayDisposableArr.length;
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (replayDisposableArr[i2] == replayDisposable) {
                        i = i2;
                        break;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        obj = EMPTY;
                    } else {
                        Object obj2 = new ReplayDisposable[(length - 1)];
                        System.arraycopy(replayDisposableArr, 0, obj2, 0, i);
                        System.arraycopy(replayDisposableArr, i + 1, obj2, i, (length - i) - 1);
                        obj = obj2;
                    }
                } else {
                    return;
                }
            }
        } while (!this.observers.compareAndSet(replayDisposableArr, obj));
    }

    ReplayDisposable<T>[] terminate(Object obj) {
        if (this.buffer.compareAndSet(null, obj) != null) {
            return (ReplayDisposable[]) this.observers.getAndSet(TERMINATED);
        }
        return TERMINATED;
    }
}
