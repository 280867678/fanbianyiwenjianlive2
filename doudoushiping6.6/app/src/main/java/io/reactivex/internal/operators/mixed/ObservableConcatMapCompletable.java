package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class ObservableConcatMapCompletable<T> extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC18590z<T> f57703a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f57704b;

    /* renamed from: c */
    final ErrorMode f57705c;

    /* renamed from: d */
    final int f57706d;

    public ObservableConcatMapCompletable(AbstractC18590z<T> zVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, ErrorMode errorMode, int i) {
        this.f57703a = zVar;
        this.f57704b = hVar;
        this.f57705c = errorMode;
        this.f57706d = i;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        if (!C18189a.m16786a(this.f57703a, this.f57704b, dVar)) {
            this.f57703a.subscribe(new ConcatMapCompletableObserver(dVar, this.f57704b, this.f57705c, this.f57706d));
        }
    }

    /* loaded from: classes.dex */
    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 3610901111000061034L;
        volatile boolean active;
        volatile boolean disposed;
        volatile boolean done;
        final AbstractC17785d downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapInnerObserver inner = new ConcatMapInnerObserver(this);
        final AbstractC17774h<? super T, ? extends AbstractC17814g> mapper;
        final int prefetch;
        AbstractC17831o<T> queue;
        AbstractC17789b upstream;

        ConcatMapCompletableObserver(AbstractC17785d dVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, ErrorMode errorMode, int i) {
            this.downstream = dVar;
            this.mapper = hVar;
            this.errorMode = errorMode;
            this.prefetch = i;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof AbstractC17826j) {
                    AbstractC17826j jVar = (AbstractC17826j) bVar;
                    int requestFusion = jVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.queue = jVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.queue = jVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C18470a(this.prefetch);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (t != null) {
                this.queue.offer(t);
            }
            drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.errors.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.disposed = true;
                this.inner.dispose();
                Throwable terminate = this.errors.terminate();
                if (terminate != ExceptionHelper.f58984a) {
                    this.downstream.onError(terminate);
                }
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.disposed;
        }

        void innerError(Throwable th) {
            if (!this.errors.addThrowable(th)) {
                C17793a.m17090a(th);
            } else if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.disposed = true;
                this.upstream.dispose();
                Throwable terminate = this.errors.terminate();
                if (terminate != ExceptionHelper.f58984a) {
                    this.downstream.onError(terminate);
                }
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            } else {
                this.active = false;
                drain();
            }
        }

        void innerComplete() {
            this.active = false;
            drain();
        }

        void drain() {
            boolean z;
            if (getAndIncrement() == 0) {
                AtomicThrowable atomicThrowable = this.errors;
                ErrorMode errorMode = this.errorMode;
                while (!this.disposed) {
                    if (!this.active) {
                        if (errorMode != ErrorMode.BOUNDARY || atomicThrowable.get() == null) {
                            boolean z2 = this.done;
                            AbstractC17814g gVar = null;
                            try {
                                T poll = this.queue.poll();
                                if (poll != null) {
                                    gVar = (AbstractC17814g) C17871a.m16931a(this.mapper.apply(poll), "The mapper returned a null CompletableSource");
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z2 && z) {
                                    this.disposed = true;
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate != null) {
                                        this.downstream.onError(terminate);
                                        return;
                                    } else {
                                        this.downstream.onComplete();
                                        return;
                                    }
                                } else if (!z) {
                                    this.active = true;
                                    gVar.mo16999a(this.inner);
                                }
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                this.disposed = true;
                                this.queue.clear();
                                this.upstream.dispose();
                                atomicThrowable.addThrowable(th);
                                this.downstream.onError(atomicThrowable.terminate());
                                return;
                            }
                        } else {
                            this.disposed = true;
                            this.queue.clear();
                            this.downstream.onError(atomicThrowable.terminate());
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
        public static final class ConcatMapInnerObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d {
            private static final long serialVersionUID = 5638352172918776687L;
            final ConcatMapCompletableObserver<?> parent;

            ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.parent = concatMapCompletableObserver;
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.replace(this, bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                this.parent.innerError(th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                this.parent.innerComplete();
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
