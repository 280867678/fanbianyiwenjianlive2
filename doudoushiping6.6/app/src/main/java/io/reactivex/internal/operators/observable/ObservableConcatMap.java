package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.observers.C18560l;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableConcatMap<T, U> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> f57768b;

    /* renamed from: c */
    final int f57769c;

    /* renamed from: d */
    final ErrorMode f57770d;

    public ObservableConcatMap(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, int i, ErrorMode errorMode) {
        super(aeVar);
        this.f57768b = hVar;
        this.f57770d = errorMode;
        this.f57769c = Math.max(8, i);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super U> agVar) {
        if (!ObservableScalarXMap.m16726a(this.f58049a, agVar, this.f57768b)) {
            if (this.f57770d == ErrorMode.IMMEDIATE) {
                this.f58049a.subscribe(new SourceObserver(new C18560l(agVar), this.f57768b, this.f57769c));
            } else {
                this.f58049a.subscribe(new ConcatMapDelayErrorObserver(agVar, this.f57768b, this.f57769c, this.f57770d == ErrorMode.END));
            }
        }
    }

    /* loaded from: classes.dex */
    static final class SourceObserver<T, U> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 8828587559905699186L;
        volatile boolean active;
        final AbstractC17742ag<? super U> actual;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        int fusionMode;
        final InnerObserver<U> inner;
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> mapper;
        AbstractC17831o<T> queue;

        /* renamed from: s */
        AbstractC17789b f57772s;

        SourceObserver(AbstractC17742ag<? super U> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, int i) {
            this.actual = agVar;
            this.mapper = hVar;
            this.bufferSize = i;
            this.inner = new InnerObserver<>(agVar, this);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57772s, bVar)) {
                this.f57772s = bVar;
                if (bVar instanceof AbstractC17826j) {
                    AbstractC17826j jVar = (AbstractC17826j) bVar;
                    int requestFusion = jVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.fusionMode = requestFusion;
                        this.queue = jVar;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.fusionMode = requestFusion;
                        this.queue = jVar;
                        this.actual.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C18470a(this.bufferSize);
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.done) {
                if (this.fusionMode == 0) {
                    this.queue.offer(t);
                }
                drain();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            dispose();
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        void innerComplete() {
            this.active = false;
            drain();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.f57772s.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        void drain() {
            if (getAndIncrement() == 0) {
                while (!this.disposed) {
                    if (!this.active) {
                        boolean z = this.done;
                        try {
                            T poll = this.queue.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                this.disposed = true;
                                this.actual.onComplete();
                                return;
                            } else if (!z2) {
                                try {
                                    AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.mapper.apply(poll), "The mapper returned a null ObservableSource");
                                    this.active = true;
                                    aeVar.subscribe(this.inner);
                                } catch (Throwable th) {
                                    C17797a.m17024b(th);
                                    dispose();
                                    this.queue.clear();
                                    this.actual.onError(th);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            dispose();
                            this.queue.clear();
                            this.actual.onError(th2);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.queue.clear();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class InnerObserver<U> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            final AbstractC17742ag<? super U> actual;
            final SourceObserver<?, ?> parent;

            InnerObserver(AbstractC17742ag<? super U> agVar, SourceObserver<?, ?> sourceObserver) {
                this.actual = agVar;
                this.parent = sourceObserver;
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.set(this, bVar);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(U u) {
                this.actual.onNext(u);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                this.parent.dispose();
                this.actual.onError(th);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                this.parent.innerComplete();
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }

    /* loaded from: classes.dex */
    static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -6951100001833242599L;
        volatile boolean active;
        final AbstractC17742ag<? super R> actual;
        final int bufferSize;
        volatile boolean cancelled;

        /* renamed from: d */
        AbstractC17789b f57771d;
        volatile boolean done;
        final AtomicThrowable error = new AtomicThrowable();
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> mapper;
        final DelayErrorInnerObserver<R> observer;
        AbstractC17831o<T> queue;
        int sourceMode;
        final boolean tillTheEnd;

        ConcatMapDelayErrorObserver(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i, boolean z) {
            this.actual = agVar;
            this.mapper = hVar;
            this.bufferSize = i;
            this.tillTheEnd = z;
            this.observer = new DelayErrorInnerObserver<>(agVar, this);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57771d, bVar)) {
                this.f57771d = bVar;
                if (bVar instanceof AbstractC17826j) {
                    AbstractC17826j jVar = (AbstractC17826j) bVar;
                    int requestFusion = jVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.actual.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C18470a(this.bufferSize);
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.sourceMode == 0) {
                this.queue.offer(t);
            }
            drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.error.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.cancelled = true;
            this.f57771d.dispose();
            this.observer.dispose();
        }

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC17742ag<? super R> agVar = this.actual;
                AbstractC17831o<T> oVar = this.queue;
                AtomicThrowable atomicThrowable = this.error;
                while (true) {
                    if (!this.active) {
                        if (this.cancelled) {
                            oVar.clear();
                            return;
                        } else if (this.tillTheEnd || atomicThrowable.get() == null) {
                            boolean z = this.done;
                            try {
                                T poll = oVar.poll();
                                boolean z2 = poll == null;
                                if (z && z2) {
                                    this.cancelled = true;
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate != null) {
                                        agVar.onError(terminate);
                                        return;
                                    } else {
                                        agVar.onComplete();
                                        return;
                                    }
                                } else if (!z2) {
                                    try {
                                        AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.mapper.apply(poll), "The mapper returned a null ObservableSource");
                                        if (aeVar instanceof Callable) {
                                            try {
                                                Object obj = (Object) ((Callable) aeVar).call();
                                                if (obj != 0 && !this.cancelled) {
                                                    agVar.onNext(obj);
                                                }
                                            } catch (Throwable th) {
                                                C17797a.m17024b(th);
                                                atomicThrowable.addThrowable(th);
                                            }
                                        } else {
                                            this.active = true;
                                            aeVar.subscribe(this.observer);
                                        }
                                    } catch (Throwable th2) {
                                        C17797a.m17024b(th2);
                                        this.cancelled = true;
                                        this.f57771d.dispose();
                                        oVar.clear();
                                        atomicThrowable.addThrowable(th2);
                                        agVar.onError(atomicThrowable.terminate());
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                C17797a.m17024b(th3);
                                this.cancelled = true;
                                this.f57771d.dispose();
                                atomicThrowable.addThrowable(th3);
                                agVar.onError(atomicThrowable.terminate());
                                return;
                            }
                        } else {
                            oVar.clear();
                            this.cancelled = true;
                            agVar.onError(atomicThrowable.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class DelayErrorInnerObserver<R> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            final AbstractC17742ag<? super R> actual;
            final ConcatMapDelayErrorObserver<?, R> parent;

            DelayErrorInnerObserver(AbstractC17742ag<? super R> agVar, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.actual = agVar;
                this.parent = concatMapDelayErrorObserver;
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.replace(this, bVar);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(R r) {
                this.actual.onNext(r);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (concatMapDelayErrorObserver.error.addThrowable(th)) {
                    if (!concatMapDelayErrorObserver.tillTheEnd) {
                        concatMapDelayErrorObserver.f57771d.dispose();
                    }
                    concatMapDelayErrorObserver.active = false;
                    concatMapDelayErrorObserver.drain();
                    return;
                }
                C17793a.m17090a(th);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
