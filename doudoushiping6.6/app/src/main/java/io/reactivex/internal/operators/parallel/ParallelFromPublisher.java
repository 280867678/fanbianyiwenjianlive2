package io.reactivex.internal.operators.parallel;

import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.parallel.AbstractC18562a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class ParallelFromPublisher<T> extends AbstractC18562a<T> {

    /* renamed from: a */
    final AbstractC20359b<? extends T> f58516a;

    /* renamed from: b */
    final int f58517b;

    /* renamed from: c */
    final int f58518c;

    public ParallelFromPublisher(AbstractC20359b<? extends T> bVar, int i, int i2) {
        this.f58516a = bVar;
        this.f58517b = i;
        this.f58518c = i2;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58517b;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super T>[] cVarArr) {
        if (m15900b(cVarArr)) {
            this.f58516a.subscribe(new ParallelDispatcher(cVarArr, this.f58518c));
        }
    }

    /* loaded from: classes.dex */
    static final class ParallelDispatcher<T> extends AtomicInteger implements AbstractC18541o<T> {
        private static final long serialVersionUID = -4470634016609963609L;
        volatile boolean cancelled;
        volatile boolean done;
        final long[] emissions;
        Throwable error;
        int index;
        final int limit;
        final int prefetch;
        int produced;
        AbstractC17831o<T> queue;
        final AtomicLongArray requests;

        /* renamed from: s */
        AbstractC20361d f58519s;
        int sourceMode;
        final AtomicInteger subscriberCount = new AtomicInteger();
        final AbstractC20360c<? super T>[] subscribers;

        ParallelDispatcher(AbstractC20360c<? super T>[] cVarArr, int i) {
            this.subscribers = cVarArr;
            this.prefetch = i;
            this.limit = i - (i >> 2);
            int length = cVarArr.length;
            int i2 = length + length;
            this.requests = new AtomicLongArray(i2 + 1);
            this.requests.lazySet(i2, length);
            this.emissions = new long[length];
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58519s, dVar)) {
                this.f58519s = dVar;
                if (dVar instanceof AbstractC17828l) {
                    AbstractC17828l lVar = (AbstractC17828l) dVar;
                    int requestFusion = lVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        setupSubscribers();
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        setupSubscribers();
                        dVar.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                setupSubscribers();
                dVar.request(this.prefetch);
            }
        }

        void setupSubscribers() {
            AbstractC20360c<? super T>[] cVarArr = this.subscribers;
            int length = cVarArr.length;
            int i = 0;
            while (i < length && !this.cancelled) {
                int i2 = i + 1;
                this.subscriberCount.lazySet(i2);
                cVarArr[i].onSubscribe(new C18399a(i, length));
                i = i2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher$a */
        /* loaded from: classes.dex */
        public final class C18399a implements AbstractC20361d {

            /* renamed from: a */
            final int f58520a;

            /* renamed from: b */
            final int f58521b;

            C18399a(int i, int i2) {
                this.f58520a = i;
                this.f58521b = i2;
            }

            @Override // org.p551b.AbstractC20361d
            public void request(long j) {
                long j2;
                if (SubscriptionHelper.validate(j)) {
                    AtomicLongArray atomicLongArray = ParallelDispatcher.this.requests;
                    do {
                        j2 = atomicLongArray.get(this.f58520a);
                        if (j2 != Long.MAX_VALUE) {
                        } else {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f58520a, j2, C18521b.m16578a(j2, j)));
                    if (ParallelDispatcher.this.subscriberCount.get() == this.f58521b) {
                        ParallelDispatcher.this.drain();
                    }
                }
            }

            @Override // org.p551b.AbstractC20361d
            public void cancel() {
                if (ParallelDispatcher.this.requests.compareAndSet(this.f58520a + this.f58521b, 0L, 1L)) {
                    ParallelDispatcher parallelDispatcher = ParallelDispatcher.this;
                    int i = this.f58521b;
                    parallelDispatcher.cancel(i + i);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.sourceMode != 0 || this.queue.offer(t)) {
                drain();
                return;
            }
            this.f58519s.cancel();
            onError(new MissingBackpressureException("Queue is full?"));
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.done = true;
            drain();
        }

        void cancel(int i) {
            if (this.requests.decrementAndGet(i) == 0) {
                this.cancelled = true;
                this.f58519s.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        void drainAsync() {
            Throwable th;
            AbstractC17831o<T> oVar = this.queue;
            AbstractC20360c<? super T>[] cVarArr = this.subscribers;
            AtomicLongArray atomicLongArray = this.requests;
            long[] jArr = this.emissions;
            int length = jArr.length;
            int i = this.index;
            int i2 = this.produced;
            int i3 = 1;
            while (true) {
                int i4 = 0;
                int i5 = i2;
                int i6 = 0;
                while (!this.cancelled) {
                    boolean z = this.done;
                    if (!z || (th = this.error) == null) {
                        boolean isEmpty = oVar.isEmpty();
                        if (!z || !isEmpty) {
                            if (!isEmpty) {
                                long j = atomicLongArray.get(i);
                                long j2 = jArr[i];
                                if (j == j2 || atomicLongArray.get(length + i) != 0) {
                                    i6++;
                                } else {
                                    try {
                                        T poll = oVar.poll();
                                        if (poll != null) {
                                            cVarArr[i].onNext(poll);
                                            jArr[i] = j2 + 1;
                                            int i7 = i5 + 1;
                                            if (i7 == this.limit) {
                                                this.f58519s.request(i7);
                                                i7 = 0;
                                            }
                                            i5 = i7;
                                            i6 = 0;
                                        }
                                    } catch (Throwable th2) {
                                        C17797a.m17024b(th2);
                                        this.f58519s.cancel();
                                        int length2 = cVarArr.length;
                                        while (i4 < length2) {
                                            cVarArr[i4].onError(th2);
                                            i4++;
                                        }
                                        return;
                                    }
                                }
                                i++;
                                if (i == length) {
                                    i = 0;
                                    continue;
                                }
                                if (i6 == length) {
                                }
                            }
                            i2 = i5;
                            int i8 = get();
                            if (i8 == i3) {
                                this.index = i;
                                this.produced = i2;
                                i3 = addAndGet(-i3);
                                if (i3 == 0) {
                                    return;
                                }
                            } else {
                                i3 = i8;
                            }
                        } else {
                            int length3 = cVarArr.length;
                            while (i4 < length3) {
                                cVarArr[i4].onComplete();
                                i4++;
                            }
                            return;
                        }
                    } else {
                        oVar.clear();
                        int length4 = cVarArr.length;
                        while (i4 < length4) {
                            cVarArr[i4].onError(th);
                            i4++;
                        }
                        return;
                    }
                }
                oVar.clear();
                return;
            }
        }

        void drainSync() {
            AbstractC17831o<T> oVar = this.queue;
            AbstractC20360c<? super T>[] cVarArr = this.subscribers;
            AtomicLongArray atomicLongArray = this.requests;
            long[] jArr = this.emissions;
            int length = jArr.length;
            int i = this.index;
            int i2 = 1;
            while (true) {
                int i3 = 0;
                int i4 = 0;
                while (!this.cancelled) {
                    if (oVar.isEmpty()) {
                        int length2 = cVarArr.length;
                        while (i3 < length2) {
                            cVarArr[i3].onComplete();
                            i3++;
                        }
                        return;
                    }
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j == j2 || atomicLongArray.get(length + i) != 0) {
                        i4++;
                    } else {
                        try {
                            T poll = oVar.poll();
                            if (poll == null) {
                                int length3 = cVarArr.length;
                                while (i3 < length3) {
                                    cVarArr[i3].onComplete();
                                    i3++;
                                }
                                return;
                            }
                            cVarArr[i].onNext(poll);
                            jArr[i] = j2 + 1;
                            i4 = 0;
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            this.f58519s.cancel();
                            int length4 = cVarArr.length;
                            while (i3 < length4) {
                                cVarArr[i3].onError(th);
                                i3++;
                            }
                            return;
                        }
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                        continue;
                    }
                    if (i4 == length) {
                        int i5 = get();
                        if (i5 == i2) {
                            this.index = i;
                            i2 = addAndGet(-i2);
                            if (i2 == 0) {
                                return;
                            }
                        } else {
                            i2 = i5;
                        }
                    }
                }
                oVar.clear();
                return;
            }
        }

        void drain() {
            if (getAndIncrement() == 0) {
                if (this.sourceMode == 1) {
                    drainSync();
                } else {
                    drainAsync();
                }
            }
        }
    }
}
