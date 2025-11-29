package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.schedulers.C18501l;
import io.reactivex.p470e.C17793a;

/* loaded from: classes3.dex */
public final class ObservableObserveOn<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17743ah f57869b;

    /* renamed from: c */
    final boolean f57870c;

    /* renamed from: d */
    final int f57871d;

    public ObservableObserveOn(AbstractC17740ae<T> aeVar, AbstractC17743ah ahVar, boolean z, int i) {
        super(aeVar);
        this.f57869b = ahVar;
        this.f57870c = z;
        this.f57871d = i;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        AbstractC17743ah ahVar = this.f57869b;
        if (ahVar instanceof C18501l) {
            this.f58049a.subscribe(agVar);
            return;
        }
        this.f58049a.subscribe(new ObserveOnObserver(agVar, ahVar.mo16608b(), this.f57870c, this.f57871d));
    }

    /* loaded from: classes3.dex */
    static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements AbstractC17742ag<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        final AbstractC17742ag<? super T> actual;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        boolean outputFused;
        AbstractC17831o<T> queue;

        /* renamed from: s */
        AbstractC17789b f57872s;
        int sourceMode;
        final AbstractC17743ah.AbstractC17746c worker;

        ObserveOnObserver(AbstractC17742ag<? super T> agVar, AbstractC17743ah.AbstractC17746c cVar, boolean z, int i) {
            this.actual = agVar;
            this.worker = cVar;
            this.delayError = z;
            this.bufferSize = i;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57872s, bVar)) {
                this.f57872s = bVar;
                if (bVar instanceof AbstractC17826j) {
                    AbstractC17826j jVar = (AbstractC17826j) bVar;
                    int requestFusion = jVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = jVar;
                        this.done = true;
                        this.actual.onSubscribe(this);
                        schedule();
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
            if (!this.done) {
                if (this.sourceMode != 2) {
                    this.queue.offer(t);
                }
                schedule();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                schedule();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.f57872s.dispose();
                this.worker.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.mo16605a(this);
            }
        }

        void drainNormal() {
            AbstractC17831o<T> oVar = this.queue;
            AbstractC17742ag<? super T> agVar = this.actual;
            int i = 1;
            while (!checkTerminated(this.done, oVar.isEmpty(), agVar)) {
                while (true) {
                    boolean z = this.done;
                    try {
                        Object obj = (T) oVar.poll();
                        boolean z2 = obj == null;
                        if (!checkTerminated(z, z2, agVar)) {
                            if (z2) {
                                i = addAndGet(-i);
                                if (i == 0) {
                                    return;
                                }
                            } else {
                                agVar.onNext(obj);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.f57872s.dispose();
                        oVar.clear();
                        agVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
            }
        }

        void drainFused() {
            int i = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                Throwable th = this.error;
                if (this.delayError || !z || th == null) {
                    this.actual.onNext(null);
                    if (z) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            this.actual.onError(th2);
                        } else {
                            this.actual.onComplete();
                        }
                        this.worker.dispose();
                        return;
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    this.actual.onError(th);
                    this.worker.dispose();
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC17742ag<? super T> agVar) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.error;
                if (this.delayError) {
                    if (!z2) {
                        return false;
                    }
                    if (th != null) {
                        agVar.onError(th);
                    } else {
                        agVar.onComplete();
                    }
                    this.worker.dispose();
                    return true;
                } else if (th != null) {
                    this.queue.clear();
                    agVar.onError(th);
                    this.worker.dispose();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    agVar.onComplete();
                    this.worker.dispose();
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
    }
}
