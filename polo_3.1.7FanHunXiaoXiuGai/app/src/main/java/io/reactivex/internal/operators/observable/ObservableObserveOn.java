package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p487c.QueueDisposable;
import io1.reactivex.p484b0.p487c.SimpleQueue;
import io1.reactivex.p484b0.p489e.p493d.AbstractObservableWithUpstream;
import io1.reactivex.p484b0.p494f.SpscLinkedArrayQueue;
import io1.reactivex.p484b0.p495g.TrampolineScheduler;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final AbstractC6211s f21193c;

    /* renamed from: d */
    public final boolean f21194d;

    /* renamed from: e */
    public final int f21195e;

    /* loaded from: classes2.dex */
    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>, Runnable {
        public static final long serialVersionUID = 6576896619930983584L;
        public final int bufferSize;
        public final boolean delayError;
        public volatile boolean disposed;
        public volatile boolean done;
        public final Observer<? super T> downstream;
        public Throwable error;
        public boolean outputFused;
        public SimpleQueue<T> queue;
        public int sourceMode;
        public Disposable upstream;
        public final AbstractC6211s.AbstractC6214c worker;

        public ObserveOnObserver(Observer<? super T> rVar, AbstractC6211s.AbstractC6214c cVar, boolean z, int i) {
            this.downstream = rVar;
            this.worker = cVar;
            this.delayError = z;
            this.bufferSize = i;
        }

        public boolean checkTerminated(boolean z, boolean z2, Observer<? super T> rVar) {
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

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        @Override // p481f.p482a.p507y.Disposable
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
            int i = 1;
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
                    i = addAndGet(-i);
                    if (i == 0) {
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
            SimpleQueue<T> kVar = this.queue;
            Observer<? super T> rVar = this.downstream;
            int i = 1;
            while (!checkTerminated(this.done, kVar.isEmpty(), rVar)) {
                while (true) {
                    boolean z = this.done;
                    try {
                        Object obj = (T) kVar.poll();
                        boolean z2 = obj == null;
                        if (!checkTerminated(z, z2, rVar)) {
                            if (z2) {
                                i = addAndGet(-i);
                                if (i == 0) {
                                    return;
                                }
                            } else {
                                rVar.onNext(obj);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m440b(th);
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

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                schedule();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.m586b(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.done) {
                if (this.sourceMode != 2) {
                    this.queue.offer(t);
                }
                schedule();
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof QueueDisposable) {
                    QueueDisposable fVar = (QueueDisposable) bVar;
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
                this.queue = new SpscLinkedArrayQueue(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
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
                this.worker.mo464a(this);
            }
        }
    }

    public ObservableObserveOn(ObservableSource<T> pVar, AbstractC6211s sVar, boolean z, int i) {
        super(pVar);
        this.f21193c = sVar;
        this.f21194d = z;
        this.f21195e = i;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        AbstractC6211s sVar = this.f21193c;
        if (sVar instanceof TrampolineScheduler) {
            this.f20595b.mo118a(rVar);
            return;
        }
        this.f20595b.mo118a(new ObserveOnObserver(rVar, sVar.mo452a(), this.f21194d, this.f21195e));
    }
}
