package io.reactivex.internal.operators.observable;

import f.a.a0.h;
import f.a.b0.c.f;
import f.a.b0.c.j;
import f.a.b0.c.k;
import f.a.b0.e.d.a;
import f.a.p;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableFlatMap<T, U> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    public final h<? super T, ? extends p<? extends U>> f14867c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f14868d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14869e;

    /* renamed from: f  reason: collision with root package name */
    public final int f14870f;

    /* loaded from: classes2.dex */
    public static final class InnerObserver<T, U> extends AtomicReference<b> implements r<U> {
        public static final long serialVersionUID = -4606175640614850599L;
        public volatile boolean done;
        public int fusionMode;
        public final long id;
        public final MergeObserver<T, U> parent;
        public volatile k<U> queue;

        public InnerObserver(MergeObserver<T, U> mergeObserver, long j) {
            this.id = j;
            this.parent = mergeObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // f.a.r
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (this.parent.errors.addThrowable(th)) {
                MergeObserver<T, U> mergeObserver = this.parent;
                if (!mergeObserver.delayErrors) {
                    mergeObserver.disposeAll();
                }
                this.done = true;
                this.parent.drain();
                return;
            }
            f.a.e0.a.b(th);
        }

        @Override // f.a.r
        public void onNext(U u) {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && (bVar instanceof f)) {
                f fVar = (f) bVar;
                int requestFusion = fVar.requestFusion(7);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = fVar;
                    this.done = true;
                    this.parent.drain();
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = fVar;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class MergeObserver<T, U> extends AtomicInteger implements b, r<T> {
        public static final long serialVersionUID = -2117620485640801370L;
        public final int bufferSize;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public volatile boolean done;
        public final r<? super U> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public long lastId;
        public int lastIndex;
        public final h<? super T, ? extends p<? extends U>> mapper;
        public final int maxConcurrency;
        public final AtomicReference<InnerObserver<?, ?>[]> observers;
        public volatile j<U> queue;
        public Queue<p<? extends U>> sources;
        public long uniqueId;
        public b upstream;
        public int wip;
        public static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
        public static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];

        public MergeObserver(r<? super U> rVar, h<? super T, ? extends p<? extends U>> hVar, boolean z, int i2, int i3) {
            this.downstream = rVar;
            this.mapper = hVar;
            this.delayErrors = z;
            this.maxConcurrency = i2;
            this.bufferSize = i3;
            if (i2 != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i2);
            }
            this.observers = new AtomicReference<>(EMPTY);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean addInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                if (innerObserverArr == CANCELLED) {
                    innerObserver.dispose();
                    return false;
                }
                int length = innerObserverArr.length;
                innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
            } while (!this.observers.compareAndSet(innerObserverArr, innerObserverArr2));
            return true;
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                return true;
            }
            Throwable th = this.errors.get();
            if (this.delayErrors || th == null) {
                return false;
            }
            disposeAll();
            Throwable terminate = this.errors.terminate();
            if (terminate != ExceptionHelper.f14923a) {
                this.downstream.onError(terminate);
            }
            return true;
        }

        @Override // f.a.y.b
        public void dispose() {
            Throwable terminate;
            if (!this.cancelled) {
                this.cancelled = true;
                if (disposeAll() && (terminate = this.errors.terminate()) != null && terminate != ExceptionHelper.f14923a) {
                    f.a.e0.a.b(terminate);
                }
            }
        }

        public boolean disposeAll() {
            InnerObserver<?, ?>[] andSet;
            this.upstream.dispose();
            InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
            InnerObserver<?, ?>[] innerObserverArr2 = CANCELLED;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.observers.getAndSet(innerObserverArr2)) == CANCELLED) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                innerObserver.dispose();
            }
            return true;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            int i2;
            r<? super U> rVar = this.downstream;
            int i3 = 1;
            while (!checkTerminate()) {
                j<U> jVar = this.queue;
                int i4 = 0;
                if (jVar != null) {
                    while (!checkTerminate()) {
                        Object obj = (U) jVar.poll();
                        if (obj != null) {
                            rVar.onNext(obj);
                            i4++;
                        }
                    }
                    return;
                }
                if (i4 == 0) {
                    boolean z = this.done;
                    j<U> jVar2 = this.queue;
                    InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
                    int length = innerObserverArr.length;
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            i2 = this.sources.size();
                        }
                    } else {
                        i2 = 0;
                    }
                    if (!z || !((jVar2 == null || jVar2.isEmpty()) && length == 0 && i2 == 0)) {
                        if (length != 0) {
                            long j = this.lastId;
                            int i5 = this.lastIndex;
                            if (length <= i5 || innerObserverArr[i5].id != j) {
                                if (length <= i5) {
                                    i5 = 0;
                                }
                                for (int i6 = 0; i6 < length && innerObserverArr[i5].id != j; i6++) {
                                    i5++;
                                    if (i5 == length) {
                                        i5 = 0;
                                    }
                                }
                                this.lastIndex = i5;
                                this.lastId = innerObserverArr[i5].id;
                                i5 = i5;
                            }
                            int i7 = i4;
                            for (int i8 = 0; i8 < length; i8++) {
                                if (!checkTerminate()) {
                                    InnerObserver<T, U> innerObserver = innerObserverArr[i5];
                                    k<U> kVar = innerObserver.queue;
                                    if (kVar != null) {
                                        while (true) {
                                            try {
                                                Object obj2 = (U) kVar.poll();
                                                if (obj2 == null) {
                                                    break;
                                                }
                                                rVar.onNext(obj2);
                                                if (checkTerminate()) {
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                f.a.z.a.b(th);
                                                innerObserver.dispose();
                                                this.errors.addThrowable(th);
                                                if (!checkTerminate()) {
                                                    removeInner(innerObserver);
                                                    i7++;
                                                    i5++;
                                                    if (i5 != length) {
                                                    }
                                                } else {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    boolean z2 = innerObserver.done;
                                    k<U> kVar2 = innerObserver.queue;
                                    if (z2 && (kVar2 == null || kVar2.isEmpty())) {
                                        removeInner(innerObserver);
                                        if (!checkTerminate()) {
                                            i7++;
                                        } else {
                                            return;
                                        }
                                    }
                                    int i9 = i5 + 1;
                                    if (i9 != length) {
                                        i5 = i9;
                                    }
                                    i5 = 0;
                                } else {
                                    return;
                                }
                            }
                            this.lastIndex = i5;
                            this.lastId = innerObserverArr[i5].id;
                            i4 = i7;
                        }
                        if (i4 == 0) {
                            i3 = addAndGet(-i3);
                            if (i3 == 0) {
                                return;
                            }
                        } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                            subscribeMore(i4);
                        }
                    } else {
                        Throwable terminate = this.errors.terminate();
                        if (terminate == ExceptionHelper.f14923a) {
                            return;
                        }
                        if (terminate == null) {
                            rVar.onComplete();
                            return;
                        } else {
                            rVar.onError(terminate);
                            return;
                        }
                    }
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    subscribeMore(i4);
                }
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (this.done) {
                f.a.e0.a.b(th);
            } else if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                f.a.e0.a.b(th);
            }
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.done) {
                try {
                    Object apply = this.mapper.apply(t);
                    f.a.b0.b.b.a(apply, "The mapper returned a null ObservableSource");
                    p<? extends U> pVar = (p) apply;
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            if (this.wip == this.maxConcurrency) {
                                this.sources.offer(pVar);
                                return;
                            }
                            this.wip++;
                        }
                    }
                    subscribeInner(pVar);
                } catch (Throwable th) {
                    f.a.z.a.b(th);
                    this.upstream.dispose();
                    onError(th);
                }
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void removeInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver<?, ?>[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                int length = innerObserverArr.length;
                if (length != 0) {
                    int i2 = -1;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        } else if (innerObserverArr[i3] == innerObserver) {
                            i2 = i3;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (i2 >= 0) {
                        if (length == 1) {
                            innerObserverArr2 = EMPTY;
                        } else {
                            InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[length - 1];
                            System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i2);
                            System.arraycopy(innerObserverArr, i2 + 1, innerObserverArr3, i2, (length - i2) - 1);
                            innerObserverArr2 = innerObserverArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.observers.compareAndSet(innerObserverArr, innerObserverArr2));
        }

        public void subscribeInner(p<? extends U> pVar) {
            p<? extends U> poll;
            while (pVar instanceof Callable) {
                if (tryEmitScalar((Callable) pVar) && this.maxConcurrency != Integer.MAX_VALUE) {
                    boolean z = false;
                    synchronized (this) {
                        poll = this.sources.poll();
                        if (poll == null) {
                            this.wip--;
                            z = true;
                        }
                    }
                    if (z) {
                        drain();
                        return;
                    }
                    pVar = poll;
                } else {
                    return;
                }
            }
            long j = this.uniqueId;
            this.uniqueId = 1 + j;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j);
            if (addInner(innerObserver)) {
                pVar.a(innerObserver);
            }
        }

        public void subscribeMore(int i2) {
            while (true) {
                int i3 = i2 - 1;
                if (i2 != 0) {
                    synchronized (this) {
                        p<? extends U> poll = this.sources.poll();
                        if (poll == null) {
                            this.wip--;
                        } else {
                            subscribeInner(poll);
                        }
                    }
                    i2 = i3;
                } else {
                    return;
                }
            }
        }

        public void tryEmit(U u, InnerObserver<T, U> innerObserver) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                k kVar = innerObserver.queue;
                if (kVar == null) {
                    kVar = new f.a.b0.f.a(this.bufferSize);
                    innerObserver.queue = kVar;
                }
                kVar.offer(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            } else {
                this.downstream.onNext(u);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            drainLoop();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [f.a.b0.c.k] */
        public boolean tryEmitScalar(Callable<? extends U> callable) {
            SpscArrayQueue spscArrayQueue;
            try {
                Object call = callable.call();
                if (call == null) {
                    return true;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    j<U> jVar = this.queue;
                    j<U> jVar2 = jVar;
                    if (jVar == null) {
                        int i2 = this.maxConcurrency;
                        if (i2 == Integer.MAX_VALUE) {
                            spscArrayQueue = new f.a.b0.f.a(this.bufferSize);
                        } else {
                            spscArrayQueue = new SpscArrayQueue(i2);
                        }
                        this.queue = spscArrayQueue;
                        jVar2 = spscArrayQueue;
                    }
                    if (!jVar2.offer(call)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    } else if (getAndIncrement() != 0) {
                        return false;
                    }
                } else {
                    this.downstream.onNext(call);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                }
                drainLoop();
                return true;
            } catch (Throwable th) {
                f.a.z.a.b(th);
                this.errors.addThrowable(th);
                drain();
                return true;
            }
        }
    }

    public ObservableFlatMap(p<T> pVar, h<? super T, ? extends p<? extends U>> hVar, boolean z, int i2, int i3) {
        super(pVar);
        this.f14867c = hVar;
        this.f14868d = z;
        this.f14869e = i2;
        this.f14870f = i3;
    }

    @Override // f.a.m
    public void b(r<? super U> rVar) {
        if (!ObservableScalarXMap.a(this.f14330b, rVar, this.f14867c)) {
            this.f14330b.a(new MergeObserver(rVar, this.f14867c, this.f14868d, this.f14869e, this.f14870f));
        }
    }
}
