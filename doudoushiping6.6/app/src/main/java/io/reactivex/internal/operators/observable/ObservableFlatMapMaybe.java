package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableFlatMapMaybe<T, R> extends AbstractC18238a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> f57809b;

    /* renamed from: c */
    final boolean f57810c;

    public ObservableFlatMapMaybe(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z) {
        super(aeVar);
        this.f57809b = hVar;
        this.f57810c = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        this.f58049a.subscribe(new FlatMapMaybeObserver(agVar, this.f57809b, this.f57810c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 8600231336733376951L;
        final AbstractC17742ag<? super R> actual;
        volatile boolean cancelled;

        /* renamed from: d */
        AbstractC17789b f57811d;
        final boolean delayErrors;
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> mapper;
        final C17788a set = new C17788a();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<C18470a<R>> queue = new AtomicReference<>();

        FlatMapMaybeObserver(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, boolean z) {
            this.actual = agVar;
            this.mapper = hVar;
            this.delayErrors = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57811d, bVar)) {
                this.f57811d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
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
                this.f57811d.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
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

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.active.decrementAndGet();
            drain();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.cancelled = true;
            this.f57811d.dispose();
            this.set.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void innerSuccess(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, R r) {
            this.set.mo16993c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    this.actual.onNext(r);
                    if (this.active.decrementAndGet() != 0) {
                        z = false;
                    }
                    C18470a<R> aVar = this.queue.get();
                    if (!z || (aVar != null && !aVar.isEmpty())) {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        drainLoop();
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
            C18470a<R> orCreateQueue = getOrCreateQueue();
            synchronized (orCreateQueue) {
                orCreateQueue.offer(r);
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
                aVar = new C18470a<>(AbstractC18590z.m15232d());
            } while (!this.queue.compareAndSet(null, aVar));
            return aVar;
        }

        void innerError(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, Throwable th) {
            this.set.mo16993c(innerObserver);
            if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    this.f57811d.dispose();
                    this.set.dispose();
                }
                this.active.decrementAndGet();
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        void innerComplete(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver) {
            this.set.mo16993c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    if (this.active.decrementAndGet() != 0) {
                        z = false;
                    }
                    C18470a<R> aVar = this.queue.get();
                    if (z && (aVar == null || aVar.isEmpty())) {
                        Throwable terminate = this.errors.terminate();
                        if (terminate != null) {
                            this.actual.onError(terminate);
                            return;
                        } else {
                            this.actual.onComplete();
                            return;
                        }
                    } else if (decrementAndGet() != 0) {
                        drainLoop();
                        return;
                    } else {
                        return;
                    }
                }
            }
            this.active.decrementAndGet();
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

        void drainLoop() {
            AbstractC17742ag<? super R> agVar = this.actual;
            AtomicInteger atomicInteger = this.active;
            AtomicReference<C18470a<R>> atomicReference = this.queue;
            int i = 1;
            while (!this.cancelled) {
                if (this.delayErrors || this.errors.get() == null) {
                    boolean z = false;
                    boolean z2 = atomicInteger.get() == 0;
                    C18470a<R> aVar = atomicReference.get();
                    R poll = aVar != null ? aVar.poll() : (Object) null;
                    if (poll == null) {
                        z = true;
                    }
                    if (z2 && z) {
                        Throwable terminate = this.errors.terminate();
                        if (terminate != null) {
                            agVar.onError(terminate);
                            return;
                        } else {
                            agVar.onComplete();
                            return;
                        }
                    } else if (z) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        agVar.onNext(poll);
                    }
                } else {
                    Throwable terminate2 = this.errors.terminate();
                    clear();
                    agVar.onError(terminate2);
                    return;
                }
            }
            clear();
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
                FlatMapMaybeObserver.this.innerSuccess(this, r);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.innerError(this, th);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onComplete() {
                FlatMapMaybeObserver.this.innerComplete(this);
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
