package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class ObservableConcatMapMaybe<T, R> extends AbstractC18590z<R> {

    /* renamed from: a */
    final AbstractC18590z<T> f57707a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> f57708b;

    /* renamed from: c */
    final ErrorMode f57709c;

    /* renamed from: d */
    final int f57710d;

    public ObservableConcatMapMaybe(AbstractC18590z<T> zVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, ErrorMode errorMode, int i) {
        this.f57707a = zVar;
        this.f57708b = hVar;
        this.f57709c = errorMode;
        this.f57710d = i;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        if (!C18189a.m16787a(this.f57707a, this.f57708b, agVar)) {
            this.f57707a.subscribe(new ConcatMapMaybeMainObserver(agVar, this.f57708b, this.f57710d, this.f57709c));
        }
    }

    /* loaded from: classes.dex */
    static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        static final int STATE_ACTIVE = 1;
        static final int STATE_INACTIVE = 0;
        static final int STATE_RESULT_VALUE = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        volatile boolean done;
        final AbstractC17742ag<? super R> downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);
        R item;
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> mapper;
        final AbstractC17830n<T> queue;
        volatile int state;
        AbstractC17789b upstream;

        ConcatMapMaybeMainObserver(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, int i, ErrorMode errorMode) {
            this.downstream = agVar;
            this.mapper = hVar;
            this.errorMode = errorMode;
            this.queue = new C18470a(i);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.queue.offer(t);
            drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.dispose();
                }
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
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void innerSuccess(R r) {
            this.item = r;
            this.state = 2;
            drain();
        }

        void innerComplete() {
            this.state = 0;
            drain();
        }

        void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.dispose();
                }
                this.state = 0;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC17742ag<? super R> agVar = this.downstream;
                ErrorMode errorMode = this.errorMode;
                AbstractC17830n<T> nVar = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                int i = 1;
                while (true) {
                    if (this.cancelled) {
                        nVar.clear();
                        this.item = null;
                    } else {
                        int i2 = this.state;
                        if (atomicThrowable.get() == null || !(errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i2 == 0))) {
                            boolean z = false;
                            if (i2 == 0) {
                                boolean z2 = this.done;
                                T poll = nVar.poll();
                                if (poll == null) {
                                    z = true;
                                }
                                if (z2 && z) {
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate == null) {
                                        agVar.onComplete();
                                        return;
                                    } else {
                                        agVar.onError(terminate);
                                        return;
                                    }
                                } else if (!z) {
                                    try {
                                        AbstractC18587w wVar = (AbstractC18587w) C17871a.m16931a(this.mapper.apply(poll), "The mapper returned a null MaybeSource");
                                        this.state = 1;
                                        wVar.mo15538a(this.inner);
                                    } catch (Throwable th) {
                                        C17797a.m17024b(th);
                                        this.upstream.dispose();
                                        nVar.clear();
                                        atomicThrowable.addThrowable(th);
                                        agVar.onError(atomicThrowable.terminate());
                                        return;
                                    }
                                }
                            } else if (i2 == 2) {
                                this.item = null;
                                agVar.onNext((R) this.item);
                                this.state = 0;
                            }
                        }
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
                nVar.clear();
                this.item = null;
                agVar.onError(atomicThrowable.terminate());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class ConcatMapMaybeObserver<R> extends AtomicReference<AbstractC17789b> implements AbstractC18584t<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeMainObserver<?, R> parent;

            ConcatMapMaybeObserver(ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver) {
                this.parent = concatMapMaybeMainObserver;
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.replace(this, bVar);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSuccess(R r) {
                this.parent.innerSuccess(r);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onError(Throwable th) {
                this.parent.innerError(th);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onComplete() {
                this.parent.innerComplete();
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
