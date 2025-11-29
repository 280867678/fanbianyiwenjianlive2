package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17882j;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class ObservableConcatMapEager<T, R> extends AbstractC18238a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> f57773b;

    /* renamed from: c */
    final ErrorMode f57774c;

    /* renamed from: d */
    final int f57775d;

    /* renamed from: e */
    final int f57776e;

    public ObservableConcatMapEager(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, ErrorMode errorMode, int i, int i2) {
        super(aeVar);
        this.f57773b = hVar;
        this.f57774c = errorMode;
        this.f57775d = i;
        this.f57776e = i2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        this.f58049a.subscribe(new ConcatMapEagerMainObserver(agVar, this.f57773b, this.f57775d, this.f57776e, this.f57774c));
    }

    /* loaded from: classes.dex */
    static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b, AbstractC17882j<R> {
        private static final long serialVersionUID = 8080567949447303262L;
        int activeCount;
        final AbstractC17742ag<? super R> actual;
        volatile boolean cancelled;
        InnerQueuedObserver<R> current;

        /* renamed from: d */
        AbstractC17789b f57777d;
        volatile boolean done;
        final ErrorMode errorMode;
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> mapper;
        final int maxConcurrency;
        final int prefetch;
        AbstractC17831o<T> queue;
        int sourceMode;
        final AtomicThrowable error = new AtomicThrowable();
        final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();

        ConcatMapEagerMainObserver(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, int i, int i2, ErrorMode errorMode) {
            this.actual = agVar;
            this.mapper = hVar;
            this.maxConcurrency = i;
            this.prefetch = i2;
            this.errorMode = errorMode;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57777d, bVar)) {
                this.f57777d = bVar;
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
                this.queue = new C18470a(this.prefetch);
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
        public void dispose() {
            this.cancelled = true;
            if (getAndIncrement() == 0) {
                this.queue.clear();
                disposeAll();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void disposeAll() {
            InnerQueuedObserver<R> innerQueuedObserver = this.current;
            if (innerQueuedObserver != null) {
                innerQueuedObserver.dispose();
            }
            while (true) {
                InnerQueuedObserver<R> poll = this.observers.poll();
                if (poll != null) {
                    poll.dispose();
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.observers.AbstractC17882j
        public void innerNext(InnerQueuedObserver<R> innerQueuedObserver, R r) {
            innerQueuedObserver.queue().offer(r);
            drain();
        }

        @Override // io.reactivex.internal.observers.AbstractC17882j
        public void innerError(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
            if (this.error.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.f57777d.dispose();
                }
                innerQueuedObserver.setDone();
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.internal.observers.AbstractC17882j
        public void innerComplete(InnerQueuedObserver<R> innerQueuedObserver) {
            innerQueuedObserver.setDone();
            drain();
        }

        @Override // io.reactivex.internal.observers.AbstractC17882j
        public void drain() {
            R poll;
            boolean z;
            if (getAndIncrement() == 0) {
                AbstractC17831o<T> oVar = this.queue;
                ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.observers;
                AbstractC17742ag<? super R> agVar = this.actual;
                ErrorMode errorMode = this.errorMode;
                int i = 1;
                while (true) {
                    int i2 = this.activeCount;
                    while (i2 != this.maxConcurrency) {
                        if (this.cancelled) {
                            oVar.clear();
                            disposeAll();
                            return;
                        } else if (errorMode != ErrorMode.IMMEDIATE || this.error.get() == null) {
                            try {
                                T poll2 = oVar.poll();
                                if (poll2 == null) {
                                    break;
                                }
                                AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.mapper.apply(poll2), "The mapper returned a null ObservableSource");
                                InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.prefetch);
                                arrayDeque.offer(innerQueuedObserver);
                                aeVar.subscribe(innerQueuedObserver);
                                i2++;
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                this.f57777d.dispose();
                                oVar.clear();
                                disposeAll();
                                this.error.addThrowable(th);
                                agVar.onError(this.error.terminate());
                                return;
                            }
                        } else {
                            oVar.clear();
                            disposeAll();
                            agVar.onError(this.error.terminate());
                            return;
                        }
                    }
                    this.activeCount = i2;
                    if (this.cancelled) {
                        oVar.clear();
                        disposeAll();
                        return;
                    } else if (errorMode != ErrorMode.IMMEDIATE || this.error.get() == null) {
                        InnerQueuedObserver<R> innerQueuedObserver2 = this.current;
                        if (innerQueuedObserver2 == null) {
                            if (errorMode != ErrorMode.BOUNDARY || this.error.get() == null) {
                                boolean z2 = this.done;
                                InnerQueuedObserver<R> poll3 = arrayDeque.poll();
                                boolean z3 = poll3 == null;
                                if (!z2 || !z3) {
                                    if (!z3) {
                                        this.current = poll3;
                                    }
                                    innerQueuedObserver2 = poll3;
                                } else if (this.error.get() != null) {
                                    oVar.clear();
                                    disposeAll();
                                    agVar.onError(this.error.terminate());
                                    return;
                                } else {
                                    agVar.onComplete();
                                    return;
                                }
                            } else {
                                oVar.clear();
                                disposeAll();
                                agVar.onError(this.error.terminate());
                                return;
                            }
                        }
                        if (innerQueuedObserver2 != null) {
                            AbstractC17831o<R> queue = innerQueuedObserver2.queue();
                            while (!this.cancelled) {
                                boolean isDone = innerQueuedObserver2.isDone();
                                if (errorMode != ErrorMode.IMMEDIATE || this.error.get() == null) {
                                    try {
                                        poll = queue.poll();
                                        z = poll == null;
                                    } catch (Throwable th2) {
                                        C17797a.m17024b(th2);
                                        this.error.addThrowable(th2);
                                        this.current = null;
                                        this.activeCount--;
                                    }
                                    if (isDone && z) {
                                        this.current = null;
                                        this.activeCount--;
                                    } else if (!z) {
                                        agVar.onNext(poll);
                                    }
                                } else {
                                    oVar.clear();
                                    disposeAll();
                                    agVar.onError(this.error.terminate());
                                    return;
                                }
                            }
                            oVar.clear();
                            disposeAll();
                            return;
                        }
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        oVar.clear();
                        disposeAll();
                        agVar.onError(this.error.terminate());
                        return;
                    }
                }
            }
        }
    }
}
