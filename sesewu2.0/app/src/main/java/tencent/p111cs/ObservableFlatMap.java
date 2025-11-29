package tencent.p111cs;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p175es.SpscLinkedArrayQueue;
import tencent.p300is.AtomicThrowable;
import tencent.p300is.ExceptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.ObservableSource;
import tencent.p640tr.Disposable;
import tencent.p702vr.AbstractC5961d;
import tencent.p733wr.DisposableHelper;
import tencent.p733wr.EmptyDisposable;
import tencent.p795yr.QueueDisposable;
import tencent.p795yr.SimplePlainQueue;
import tencent.p795yr.SimpleQueue;

/* renamed from: tencent.cs.d */
/* loaded from: classes.dex */
public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final AbstractC5961d<? super T, ? extends ObservableSource<? extends U>> f7076b;

    /* renamed from: c */
    public final boolean f7077c;

    /* renamed from: d */
    public final int f7078d;

    /* renamed from: e */
    public final int f7079e;

    /* compiled from: ObservableFlatMap.java */
    /* renamed from: tencent.cs.d$a */
    /* loaded from: classes.dex */
    public static final class C1440a<T, U> extends AtomicReference<Disposable> implements AbstractC5236i<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        public volatile boolean done;
        public int fusionMode;

        /* renamed from: id */
        public final long f7080id;
        public final C1441b<T, U> parent;
        public volatile SimpleQueue<U> queue;

        public C1440a(C1441b<T, U> bVar, long j) {
            this.f7080id = j;
            this.parent = bVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            if (this.parent.errors.m8071a(th)) {
                C1441b<T, U> bVar = this.parent;
                if (!bVar.delayErrors) {
                    bVar.m9321g();
                }
                this.done = true;
                this.parent.m9320h();
                return;
            }
            RxJavaPlugins.m7678m(th);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            this.done = true;
            this.parent.m9320h();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            if (DisposableHelper.m1733h(this, bVar) && (bVar instanceof QueueDisposable)) {
                QueueDisposable bVar2 = (QueueDisposable) bVar;
                int j = bVar2.mo488j(7);
                if (j == 1) {
                    this.fusionMode = j;
                    this.queue = bVar2;
                    this.done = true;
                    this.parent.m9320h();
                } else if (j == 2) {
                    this.fusionMode = j;
                    this.queue = bVar2;
                }
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(U u) {
            if (this.fusionMode == 0) {
                C1441b<T, U> bVar = this.parent;
                if (bVar.get() != 0 || !bVar.compareAndSet(0, 1)) {
                    SimpleQueue gVar = this.queue;
                    if (gVar == null) {
                        gVar = new SpscLinkedArrayQueue(bVar.bufferSize);
                        this.queue = gVar;
                    }
                    gVar.mo32h(u);
                    if (bVar.getAndIncrement() != 0) {
                        return;
                    }
                } else {
                    bVar.downstream.mo22d(u);
                    if (bVar.decrementAndGet() == 0) {
                        return;
                    }
                }
                bVar.m9319j();
                return;
            }
            this.parent.m9320h();
        }
    }

    /* compiled from: ObservableFlatMap.java */
    /* renamed from: tencent.cs.d$b */
    /* loaded from: classes.dex */
    public static final class C1441b<T, U> extends AtomicInteger implements Disposable, AbstractC5236i<T> {

        /* renamed from: a */
        public static final C1440a<?, ?>[] f7081a = new C1440a[0];

        /* renamed from: b */
        public static final C1440a<?, ?>[] f7082b = new C1440a[0];
        private static final long serialVersionUID = -2117620485640801370L;
        public final int bufferSize;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public volatile boolean done;
        public final AbstractC5236i<? super U> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public long lastId;
        public int lastIndex;
        public final AbstractC5961d<? super T, ? extends ObservableSource<? extends U>> mapper;
        public final int maxConcurrency;
        public final AtomicReference<C1440a<?, ?>[]> observers;
        public volatile SimplePlainQueue<U> queue;
        public Queue<ObservableSource<? extends U>> sources;
        public long uniqueId;
        public Disposable upstream;
        public int wip;

        public C1441b(AbstractC5236i<? super U> iVar, AbstractC5961d<? super T, ? extends ObservableSource<? extends U>> dVar, boolean z, int i, int i2) {
            this.downstream = iVar;
            this.mapper = dVar;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            if (i != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i);
            }
            this.observers = new AtomicReference<>(f7081a);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            if (this.done) {
                RxJavaPlugins.m7678m(th);
            } else if (this.errors.m8071a(th)) {
                this.done = true;
                m9320h();
            } else {
                RxJavaPlugins.m7678m(th);
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            if (!this.done) {
                this.done = true;
                m9320h();
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            if (DisposableHelper.m1732j(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.mo23c(this);
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            if (!this.done) {
                try {
                    ObservableSource<? extends U> apply = this.mapper.apply(t);
                    Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                    ObservableSource<? extends U> hVar = apply;
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            int i = this.wip;
                            if (i == this.maxConcurrency) {
                                this.sources.offer(hVar);
                                return;
                            }
                            this.wip = i + 1;
                        }
                    }
                    m9317l(hVar);
                } catch (Throwable th) {
                    C4209e.m5271h(th);
                    this.upstream.mo21f();
                    mo25a(th);
                }
            }
        }

        /* renamed from: e */
        public boolean m9322e() {
            if (this.cancelled) {
                return true;
            }
            Throwable th = this.errors.get();
            if (this.delayErrors || th == null) {
                return false;
            }
            m9321g();
            Throwable b = this.errors.m8070b();
            if (b != ExceptionHelper.f10994a) {
                this.downstream.mo25a(b);
            }
            return true;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            Throwable b;
            if (!this.cancelled) {
                this.cancelled = true;
                if (m9321g() && (b = this.errors.m8070b()) != null && b != ExceptionHelper.f10994a) {
                    RxJavaPlugins.m7678m(b);
                }
            }
        }

        /* renamed from: g */
        public boolean m9321g() {
            C1440a<?, ?>[] andSet;
            this.upstream.mo21f();
            C1440a<?, ?>[] aVarArr = this.observers.get();
            C1440a<?, ?>[] aVarArr2 = f7082b;
            if (aVarArr == aVarArr2 || (andSet = this.observers.getAndSet(aVarArr2)) == aVarArr2) {
                return false;
            }
            for (C1440a<?, ?> aVar : andSet) {
                Objects.requireNonNull(aVar);
                DisposableHelper.m1736a(aVar);
            }
            return true;
        }

        /* renamed from: h */
        public void m9320h() {
            if (getAndIncrement() == 0) {
                m9319j();
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.cancelled;
        }

        /* JADX WARN: Code restructure failed: missing block: B:123:0x0004, code lost:
            continue;
         */
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m9319j() {
            /*
                Method dump skipped, instructions count: 299
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p111cs.ObservableFlatMap.C1441b.m9319j():void");
        }

        /* renamed from: k */
        public void m9318k(C1440a<T, U> aVar) {
            C1440a<?, ?>[] aVarArr;
            C1440a<?, ?>[] aVarArr2;
            do {
                aVarArr = this.observers.get();
                int length = aVarArr.length;
                if (length != 0) {
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            i = -1;
                            break;
                        } else if (aVarArr[i] == aVar) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            aVarArr2 = f7081a;
                        } else {
                            C1440a<?, ?>[] aVarArr3 = new C1440a[length - 1];
                            System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                            System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                            aVarArr2 = aVarArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.observers.compareAndSet(aVarArr, aVarArr2));
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
            if (decrementAndGet() == 0) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v8, types: [tencent.yr.g] */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m9317l(tencent.p578rr.ObservableSource<? extends U> r8) {
            /*
                r7 = this;
            L0:
                boolean r0 = r8 instanceof java.util.concurrent.Callable
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L8e
                java.util.concurrent.Callable r8 = (java.util.concurrent.Callable) r8
                r0 = 2147483647(0x7fffffff, float:NaN)
                java.lang.Object r8 = r8.call()     // Catch: java.lang.Throwable -> L60
                if (r8 != 0) goto L12
                goto L6c
            L12:
                int r3 = r7.get()
                if (r3 != 0) goto L2a
                boolean r3 = r7.compareAndSet(r1, r2)
                if (r3 == 0) goto L2a
                tencent.rr.i<? super U> r3 = r7.downstream
                r3.mo22d(r8)
                int r8 = r7.decrementAndGet()
                if (r8 != 0) goto L5c
                goto L6c
            L2a:
                tencent.yr.f<U> r3 = r7.queue
                if (r3 != 0) goto L43
                int r3 = r7.maxConcurrency
                if (r3 != r0) goto L3a
                tencent.es.b r3 = new tencent.es.b
                int r4 = r7.bufferSize
                r3.<init>(r4)
                goto L41
            L3a:
                tencent.es.a r3 = new tencent.es.a
                int r4 = r7.maxConcurrency
                r3.<init>(r4)
            L41:
                r7.queue = r3
            L43:
                boolean r8 = r3.mo32h(r8)
                if (r8 != 0) goto L54
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r3 = "Scalar queue full?!"
                r8.<init>(r3)
                r7.mo25a(r8)
                goto L6c
            L54:
                int r8 = r7.getAndIncrement()
                if (r8 == 0) goto L5c
                r8 = r1
                goto L6d
            L5c:
                r7.m9319j()
                goto L6c
            L60:
                r8 = move-exception
                tencent.p485or.C4209e.m5271h(r8)
                tencent.is.b r3 = r7.errors
                r3.m8071a(r8)
                r7.m9320h()
            L6c:
                r8 = r2
            L6d:
                if (r8 == 0) goto Lc2
                int r8 = r7.maxConcurrency
                if (r8 == r0) goto Lc2
                monitor-enter(r7)
                java.util.Queue<tencent.rr.h<? extends U>> r8 = r7.sources     // Catch: java.lang.Throwable -> L8b
                java.lang.Object r8 = r8.poll()     // Catch: java.lang.Throwable -> L8b
                tencent.rr.h r8 = (tencent.p578rr.ObservableSource) r8     // Catch: java.lang.Throwable -> L8b
                if (r8 != 0) goto L84
                int r0 = r7.wip     // Catch: java.lang.Throwable -> L8b
                int r0 = r0 - r2
                r7.wip = r0     // Catch: java.lang.Throwable -> L8b
                r1 = r2
            L84:
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L8b
                if (r1 == 0) goto L0
                r7.m9320h()
                goto Lc2
            L8b:
                r8 = move-exception
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L8b
                throw r8
            L8e:
                tencent.cs.d$a r0 = new tencent.cs.d$a
                long r3 = r7.uniqueId
                r5 = 1
                long r5 = r5 + r3
                r7.uniqueId = r5
                r0.<init>(r7, r3)
            L9a:
                java.util.concurrent.atomic.AtomicReference<tencent.cs.d$a<?, ?>[]> r3 = r7.observers
                java.lang.Object r3 = r3.get()
                tencent.cs.d$a[] r3 = (tencent.p111cs.ObservableFlatMap.C1440a[]) r3
                tencent.cs.d$a<?, ?>[] r4 = tencent.p111cs.ObservableFlatMap.C1441b.f7082b
                if (r3 != r4) goto Laa
                tencent.p733wr.DisposableHelper.m1736a(r0)
                goto Lbd
            Laa:
                int r4 = r3.length
                int r5 = r4 + 1
                tencent.cs.d$a[] r5 = new tencent.p111cs.ObservableFlatMap.C1440a[r5]
                java.lang.System.arraycopy(r3, r1, r5, r1, r4)
                r5[r4] = r0
                java.util.concurrent.atomic.AtomicReference<tencent.cs.d$a<?, ?>[]> r4 = r7.observers
                boolean r3 = r4.compareAndSet(r3, r5)
                if (r3 == 0) goto L9a
                r1 = r2
            Lbd:
                if (r1 == 0) goto Lc2
                r8.mo3717f(r0)
            Lc2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p111cs.ObservableFlatMap.C1441b.m9317l(tencent.rr.h):void");
        }
    }

    public ObservableFlatMap(ObservableSource<T> hVar, AbstractC5961d<? super T, ? extends ObservableSource<? extends U>> dVar, boolean z, int i, int i2) {
        super(hVar);
        this.f7076b = dVar;
        this.f7077c = z;
        this.f7078d = i;
        this.f7079e = i2;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super U> iVar) {
        boolean z;
        ObservableSource<T> hVar = this.f7073a;
        AbstractC5961d<? super T, ? extends ObservableSource<? extends U>> dVar = this.f7076b;
        EmptyDisposable cVar = EmptyDisposable.INSTANCE;
        if (hVar instanceof Callable) {
            z = true;
            try {
                Object obj = (Object) ((Callable) hVar).call();
                if (obj == 0) {
                    iVar.mo23c(cVar);
                    iVar.mo24b();
                } else {
                    try {
                        ObservableSource<? extends U> apply = dVar.apply(obj);
                        Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                        ObservableSource<? extends U> hVar2 = apply;
                        if (hVar2 instanceof Callable) {
                            try {
                                Object call = ((Callable) hVar2).call();
                                if (call == null) {
                                    iVar.mo23c(cVar);
                                    iVar.mo24b();
                                } else {
                                    ObservableScalarXMap kVar = new ObservableScalarXMap(iVar, call);
                                    iVar.mo23c(kVar);
                                    kVar.run();
                                }
                            } catch (Throwable th) {
                                C4209e.m5271h(th);
                                iVar.mo23c(cVar);
                                iVar.mo25a(th);
                            }
                        } else {
                            hVar2.mo3717f(iVar);
                        }
                    } catch (Throwable th2) {
                        C4209e.m5271h(th2);
                        iVar.mo23c(cVar);
                        iVar.mo25a(th2);
                    }
                }
            } catch (Throwable th3) {
                C4209e.m5271h(th3);
                iVar.mo23c(cVar);
                iVar.mo25a(th3);
            }
        } else {
            z = false;
        }
        if (!z) {
            this.f7073a.mo3717f(new C1441b(iVar, this.f7076b, this.f7077c, this.f7078d, this.f7079e));
        }
    }
}
