package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableFlatMapMaybe<T, R> extends AbstractC17985a<T, R> {

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> f56803c;

    /* renamed from: d */
    final boolean f56804d;

    /* renamed from: e */
    final int f56805e;

    public FlowableFlatMapMaybe(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z, int i) {
        super(jVar);
        this.f56803c = hVar;
        this.f56804d = z;
        this.f56805e = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new FlatMapMaybeSubscriber(cVar, this.f56803c, this.f56804d, this.f56805e));
    }

    /* loaded from: classes.dex */
    static final class FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 8600231336733376951L;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;
        final boolean delayErrors;
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> mapper;
        final int maxConcurrency;

        /* renamed from: s */
        AbstractC20361d f56806s;
        final AtomicLong requested = new AtomicLong();
        final C17788a set = new C17788a();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<C18470a<R>> queue = new AtomicReference<>();

        FlatMapMaybeSubscriber(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z, int i) {
            this.actual = cVar;
            this.mapper = hVar;
            this.delayErrors = z;
            this.maxConcurrency = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56806s, dVar)) {
                this.f56806s = dVar;
                this.actual.onSubscribe(this);
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    dVar.request(Long.MAX_VALUE);
                } else {
                    dVar.request(i);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            try {
                AbstractC18587w wVar = (AbstractC18587w) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null MaybeSource");
                this.active.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.cancelled && this.set.mo16997a(innerObserver)) {
                    wVar.mo15538a(innerObserver);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f56806s.cancel();
                onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.active.decrementAndGet();
            if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.active.decrementAndGet();
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            this.f56806s.cancel();
            this.set.dispose();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        void innerSuccess(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, R r) {
            this.set.mo16993c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    if (this.active.decrementAndGet() != 0) {
                        z = false;
                    }
                    if (this.requested.get() != 0) {
                        this.actual.onNext(r);
                        C18470a<R> aVar = this.queue.get();
                        if (!z || (aVar != null && !aVar.isEmpty())) {
                            C18521b.m16574c(this.requested, 1L);
                            if (this.maxConcurrency != Integer.MAX_VALUE) {
                                this.f56806s.request(1L);
                            }
                        } else {
                            Throwable terminate = this.errors.terminate();
                            if (terminate != null) {
                                this.actual.onError(terminate);
                                return;
                            } else {
                                this.actual.onComplete();
                                return;
                            }
                        }
                    } else {
                        C18470a<R> orCreateQueue = getOrCreateQueue();
                        synchronized (orCreateQueue) {
                            orCreateQueue.offer(r);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    drainLoop();
                }
            }
            C18470a<R> orCreateQueue2 = getOrCreateQueue();
            synchronized (orCreateQueue2) {
                orCreateQueue2.offer(r);
            }
            this.active.decrementAndGet();
            if (getAndIncrement() != 0) {
                return;
            }
            drainLoop();
        }

        C18470a<R> getOrCreateQueue() {
            C18470a<R> aVar;
            do {
                C18470a<R> aVar2 = this.queue.get();
                if (aVar2 != null) {
                    return aVar2;
                }
                aVar = new C18470a<>(AbstractC18536j.m16486a());
            } while (!this.queue.compareAndSet(null, aVar));
            return aVar;
        }

        void innerError(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, Throwable th) {
            this.set.mo16993c(innerObserver);
            if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    this.f56806s.cancel();
                    this.set.dispose();
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.f56806s.request(1L);
                }
                this.active.decrementAndGet();
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        void innerComplete(FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver) {
            this.set.mo16993c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    if (this.active.decrementAndGet() != 0) {
                        z = false;
                    }
                    C18470a<R> aVar = this.queue.get();
                    if (!z || (aVar != null && !aVar.isEmpty())) {
                        if (this.maxConcurrency != Integer.MAX_VALUE) {
                            this.f56806s.request(1L);
                        }
                        if (decrementAndGet() != 0) {
                            drainLoop();
                            return;
                        }
                        return;
                    }
                    Throwable terminate = this.errors.terminate();
                    if (terminate != null) {
                        this.actual.onError(terminate);
                        return;
                    } else {
                        this.actual.onComplete();
                        return;
                    }
                }
            }
            this.active.decrementAndGet();
            if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.f56806s.request(1L);
            }
            drain();
        }

        void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        void clear() {
            C18470a<R> aVar = this.queue.get();
            if (aVar != null) {
                aVar.clear();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x0075, code lost:
            if (r9 != r5) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
            if (r15.cancelled == false) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x007b, code lost:
            clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x007e, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0081, code lost:
            if (r15.delayErrors != false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
            if (r15.errors.get() == null) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
            r1 = r15.errors.terminate();
            clear();
            r0.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0099, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x009e, code lost:
            if (r1.get() != 0) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
            r5 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a3, code lost:
            r6 = r2.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a9, code lost:
            if (r6 == null) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
            if (r6.isEmpty() == false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00b1, code lost:
            r11 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00b2, code lost:
            if (r5 == false) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00b4, code lost:
            if (r11 == false) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00b6, code lost:
            r1 = r15.errors.terminate();
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00bc, code lost:
            if (r1 == null) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00be, code lost:
            r0.onError(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00c2, code lost:
            r0.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00c5, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00c8, code lost:
            if (r9 == 0) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00ca, code lost:
            io.reactivex.internal.util.C18521b.m16574c(r15.requested, r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00d4, code lost:
            if (r15.maxConcurrency == Integer.MAX_VALUE) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00d6, code lost:
            r15.f56806s.request(r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00db, code lost:
            r4 = addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void drainLoop() {
            /*
                Method dump skipped, instructions count: 227
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe.FlatMapMaybeSubscriber.drainLoop():void");
        }

        /* loaded from: classes.dex */
        final class InnerObserver extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<R> {
            private static final long serialVersionUID = -502562646270949838L;

            InnerObserver() {
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSuccess(R r) {
                FlatMapMaybeSubscriber.this.innerSuccess(this, r);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onError(Throwable th) {
                FlatMapMaybeSubscriber.this.innerError(this, th);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onComplete() {
                FlatMapMaybeSubscriber.this.innerComplete(this);
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
