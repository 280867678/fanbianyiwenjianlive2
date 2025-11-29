package tencent.p111cs;

import tencent.p175es.SpscLinkedArrayQueue;
import tencent.p207fs.TrampolineScheduler;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.ObservableSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;
import tencent.p795yr.QueueDisposable;
import tencent.p795yr.SimpleQueue;
import tencent.p826zr.BasicIntQueueDisposable;

/* renamed from: tencent.cs.h */
/* loaded from: classes.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final AbstractC5237j f7089b;

    /* renamed from: c */
    public final boolean f7090c;

    /* renamed from: d */
    public final int f7091d;

    /* compiled from: ObservableObserveOn.java */
    /* renamed from: tencent.cs.h$a */
    /* loaded from: classes.dex */
    public static final class RunnableC1444a<T> extends BasicIntQueueDisposable<T> implements AbstractC5236i<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        public final int bufferSize;
        public final boolean delayError;
        public volatile boolean disposed;
        public volatile boolean done;
        public final AbstractC5236i<? super T> downstream;
        public Throwable error;
        public boolean outputFused;
        public SimpleQueue<T> queue;
        public int sourceMode;
        public Disposable upstream;
        public final AbstractC5237j.AbstractC5239b worker;

        public RunnableC1444a(AbstractC5236i<? super T> iVar, AbstractC5237j.AbstractC5239b bVar, boolean z, int i) {
            this.downstream = iVar;
            this.worker = bVar;
            this.delayError = z;
            this.bufferSize = i;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            if (this.done) {
                RxJavaPlugins.m7678m(th);
                return;
            }
            this.error = th;
            this.done = true;
            m9315k();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            if (!this.done) {
                this.done = true;
                m9315k();
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            if (DisposableHelper.m1732j(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof QueueDisposable) {
                    QueueDisposable bVar2 = (QueueDisposable) bVar;
                    int j = bVar2.mo488j(7);
                    if (j == 1) {
                        this.sourceMode = j;
                        this.queue = bVar2;
                        this.done = true;
                        this.downstream.mo23c(this);
                        m9315k();
                        return;
                    } else if (j == 2) {
                        this.sourceMode = j;
                        this.queue = bVar2;
                        this.downstream.mo23c(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue(this.bufferSize);
                this.downstream.mo23c(this);
            }
        }

        @Override // tencent.p795yr.SimpleQueue
        public void clear() {
            this.queue.clear();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            if (!this.done) {
                if (this.sourceMode != 2) {
                    this.queue.mo32h(t);
                }
                m9315k();
            }
        }

        /* renamed from: e */
        public boolean m9316e(boolean z, boolean z2, AbstractC5236i<? super T> iVar) {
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
                        iVar.mo25a(th);
                    } else {
                        iVar.mo24b();
                    }
                    this.worker.mo21f();
                    return true;
                } else if (th != null) {
                    this.disposed = true;
                    this.queue.clear();
                    iVar.mo25a(th);
                    this.worker.mo21f();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.disposed = true;
                    iVar.mo24b();
                    this.worker.mo21f();
                    return true;
                }
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (!this.disposed) {
                this.disposed = true;
                this.upstream.mo21f();
                this.worker.mo21f();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // tencent.p795yr.SimpleQueue
        /* renamed from: g */
        public T mo487g() {
            return this.queue.mo487g();
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.disposed;
        }

        @Override // tencent.p795yr.SimpleQueue
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // tencent.p795yr.QueueFuseable
        /* renamed from: j */
        public int mo488j(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        /* renamed from: k */
        public void m9315k() {
            if (getAndIncrement() == 0) {
                this.worker.mo3714b(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                int i = 1;
                while (!this.disposed) {
                    boolean z = this.done;
                    Throwable th = this.error;
                    if (this.delayError || !z || th == null) {
                        this.downstream.mo22d(null);
                        if (z) {
                            this.disposed = true;
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                this.downstream.mo25a(th2);
                            } else {
                                this.downstream.mo24b();
                            }
                            this.worker.mo21f();
                            return;
                        }
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        this.disposed = true;
                        this.downstream.mo25a(this.error);
                        this.worker.mo21f();
                        return;
                    }
                }
                return;
            }
            SimpleQueue<T> gVar = this.queue;
            AbstractC5236i<? super T> iVar = this.downstream;
            int i2 = 1;
            while (!m9316e(this.done, gVar.isEmpty(), iVar)) {
                while (true) {
                    boolean z2 = this.done;
                    try {
                        Object obj = (T) gVar.mo487g();
                        boolean z3 = obj == null;
                        if (!m9316e(z2, z3, iVar)) {
                            if (z3) {
                                i2 = addAndGet(-i2);
                                if (i2 == 0) {
                                    return;
                                }
                            } else {
                                iVar.mo22d(obj);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th3) {
                        C4209e.m5271h(th3);
                        this.disposed = true;
                        this.upstream.mo21f();
                        gVar.clear();
                        iVar.mo25a(th3);
                        this.worker.mo21f();
                        return;
                    }
                }
            }
        }
    }

    public ObservableObserveOn(ObservableSource<T> hVar, AbstractC5237j jVar, boolean z, int i) {
        super(hVar);
        this.f7089b = jVar;
        this.f7090c = z;
        this.f7091d = i;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        AbstractC5237j jVar = this.f7089b;
        if (jVar instanceof TrampolineScheduler) {
            this.f7073a.mo3717f(iVar);
            return;
        }
        this.f7073a.mo3717f(new RunnableC1444a(iVar, jVar.mo3435a(), this.f7090c, this.f7091d));
    }
}
