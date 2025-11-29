package p471rx.subjects;

import com.zhihu.matisse.filter.Filter;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p471rx.Observable;
import p471rx.Observer;
import p471rx.Producer;
import p471rx.Scheduler;
import p471rx.Subscriber;
import p471rx.Subscription;
import p471rx.exceptions.Exceptions;
import p471rx.internal.operators.BackpressureUtils;
import p471rx.plugins.RxJavaHooks;
import p471rx.schedulers.Schedulers;

/* renamed from: rx.subjects.ReplaySubject */
/* loaded from: classes2.dex */
public final class ReplaySubject<T> extends Subject<T, T> {
    private static final Object[] EMPTY_ARRAY = new Object[0];
    final ReplayState<T> state;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.subjects.ReplaySubject$ReplayBuffer */
    /* loaded from: classes2.dex */
    public interface ReplayBuffer<T> {
        void complete();

        void drain(ReplayProducer<T> replayProducer);

        Throwable error();

        void error(Throwable th);

        boolean isComplete();

        boolean isEmpty();

        T last();

        void next(T t);

        int size();

        T[] toArray(T[] tArr);
    }

    public static <T> ReplaySubject<T> create() {
        return create(16);
    }

    public static <T> ReplaySubject<T> create(int i) {
        if (i > 0) {
            return new ReplaySubject<>(new ReplayState(new ReplayUnboundedBuffer(i)));
        }
        throw new IllegalArgumentException("capacity > 0 required but it was " + i);
    }

    static <T> ReplaySubject<T> createUnbounded() {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeBoundBuffer(Filter.MAX)));
    }

    static <T> ReplaySubject<T> createUnboundedTime() {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeAndTimeBoundBuffer(Filter.MAX, Long.MAX_VALUE, Schedulers.immediate())));
    }

    public static <T> ReplaySubject<T> createWithSize(int i) {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeBoundBuffer(i)));
    }

    public static <T> ReplaySubject<T> createWithTime(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return createWithTimeAndSize(j, timeUnit, Filter.MAX, scheduler);
    }

    public static <T> ReplaySubject<T> createWithTimeAndSize(long j, TimeUnit timeUnit, int i, Scheduler scheduler) {
        return new ReplaySubject<>(new ReplayState(new ReplaySizeAndTimeBoundBuffer(i, timeUnit.toMillis(j), scheduler)));
    }

    ReplaySubject(ReplayState<T> replayState) {
        super(replayState);
        this.state = replayState;
    }

    @Override // p471rx.Observer
    public void onNext(T t) {
        this.state.onNext(t);
    }

    @Override // p471rx.Observer
    public void onError(Throwable th) {
        this.state.onError(th);
    }

    @Override // p471rx.Observer
    public void onCompleted() {
        this.state.onCompleted();
    }

    int subscriberCount() {
        return this.state.get().length;
    }

    @Override // p471rx.subjects.Subject
    public boolean hasObservers() {
        return this.state.get().length != 0;
    }

    public boolean hasThrowable() {
        return this.state.isTerminated() && this.state.buffer.error() != null;
    }

    public boolean hasCompleted() {
        return this.state.isTerminated() && this.state.buffer.error() == null;
    }

    public Throwable getThrowable() {
        if (this.state.isTerminated()) {
            return this.state.buffer.error();
        }
        return null;
    }

    public int size() {
        return this.state.buffer.size();
    }

    public boolean hasAnyValue() {
        return !this.state.buffer.isEmpty();
    }

    public boolean hasValue() {
        return hasAnyValue();
    }

    public T[] getValues(T[] tArr) {
        return this.state.buffer.toArray(tArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] getValues() {
        Object[] values = getValues(EMPTY_ARRAY);
        return values == EMPTY_ARRAY ? new Object[0] : values;
    }

    public T getValue() {
        return this.state.buffer.last();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.subjects.ReplaySubject$ReplayState */
    /* loaded from: classes2.dex */
    public static final class ReplayState<T> extends AtomicReference<ReplayProducer<T>[]> implements Observable.OnSubscribe<T>, Observer<T> {
        static final ReplayProducer[] EMPTY = new ReplayProducer[0];
        static final ReplayProducer[] TERMINATED = new ReplayProducer[0];
        private static final long serialVersionUID = 5952362471246910544L;
        final ReplayBuffer<T> buffer;

        @Override // p471rx.functions.Action1
        public /* bridge */ /* synthetic */ void call(Object obj) {
            call((Subscriber) ((Subscriber) obj));
        }

        public ReplayState(ReplayBuffer<T> replayBuffer) {
            this.buffer = replayBuffer;
            lazySet(EMPTY);
        }

        public void call(Subscriber<? super T> subscriber) {
            ReplayProducer<T> replayProducer = new ReplayProducer<>(subscriber, this);
            subscriber.add(replayProducer);
            subscriber.setProducer(replayProducer);
            if (!add(replayProducer) || !replayProducer.isUnsubscribed()) {
                this.buffer.drain(replayProducer);
            } else {
                remove(replayProducer);
            }
        }

        boolean add(ReplayProducer<T> replayProducer) {
            ReplayProducer<T>[] replayProducerArr;
            ReplayProducer[] replayProducerArr2;
            do {
                replayProducerArr = get();
                if (replayProducerArr == TERMINATED) {
                    return false;
                }
                int length = replayProducerArr.length;
                replayProducerArr2 = new ReplayProducer[length + 1];
                System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, length);
                replayProducerArr2[length] = replayProducer;
            } while (!compareAndSet(replayProducerArr, replayProducerArr2));
            return true;
        }

        void remove(ReplayProducer<T> replayProducer) {
            ReplayProducer<T>[] replayProducerArr;
            ReplayProducer[] replayProducerArr2;
            do {
                replayProducerArr = get();
                if (replayProducerArr != TERMINATED && replayProducerArr != EMPTY) {
                    int length = replayProducerArr.length;
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (replayProducerArr[i2] == replayProducer) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            replayProducerArr2 = EMPTY;
                        } else {
                            ReplayProducer[] replayProducerArr3 = new ReplayProducer[length - 1];
                            System.arraycopy(replayProducerArr, 0, replayProducerArr3, 0, i);
                            System.arraycopy(replayProducerArr, i + 1, replayProducerArr3, i, (length - i) - 1);
                            replayProducerArr2 = replayProducerArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(replayProducerArr, replayProducerArr2));
        }

        @Override // p471rx.Observer
        public void onNext(T t) {
            ReplayBuffer<T> replayBuffer = this.buffer;
            replayBuffer.next(t);
            for (ReplayProducer<T> replayProducer : get()) {
                replayBuffer.drain(replayProducer);
            }
        }

        @Override // p471rx.Observer
        public void onError(Throwable th) {
            ReplayBuffer<T> replayBuffer = this.buffer;
            replayBuffer.error(th);
            ArrayList arrayList = null;
            for (ReplayProducer<T> replayProducer : getAndSet(TERMINATED)) {
                try {
                    replayBuffer.drain(replayProducer);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
            Exceptions.throwIfAny(arrayList);
        }

        @Override // p471rx.Observer
        public void onCompleted() {
            ReplayBuffer<T> replayBuffer = this.buffer;
            replayBuffer.complete();
            for (ReplayProducer<T> replayProducer : getAndSet(TERMINATED)) {
                replayBuffer.drain(replayProducer);
            }
        }

        boolean isTerminated() {
            return get() == TERMINATED;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.subjects.ReplaySubject$ReplayUnboundedBuffer */
    /* loaded from: classes2.dex */
    public static final class ReplayUnboundedBuffer<T> implements ReplayBuffer<T> {
        final int capacity;
        volatile boolean done;
        Throwable error;
        final Object[] head;
        volatile int size;
        Object[] tail;
        int tailIndex;

        public ReplayUnboundedBuffer(int i) {
            this.capacity = i;
            Object[] objArr = new Object[i + 1];
            this.head = objArr;
            this.tail = objArr;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void next(T t) {
            if (!this.done) {
                int i = this.tailIndex;
                Object[] objArr = this.tail;
                if (i == objArr.length - 1) {
                    Object[] objArr2 = new Object[objArr.length];
                    objArr2[0] = t;
                    this.tailIndex = 1;
                    objArr[i] = objArr2;
                    this.tail = objArr2;
                } else {
                    objArr[i] = t;
                    this.tailIndex = i + 1;
                }
                this.size++;
            }
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void error(Throwable th) {
            if (this.done) {
                RxJavaHooks.onError(th);
                return;
            }
            this.error = th;
            this.done = true;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void complete() {
            this.done = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
            if (r17 != 0) goto L_0x0097;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
            if (r2.isUnsubscribed() == false) goto L_0x0077;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
            r20.node = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
            r11 = r19.done;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
            if (r10 != r19.size) goto L_0x0080;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
            r16 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
            r16 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0082, code lost:
            if (r11 == false) goto L_0x0094;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0084, code lost:
            if (r16 == false) goto L_0x0094;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0086, code lost:
            r20.node = null;
            r1 = r19.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x008a, code lost:
            if (r1 == null) goto L_0x0090;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x008c, code lost:
            r2.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
            r2.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0093, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0094, code lost:
            r11 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0097, code lost:
            r11 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x009b, code lost:
            if (r8 == r11) goto L_0x00ab;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a4, code lost:
            if (r6 == Long.MAX_VALUE) goto L_0x00ab;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00a6, code lost:
            p471rx.internal.operators.BackpressureUtils.produced(r20.requested, r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00ab, code lost:
            r20.index = r10;
            r20.tailIndex = r13;
            r20.node = r14;
            r5 = r20.addAndGet(-r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
            return;
         */
        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void drain(p471rx.subjects.ReplaySubject.ReplayProducer<T> r20) {
            /*
                r19 = this;
                r0 = r19
                r1 = r20
                int r2 = r20.getAndIncrement()
                if (r2 == 0) goto L_0x000b
                return
            L_0x000b:
                rx.Subscriber<? super T> r2 = r1.actual
                int r3 = r0.capacity
                r4 = 1
                r5 = 1
            L_0x0011:
                java.util.concurrent.atomic.AtomicLong r6 = r1.requested
                long r6 = r6.get()
                java.lang.Object r8 = r1.node
                java.lang.Object[] r8 = (java.lang.Object[]) r8
                if (r8 != 0) goto L_0x001f
                java.lang.Object[] r8 = r0.head
            L_0x001f:
                int r9 = r1.tailIndex
                int r10 = r1.index
                r14 = r8
                r13 = r9
                r8 = 0
            L_0x0027:
                r15 = 0
                int r17 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r17 == 0) goto L_0x006c
                boolean r18 = r2.isUnsubscribed()
                if (r18 == 0) goto L_0x0035
                r1.node = r15
                return
            L_0x0035:
                boolean r11 = r0.done
                int r12 = r0.size
                if (r10 != r12) goto L_0x003d
                r12 = 1
                goto L_0x003e
            L_0x003d:
                r12 = 0
            L_0x003e:
                if (r11 == 0) goto L_0x0050
                if (r12 == 0) goto L_0x0050
                r1.node = r15
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L_0x004c
                r2.onError(r1)
                goto L_0x004f
            L_0x004c:
                r2.onCompleted()
            L_0x004f:
                return
            L_0x0050:
                if (r12 == 0) goto L_0x0053
                goto L_0x006c
            L_0x0053:
                if (r13 != r3) goto L_0x005d
                r11 = r14[r13]
                java.lang.Object[] r11 = (java.lang.Object[]) r11
                r14 = r11
                r16 = 0
                goto L_0x005f
            L_0x005d:
                r16 = r13
            L_0x005f:
                r11 = r14[r16]
                r2.onNext(r11)
                r11 = 1
                long r8 = r8 + r11
                int r13 = r16 + 1
                int r10 = r10 + 1
                goto L_0x0027
            L_0x006c:
                if (r17 != 0) goto L_0x0097
                boolean r11 = r2.isUnsubscribed()
                if (r11 == 0) goto L_0x0077
                r1.node = r15
                return
            L_0x0077:
                boolean r11 = r0.done
                int r12 = r0.size
                if (r10 != r12) goto L_0x0080
                r16 = 1
                goto L_0x0082
            L_0x0080:
                r16 = 0
            L_0x0082:
                if (r11 == 0) goto L_0x0094
                if (r16 == 0) goto L_0x0094
                r1.node = r15
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L_0x0090
                r2.onError(r1)
                goto L_0x0093
            L_0x0090:
                r2.onCompleted()
            L_0x0093:
                return
            L_0x0094:
                r11 = 0
                goto L_0x0099
            L_0x0097:
                r11 = 0
            L_0x0099:
                int r15 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r15 == 0) goto L_0x00ab
                r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r15 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r15 == 0) goto L_0x00ab
                java.util.concurrent.atomic.AtomicLong r6 = r1.requested
                p471rx.internal.operators.BackpressureUtils.produced(r6, r8)
            L_0x00ab:
                r1.index = r10
                r1.tailIndex = r13
                r1.node = r14
                int r5 = -r5
                int r5 = r1.addAndGet(r5)
                if (r5 != 0) goto L_0x0011
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p471rx.subjects.ReplaySubject.ReplayUnboundedBuffer.drain(rx.subjects.ReplaySubject$ReplayProducer):void");
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public boolean isComplete() {
            return this.done;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public Throwable error() {
            return this.error;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public T last() {
            int i = this.size;
            if (i == 0) {
                return null;
            }
            Object[] objArr = this.head;
            int i2 = this.capacity;
            while (i >= i2) {
                objArr = objArr[i2];
                i -= i2;
            }
            return (T) objArr[i - 1];
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public int size() {
            return this.size;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public boolean isEmpty() {
            return this.size == 0;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public T[] toArray(T[] tArr) {
            int i = this.size;
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            Object[] objArr = this.head;
            int i2 = this.capacity;
            Object[] objArr2 = objArr;
            int i3 = 0;
            while (true) {
                int i4 = i3 + i2;
                if (i4 >= i) {
                    break;
                }
                System.arraycopy(objArr2, 0, tArr, i3, i2);
                objArr2 = objArr2[i2];
                i3 = i4;
            }
            System.arraycopy(objArr2, 0, tArr, i3, i - i3);
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }
    }

    /* renamed from: rx.subjects.ReplaySubject$ReplaySizeBoundBuffer */
    /* loaded from: classes2.dex */
    static final class ReplaySizeBoundBuffer<T> implements ReplayBuffer<T> {
        volatile boolean done;
        Throwable error;
        volatile Node<T> head;
        final int limit;
        int size;
        Node<T> tail;

        public ReplaySizeBoundBuffer(int i) {
            this.limit = i;
            Node<T> node = new Node<>(null);
            this.tail = node;
            this.head = node;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void next(T t) {
            Node<T> node = new Node<>(t);
            this.tail.set(node);
            this.tail = node;
            int i = this.size;
            if (i == this.limit) {
                this.head = this.head.get();
            } else {
                this.size = i + 1;
            }
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void error(Throwable th) {
            this.error = th;
            this.done = true;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void complete() {
            this.done = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
            if (r14 != 0) goto L_0x0086;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
            if (r2.isUnsubscribed() == false) goto L_0x006b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
            r18.node = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
            r3 = r17.done;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
            if (r7.get() != null) goto L_0x0074;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
            if (r3 == false) goto L_0x0086;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
            if (r12 == false) goto L_0x0086;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
            r18.node = null;
            r1 = r17.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
            if (r1 == null) goto L_0x0082;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x007e, code lost:
            r2.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
            r2.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0088, code lost:
            if (r10 == 0) goto L_0x0098;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
            if (r5 == Long.MAX_VALUE) goto L_0x0098;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
            p471rx.internal.operators.BackpressureUtils.produced(r18.requested, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
            r18.node = r7;
            r4 = r18.addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
            return;
         */
        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void drain(p471rx.subjects.ReplaySubject.ReplayProducer<T> r18) {
            /*
                r17 = this;
                r0 = r17
                r1 = r18
                int r2 = r18.getAndIncrement()
                if (r2 == 0) goto L_0x000b
                return
            L_0x000b:
                rx.Subscriber<? super T> r2 = r1.actual
                r4 = 1
            L_0x000e:
                java.util.concurrent.atomic.AtomicLong r5 = r1.requested
                long r5 = r5.get()
                java.lang.Object r7 = r1.node
                rx.subjects.ReplaySubject$ReplaySizeBoundBuffer$Node r7 = (p471rx.subjects.ReplaySubject.ReplaySizeBoundBuffer.Node) r7
                r8 = 0
                if (r7 != 0) goto L_0x0020
                rx.subjects.ReplaySubject$ReplaySizeBoundBuffer$Node<T> r7 = r0.head
                r10 = r8
                goto L_0x0021
            L_0x0020:
                r10 = r8
            L_0x0021:
                r12 = 0
                r13 = 0
                int r14 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
                if (r14 == 0) goto L_0x0060
                boolean r15 = r2.isUnsubscribed()
                if (r15 == 0) goto L_0x0030
                r1.node = r13
                return
            L_0x0030:
                boolean r15 = r0.done
                java.lang.Object r16 = r7.get()
                r3 = r16
                rx.subjects.ReplaySubject$ReplaySizeBoundBuffer$Node r3 = (p471rx.subjects.ReplaySubject.ReplaySizeBoundBuffer.Node) r3
                if (r3 != 0) goto L_0x003f
                r16 = 1
                goto L_0x0041
            L_0x003f:
                r16 = 0
            L_0x0041:
                if (r15 == 0) goto L_0x0053
                if (r16 == 0) goto L_0x0053
                r1.node = r13
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L_0x004f
                r2.onError(r1)
                goto L_0x0052
            L_0x004f:
                r2.onCompleted()
            L_0x0052:
                return
            L_0x0053:
                if (r16 == 0) goto L_0x0056
                goto L_0x0060
            L_0x0056:
                T r7 = r3.value
                r2.onNext(r7)
                r12 = 1
                long r10 = r10 + r12
                r7 = r3
                goto L_0x0021
            L_0x0060:
                if (r14 != 0) goto L_0x0086
                boolean r3 = r2.isUnsubscribed()
                if (r3 == 0) goto L_0x006b
                r1.node = r13
                return
            L_0x006b:
                boolean r3 = r0.done
                java.lang.Object r14 = r7.get()
                if (r14 != 0) goto L_0x0074
                r12 = 1
            L_0x0074:
                if (r3 == 0) goto L_0x0086
                if (r12 == 0) goto L_0x0086
                r1.node = r13
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L_0x0082
                r2.onError(r1)
                goto L_0x0085
            L_0x0082:
                r2.onCompleted()
            L_0x0085:
                return
            L_0x0086:
                int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r3 == 0) goto L_0x0098
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                if (r3 == 0) goto L_0x0098
                java.util.concurrent.atomic.AtomicLong r3 = r1.requested
                p471rx.internal.operators.BackpressureUtils.produced(r3, r10)
            L_0x0098:
                r1.node = r7
                int r3 = -r4
                int r4 = r1.addAndGet(r3)
                if (r4 != 0) goto L_0x000e
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p471rx.subjects.ReplaySubject.ReplaySizeBoundBuffer.drain(rx.subjects.ReplaySubject$ReplayProducer):void");
        }

        /* renamed from: rx.subjects.ReplaySubject$ReplaySizeBoundBuffer$Node */
        /* loaded from: classes2.dex */
        static final class Node<T> extends AtomicReference<Node<T>> {
            private static final long serialVersionUID = 3713592843205853725L;
            final T value;

            public Node(T t) {
                this.value = t;
            }
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public boolean isComplete() {
            return this.done;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public Throwable error() {
            return this.error;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public T last() {
            Node<T> node = this.head;
            while (true) {
                Node<T> node2 = node.get();
                if (node2 == null) {
                    return node.value;
                }
                node = node2;
            }
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public int size() {
            Node<T> node = this.head.get();
            int i = 0;
            while (node != null && i != Integer.MAX_VALUE) {
                node = node.get();
                i++;
            }
            return i;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public boolean isEmpty() {
            return this.head.get() == null;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList();
            for (Node<T> node = this.head.get(); node != null; node = node.get()) {
                arrayList.add(node.value);
            }
            return (T[]) arrayList.toArray(tArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.subjects.ReplaySubject$ReplaySizeAndTimeBoundBuffer */
    /* loaded from: classes2.dex */
    public static final class ReplaySizeAndTimeBoundBuffer<T> implements ReplayBuffer<T> {
        volatile boolean done;
        Throwable error;
        volatile TimedNode<T> head;
        final int limit;
        final long maxAgeMillis;
        final Scheduler scheduler;
        int size;
        TimedNode<T> tail;

        public ReplaySizeAndTimeBoundBuffer(int i, long j, Scheduler scheduler) {
            this.limit = i;
            TimedNode<T> timedNode = new TimedNode<>(null, 0L);
            this.tail = timedNode;
            this.head = timedNode;
            this.maxAgeMillis = j;
            this.scheduler = scheduler;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void next(T t) {
            TimedNode<T> timedNode;
            long now = this.scheduler.now();
            TimedNode<T> timedNode2 = new TimedNode<>(t, now);
            this.tail.set(timedNode2);
            this.tail = timedNode2;
            long j = now - this.maxAgeMillis;
            int i = this.size;
            TimedNode<T> timedNode3 = this.head;
            if (i == this.limit) {
                timedNode = timedNode3.get();
            } else {
                i++;
                timedNode = timedNode3;
            }
            while (true) {
                TimedNode<T> timedNode4 = timedNode.get();
                if (timedNode4 == null || timedNode4.timestamp > j) {
                    break;
                }
                i--;
                timedNode = timedNode4;
            }
            this.size = i;
            if (timedNode != timedNode3) {
                this.head = timedNode;
            }
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void error(Throwable th) {
            evictFinal();
            this.error = th;
            this.done = true;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public void complete() {
            evictFinal();
            this.done = true;
        }

        void evictFinal() {
            long now = this.scheduler.now() - this.maxAgeMillis;
            TimedNode<T> timedNode = this.head;
            TimedNode<T> timedNode2 = timedNode;
            while (true) {
                TimedNode<T> timedNode3 = timedNode2.get();
                if (timedNode3 == null || timedNode3.timestamp > now) {
                    break;
                }
                timedNode2 = timedNode3;
            }
            if (timedNode != timedNode2) {
                this.head = timedNode2;
            }
        }

        TimedNode<T> latestHead() {
            long now = this.scheduler.now() - this.maxAgeMillis;
            TimedNode<T> timedNode = this.head;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null || timedNode2.timestamp > now) {
                    break;
                }
                timedNode = timedNode2;
            }
            return timedNode;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
            if (r14 != 0) goto L_0x0088;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
            if (r2.isUnsubscribed() == false) goto L_0x006d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
            r18.node = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
            r3 = r17.done;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
            if (r7.get() != null) goto L_0x0076;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
            if (r3 == false) goto L_0x0088;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
            if (r12 == false) goto L_0x0088;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
            r18.node = null;
            r1 = r17.error;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007e, code lost:
            if (r1 == null) goto L_0x0084;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0080, code lost:
            r2.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0084, code lost:
            r2.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x008a, code lost:
            if (r10 == 0) goto L_0x009a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0093, code lost:
            if (r5 == Long.MAX_VALUE) goto L_0x009a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0095, code lost:
            p471rx.internal.operators.BackpressureUtils.produced(r18.requested, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x009a, code lost:
            r18.node = r7;
            r4 = r18.addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
            return;
         */
        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void drain(p471rx.subjects.ReplaySubject.ReplayProducer<T> r18) {
            /*
                r17 = this;
                r0 = r17
                r1 = r18
                int r2 = r18.getAndIncrement()
                if (r2 == 0) goto L_0x000b
                return
            L_0x000b:
                rx.Subscriber<? super T> r2 = r1.actual
                r4 = 1
            L_0x000e:
                java.util.concurrent.atomic.AtomicLong r5 = r1.requested
                long r5 = r5.get()
                java.lang.Object r7 = r1.node
                rx.subjects.ReplaySubject$ReplaySizeAndTimeBoundBuffer$TimedNode r7 = (p471rx.subjects.ReplaySubject.ReplaySizeAndTimeBoundBuffer.TimedNode) r7
                r8 = 0
                if (r7 != 0) goto L_0x0022
                rx.subjects.ReplaySubject$ReplaySizeAndTimeBoundBuffer$TimedNode r7 = r17.latestHead()
                r10 = r8
                goto L_0x0023
            L_0x0022:
                r10 = r8
            L_0x0023:
                r12 = 0
                r13 = 0
                int r14 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
                if (r14 == 0) goto L_0x0062
                boolean r15 = r2.isUnsubscribed()
                if (r15 == 0) goto L_0x0032
                r1.node = r13
                return
            L_0x0032:
                boolean r15 = r0.done
                java.lang.Object r16 = r7.get()
                r3 = r16
                rx.subjects.ReplaySubject$ReplaySizeAndTimeBoundBuffer$TimedNode r3 = (p471rx.subjects.ReplaySubject.ReplaySizeAndTimeBoundBuffer.TimedNode) r3
                if (r3 != 0) goto L_0x0041
                r16 = 1
                goto L_0x0043
            L_0x0041:
                r16 = 0
            L_0x0043:
                if (r15 == 0) goto L_0x0055
                if (r16 == 0) goto L_0x0055
                r1.node = r13
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L_0x0051
                r2.onError(r1)
                goto L_0x0054
            L_0x0051:
                r2.onCompleted()
            L_0x0054:
                return
            L_0x0055:
                if (r16 == 0) goto L_0x0058
                goto L_0x0062
            L_0x0058:
                T r7 = r3.value
                r2.onNext(r7)
                r12 = 1
                long r10 = r10 + r12
                r7 = r3
                goto L_0x0023
            L_0x0062:
                if (r14 != 0) goto L_0x0088
                boolean r3 = r2.isUnsubscribed()
                if (r3 == 0) goto L_0x006d
                r1.node = r13
                return
            L_0x006d:
                boolean r3 = r0.done
                java.lang.Object r14 = r7.get()
                if (r14 != 0) goto L_0x0076
                r12 = 1
            L_0x0076:
                if (r3 == 0) goto L_0x0088
                if (r12 == 0) goto L_0x0088
                r1.node = r13
                java.lang.Throwable r1 = r0.error
                if (r1 == 0) goto L_0x0084
                r2.onError(r1)
                goto L_0x0087
            L_0x0084:
                r2.onCompleted()
            L_0x0087:
                return
            L_0x0088:
                int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r3 == 0) goto L_0x009a
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                if (r3 == 0) goto L_0x009a
                java.util.concurrent.atomic.AtomicLong r3 = r1.requested
                p471rx.internal.operators.BackpressureUtils.produced(r3, r10)
            L_0x009a:
                r1.node = r7
                int r3 = -r4
                int r4 = r1.addAndGet(r3)
                if (r4 != 0) goto L_0x000e
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p471rx.subjects.ReplaySubject.ReplaySizeAndTimeBoundBuffer.drain(rx.subjects.ReplaySubject$ReplayProducer):void");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: rx.subjects.ReplaySubject$ReplaySizeAndTimeBoundBuffer$TimedNode */
        /* loaded from: classes2.dex */
        public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
            private static final long serialVersionUID = 3713592843205853725L;
            final long timestamp;
            final T value;

            public TimedNode(T t, long j) {
                this.value = t;
                this.timestamp = j;
            }
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public boolean isComplete() {
            return this.done;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public Throwable error() {
            return this.error;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public T last() {
            TimedNode<T> latestHead = latestHead();
            while (true) {
                TimedNode<T> timedNode = latestHead.get();
                if (timedNode == null) {
                    return latestHead.value;
                }
                latestHead = timedNode;
            }
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public int size() {
            TimedNode<T> timedNode = latestHead().get();
            int i = 0;
            while (timedNode != null && i != Integer.MAX_VALUE) {
                timedNode = timedNode.get();
                i++;
            }
            return i;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public boolean isEmpty() {
            return latestHead().get() == null;
        }

        @Override // p471rx.subjects.ReplaySubject.ReplayBuffer
        public T[] toArray(T[] tArr) {
            ArrayList arrayList = new ArrayList();
            for (TimedNode<T> timedNode = latestHead().get(); timedNode != null; timedNode = timedNode.get()) {
                arrayList.add(timedNode.value);
            }
            return (T[]) arrayList.toArray(tArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.subjects.ReplaySubject$ReplayProducer */
    /* loaded from: classes2.dex */
    public static final class ReplayProducer<T> extends AtomicInteger implements Producer, Subscription {
        private static final long serialVersionUID = -5006209596735204567L;
        final Subscriber<? super T> actual;
        int index;
        Object node;
        final AtomicLong requested = new AtomicLong();
        final ReplayState<T> state;
        int tailIndex;

        public ReplayProducer(Subscriber<? super T> subscriber, ReplayState<T> replayState) {
            this.actual = subscriber;
            this.state = replayState;
        }

        @Override // p471rx.Subscription
        public void unsubscribe() {
            this.state.remove(this);
        }

        @Override // p471rx.Subscription
        public boolean isUnsubscribed() {
            return this.actual.isUnsubscribed();
        }

        @Override // p471rx.Producer
        public void request(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                BackpressureUtils.getAndAddRequest(this.requested, j);
                this.state.buffer.drain(this);
            } else if (i < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j);
            }
        }
    }
}
