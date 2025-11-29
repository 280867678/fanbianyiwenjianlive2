package io.reactivex.internal.operators.observable;

import f.a.b0.c.f;
import f.a.b0.c.k;
import f.a.b0.e.d.a;
import f.a.b0.g.j;
import f.a.p;
import f.a.r;
import f.a.s;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* loaded from: classes2.dex */
public final class ObservableObserveOn<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    public final s f14875c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f14876d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14877e;

    /* loaded from: classes2.dex */
    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements r<T>, Runnable {
        public static final long serialVersionUID = 6576896619930983584L;
        public final int bufferSize;
        public final boolean delayError;
        public volatile boolean disposed;
        public volatile boolean done;
        public final r<? super T> downstream;
        public Throwable error;
        public boolean outputFused;
        public k<T> queue;
        public int sourceMode;
        public b upstream;
        public final s.c worker;

        public ObserveOnObserver(r<? super T> rVar, s.c cVar, boolean z, int i2) {
            this.downstream = rVar;
            this.worker = cVar;
            this.delayError = z;
            this.bufferSize = i2;
        }

        public boolean checkTerminated(boolean z, boolean z2, r<? super T> rVar) {
            if (this.disposed) {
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
                    this.disposed = true;
                    if (th != null) {
                        rVar.onError(th);
                    } else {
                        rVar.onComplete();
                    }
                    this.worker.dispose();
                    return true;
                } else if (th != null) {
                    this.disposed = true;
                    this.queue.clear();
                    rVar.onError(th);
                    this.worker.dispose();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.disposed = true;
                    rVar.onComplete();
                    this.worker.dispose();
                    return true;
                }
            }
        }

        @Override // f.a.b0.c.k
        public void clear() {
            this.queue.clear();
        }

        @Override // f.a.y.b
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.upstream.dispose();
                this.worker.dispose();
                if (!this.outputFused && getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void drainFused() {
            int i2 = 1;
            while (!this.disposed) {
                boolean z = this.done;
                Throwable th = this.error;
                if (this.delayError || !z || th == null) {
                    this.downstream.onNext(null);
                    if (z) {
                        this.disposed = true;
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            this.downstream.onError(th2);
                        } else {
                            this.downstream.onComplete();
                        }
                        this.worker.dispose();
                        return;
                    }
                    i2 = addAndGet(-i2);
                    if (i2 == 0) {
                        return;
                    }
                } else {
                    this.disposed = true;
                    this.downstream.onError(th);
                    this.worker.dispose();
                    return;
                }
            }
        }

        public void drainNormal() {
            k<T> kVar = this.queue;
            r<? super T> rVar = this.downstream;
            int i2 = 1;
            while (!checkTerminated(this.done, kVar.isEmpty(), rVar)) {
                while (true) {
                    boolean z = this.done;
                    try {
                        Object obj = (T) kVar.poll();
                        boolean z2 = obj == null;
                        if (!checkTerminated(z, z2, rVar)) {
                            if (z2) {
                                i2 = addAndGet(-i2);
                                if (i2 == 0) {
                                    return;
                                }
                            } else {
                                rVar.onNext(obj);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        f.a.z.a.b(th);
                        this.disposed = true;
                        this.upstream.dispose();
                        kVar.clear();
                        rVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // f.a.b0.c.k
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // f.a.r
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                schedule();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (this.done) {
                f.a.e0.a.b(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // f.a.r
        public void onNext(T t) {
            if (!this.done) {
                if (this.sourceMode != 2) {
                    this.queue.offer(t);
                }
                schedule();
            }
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof f) {
                    f fVar = (f) bVar;
                    int requestFusion = fVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = fVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new f.a.b0.f.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            if ((i2 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.a(this);
            }
        }
    }

    public ObservableObserveOn(p<T> pVar, s sVar, boolean z, int i2) {
        super(pVar);
        this.f14875c = sVar;
        this.f14876d = z;
        this.f14877e = i2;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        s sVar = this.f14875c;
        if (sVar instanceof j) {
            this.f14330b.a(rVar);
            return;
        }
        this.f14330b.a(new ObserveOnObserver(rVar, sVar.a(), this.f14876d, this.f14877e));
    }
}
