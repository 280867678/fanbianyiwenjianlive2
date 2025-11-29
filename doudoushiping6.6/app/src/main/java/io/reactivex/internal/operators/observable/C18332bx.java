package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.AbstractC17883k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.C18560l;
import io.reactivex.subjects.UnicastSubject;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.operators.observable.bx */
/* loaded from: classes3.dex */
public final class C18332bx<T> extends AbstractC18238a<T, AbstractC18590z<T>> {

    /* renamed from: b */
    final long f58294b;

    /* renamed from: c */
    final long f58295c;

    /* renamed from: d */
    final TimeUnit f58296d;

    /* renamed from: e */
    final AbstractC17743ah f58297e;

    /* renamed from: f */
    final long f58298f;

    /* renamed from: g */
    final int f58299g;

    /* renamed from: h */
    final boolean f58300h;

    public C18332bx(AbstractC17740ae<T> aeVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, long j3, int i, boolean z) {
        super(aeVar);
        this.f58294b = j;
        this.f58295c = j2;
        this.f58296d = timeUnit;
        this.f58297e = ahVar;
        this.f58298f = j3;
        this.f58299g = i;
        this.f58300h = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super AbstractC18590z<T>> agVar) {
        C18560l lVar = new C18560l(agVar);
        if (this.f58294b != this.f58295c) {
            this.f58049a.subscribe(new RunnableC18336c(lVar, this.f58294b, this.f58295c, this.f58296d, this.f58297e.mo16608b(), this.f58299g));
        } else if (this.f58298f == Long.MAX_VALUE) {
            this.f58049a.subscribe(new RunnableC18335b(lVar, this.f58294b, this.f58296d, this.f58297e, this.f58299g));
        } else {
            this.f58049a.subscribe(new C18333a(lVar, this.f58294b, this.f58296d, this.f58297e, this.f58299g, this.f58298f, this.f58300h));
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.bx$b */
    /* loaded from: classes.dex */
    static final class RunnableC18335b<T> extends AbstractC17883k<T, Object, AbstractC18590z<T>> implements AbstractC17742ag<T>, AbstractC17789b, Runnable {

        /* renamed from: R */
        static final Object f58316R = new Object();

        /* renamed from: K */
        final long f58317K;

        /* renamed from: L */
        final TimeUnit f58318L;

        /* renamed from: M */
        final AbstractC17743ah f58319M;

        /* renamed from: N */
        final int f58320N;

        /* renamed from: O */
        AbstractC17789b f58321O;

        /* renamed from: P */
        UnicastSubject<T> f58322P;

        /* renamed from: Q */
        final AtomicReference<AbstractC17789b> f58323Q = new AtomicReference<>();

        /* renamed from: S */
        volatile boolean f58324S;

        RunnableC18335b(AbstractC17742ag<? super AbstractC18590z<T>> agVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
            super(agVar, new MpscLinkedQueue());
            this.f58317K = j;
            this.f58318L = timeUnit;
            this.f58319M = ahVar;
            this.f58320N = i;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58321O, bVar)) {
                this.f58321O = bVar;
                this.f58322P = UnicastSubject.m15590i(this.f58320N);
                AbstractC17742ag<? super V> agVar = this.f56532a;
                agVar.onSubscribe(this);
                agVar.onNext(this.f58322P);
                if (!this.f56534c) {
                    AbstractC17743ah ahVar = this.f58319M;
                    long j = this.f58317K;
                    DisposableHelper.replace(this.f58323Q, ahVar.mo16614a(this, j, j, this.f58318L));
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58324S) {
                if (m16915d()) {
                    this.f58322P.onNext(t);
                    if (mo16551a(-1) == 0) {
                        return;
                    }
                } else {
                    this.f56533b.offer(NotificationLite.next(t));
                    if (!mo16548c()) {
                        return;
                    }
                }
                m16706g();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f56536e = th;
            this.f56535d = true;
            if (mo16548c()) {
                m16706g();
            }
            m16707f();
            this.f56532a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f56535d = true;
            if (mo16548c()) {
                m16706g();
            }
            m16707f();
            this.f56532a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56534c = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56534c;
        }

        /* renamed from: f */
        void m16707f() {
            DisposableHelper.dispose(this.f58323Q);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f56534c) {
                this.f58324S = true;
                m16707f();
            }
            this.f56533b.offer(f58316R);
            if (mo16548c()) {
                m16706g();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
            r7.f58322P = null;
            r0.clear();
            m16707f();
            r0 = r7.f56536e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void m16706g() {
            /*
                r7 = this;
                io.reactivex.internal.a.n<U> r0 = r7.f56533b
                io.reactivex.internal.queue.MpscLinkedQueue r0 = (io.reactivex.internal.queue.MpscLinkedQueue) r0
                io.reactivex.ag<? super V> r1 = r7.f56532a
                io.reactivex.subjects.UnicastSubject<T> r2 = r7.f58322P
                r3 = 1
            L9:
                boolean r4 = r7.f58324S
                boolean r5 = r7.f56535d
                java.lang.Object r6 = r0.poll()
                if (r5 == 0) goto L2e
                if (r6 == 0) goto L19
                java.lang.Object r5 = io.reactivex.internal.operators.observable.C18332bx.RunnableC18335b.f58316R
                if (r6 != r5) goto L2e
            L19:
                r1 = 0
                r7.f58322P = r1
                r0.clear()
                r7.m16707f()
                java.lang.Throwable r0 = r7.f56536e
                if (r0 == 0) goto L2a
                r2.onError(r0)
                goto L2d
            L2a:
                r2.onComplete()
            L2d:
                return
            L2e:
                if (r6 != 0) goto L38
                int r3 = -r3
                int r3 = r7.mo16551a(r3)
                if (r3 != 0) goto L9
                return
            L38:
                java.lang.Object r5 = io.reactivex.internal.operators.observable.C18332bx.RunnableC18335b.f58316R
                if (r6 != r5) goto L53
                r2.onComplete()
                if (r4 != 0) goto L4d
                int r2 = r7.f58320N
                io.reactivex.subjects.UnicastSubject r2 = io.reactivex.subjects.UnicastSubject.m15590i(r2)
                r7.f58322P = r2
                r1.onNext(r2)
                goto L9
            L4d:
                io.reactivex.disposables.b r4 = r7.f58321O
                r4.dispose()
                goto L9
            L53:
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.getValue(r6)
                r2.onNext(r4)
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.C18332bx.RunnableC18335b.m16706g():void");
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.bx$a */
    /* loaded from: classes.dex */
    static final class C18333a<T> extends AbstractC17883k<T, Object, AbstractC18590z<T>> implements AbstractC17789b {

        /* renamed from: K */
        final long f58301K;

        /* renamed from: L */
        final TimeUnit f58302L;

        /* renamed from: M */
        final AbstractC17743ah f58303M;

        /* renamed from: N */
        final int f58304N;

        /* renamed from: O */
        final boolean f58305O;

        /* renamed from: P */
        final long f58306P;

        /* renamed from: Q */
        final AbstractC17743ah.AbstractC17746c f58307Q;

        /* renamed from: R */
        long f58308R;

        /* renamed from: S */
        long f58309S;

        /* renamed from: T */
        AbstractC17789b f58310T;

        /* renamed from: U */
        UnicastSubject<T> f58311U;

        /* renamed from: V */
        volatile boolean f58312V;

        /* renamed from: W */
        final AtomicReference<AbstractC17789b> f58313W = new AtomicReference<>();

        C18333a(AbstractC17742ag<? super AbstractC18590z<T>> agVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, long j2, boolean z) {
            super(agVar, new MpscLinkedQueue());
            this.f58301K = j;
            this.f58302L = timeUnit;
            this.f58303M = ahVar;
            this.f58304N = i;
            this.f58306P = j2;
            this.f58305O = z;
            if (z) {
                this.f58307Q = ahVar.mo16608b();
            } else {
                this.f58307Q = null;
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            AbstractC17789b bVar2;
            if (DisposableHelper.validate(this.f58310T, bVar)) {
                this.f58310T = bVar;
                AbstractC17742ag<? super V> agVar = this.f56532a;
                agVar.onSubscribe(this);
                if (!this.f56534c) {
                    UnicastSubject<T> i = UnicastSubject.m15590i(this.f58304N);
                    this.f58311U = i;
                    agVar.onNext(i);
                    RunnableC18334a aVar = new RunnableC18334a(this.f58309S, this);
                    if (this.f58305O) {
                        AbstractC17743ah.AbstractC17746c cVar = this.f58307Q;
                        long j = this.f58301K;
                        bVar2 = cVar.mo16638a(aVar, j, j, this.f58302L);
                    } else {
                        AbstractC17743ah ahVar = this.f58303M;
                        long j2 = this.f58301K;
                        bVar2 = ahVar.mo16614a(aVar, j2, j2, this.f58302L);
                    }
                    DisposableHelper.replace(this.f58313W, bVar2);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58312V) {
                if (m16915d()) {
                    UnicastSubject<T> unicastSubject = this.f58311U;
                    unicastSubject.onNext(t);
                    long j = this.f58308R + 1;
                    if (j >= this.f58306P) {
                        this.f58309S++;
                        this.f58308R = 0L;
                        unicastSubject.onComplete();
                        UnicastSubject<T> i = UnicastSubject.m15590i(this.f58304N);
                        this.f58311U = i;
                        this.f56532a.onNext(i);
                        if (this.f58305O) {
                            this.f58313W.get().dispose();
                            AbstractC17743ah.AbstractC17746c cVar = this.f58307Q;
                            RunnableC18334a aVar = new RunnableC18334a(this.f58309S, this);
                            long j2 = this.f58301K;
                            DisposableHelper.replace(this.f58313W, cVar.mo16638a(aVar, j2, j2, this.f58302L));
                        }
                    } else {
                        this.f58308R = j;
                    }
                    if (mo16551a(-1) == 0) {
                        return;
                    }
                } else {
                    this.f56533b.offer(NotificationLite.next(t));
                    if (!mo16548c()) {
                        return;
                    }
                }
                m16708g();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f56536e = th;
            this.f56535d = true;
            if (mo16548c()) {
                m16708g();
            }
            this.f56532a.onError(th);
            m16709f();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f56535d = true;
            if (mo16548c()) {
                m16708g();
            }
            this.f56532a.onComplete();
            m16709f();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56534c = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56534c;
        }

        /* renamed from: f */
        void m16709f() {
            DisposableHelper.dispose(this.f58313W);
            AbstractC17743ah.AbstractC17746c cVar = this.f58307Q;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* renamed from: g */
        void m16708g() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f56533b;
            AbstractC17742ag<? super V> agVar = this.f56532a;
            UnicastSubject<T> unicastSubject = this.f58311U;
            int i = 1;
            while (!this.f58312V) {
                boolean z = this.f56535d;
                Object poll = mpscLinkedQueue.poll();
                boolean z2 = poll == null;
                boolean z3 = poll instanceof RunnableC18334a;
                if (z && (z2 || z3)) {
                    this.f58311U = null;
                    mpscLinkedQueue.clear();
                    m16709f();
                    Throwable th = this.f56536e;
                    if (th != null) {
                        unicastSubject.onError(th);
                        return;
                    } else {
                        unicastSubject.onComplete();
                        return;
                    }
                } else if (z2) {
                    i = mo16551a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (z3) {
                    RunnableC18334a aVar = (RunnableC18334a) poll;
                    if (this.f58305O || this.f58309S == aVar.f58314a) {
                        unicastSubject.onComplete();
                        this.f58308R = 0L;
                        unicastSubject = UnicastSubject.m15590i(this.f58304N);
                        this.f58311U = unicastSubject;
                        agVar.onNext(unicastSubject);
                    }
                } else {
                    unicastSubject.onNext((T) NotificationLite.getValue(poll));
                    long j = this.f58308R + 1;
                    if (j >= this.f58306P) {
                        this.f58309S++;
                        this.f58308R = 0L;
                        unicastSubject.onComplete();
                        unicastSubject = UnicastSubject.m15590i(this.f58304N);
                        this.f58311U = unicastSubject;
                        this.f56532a.onNext(unicastSubject);
                        if (this.f58305O) {
                            AbstractC17789b bVar = this.f58313W.get();
                            bVar.dispose();
                            AbstractC17743ah.AbstractC17746c cVar = this.f58307Q;
                            RunnableC18334a aVar2 = new RunnableC18334a(this.f58309S, this);
                            long j2 = this.f58301K;
                            AbstractC17789b a = cVar.mo16638a(aVar2, j2, j2, this.f58302L);
                            if (!this.f58313W.compareAndSet(bVar, a)) {
                                a.dispose();
                            }
                        }
                    } else {
                        this.f58308R = j;
                    }
                }
            }
            this.f58310T.dispose();
            mpscLinkedQueue.clear();
            m16709f();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.observable.bx$a$a */
        /* loaded from: classes.dex */
        public static final class RunnableC18334a implements Runnable {

            /* renamed from: a */
            final long f58314a;

            /* renamed from: b */
            final C18333a<?> f58315b;

            RunnableC18334a(long j, C18333a<?> aVar) {
                this.f58314a = j;
                this.f58315b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C18333a<?> aVar = this.f58315b;
                if (!((C18333a) aVar).f56534c) {
                    ((C18333a) aVar).f56533b.offer(this);
                } else {
                    aVar.f58312V = true;
                    aVar.m16709f();
                }
                if (aVar.mo16548c()) {
                    aVar.m16708g();
                }
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.bx$c */
    /* loaded from: classes.dex */
    static final class RunnableC18336c<T> extends AbstractC17883k<T, Object, AbstractC18590z<T>> implements AbstractC17789b, Runnable {

        /* renamed from: K */
        final long f58325K;

        /* renamed from: L */
        final long f58326L;

        /* renamed from: M */
        final TimeUnit f58327M;

        /* renamed from: N */
        final AbstractC17743ah.AbstractC17746c f58328N;

        /* renamed from: O */
        final int f58329O;

        /* renamed from: P */
        final List<UnicastSubject<T>> f58330P = new LinkedList();

        /* renamed from: Q */
        AbstractC17789b f58331Q;

        /* renamed from: R */
        volatile boolean f58332R;

        RunnableC18336c(AbstractC17742ag<? super AbstractC18590z<T>> agVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar, int i) {
            super(agVar, new MpscLinkedQueue());
            this.f58325K = j;
            this.f58326L = j2;
            this.f58327M = timeUnit;
            this.f58328N = cVar;
            this.f58329O = i;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58331Q, bVar)) {
                this.f58331Q = bVar;
                this.f56532a.onSubscribe(this);
                if (!this.f56534c) {
                    UnicastSubject<T> i = UnicastSubject.m15590i(this.f58329O);
                    this.f58330P.add(i);
                    this.f56532a.onNext(i);
                    this.f58328N.mo16603a(new RunnableC18337a(i), this.f58325K, this.f58327M);
                    AbstractC17743ah.AbstractC17746c cVar = this.f58328N;
                    long j = this.f58326L;
                    cVar.mo16638a(this, j, j, this.f58327M);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (m16915d()) {
                for (UnicastSubject<T> unicastSubject : this.f58330P) {
                    unicastSubject.onNext(t);
                }
                if (mo16551a(-1) == 0) {
                    return;
                }
            } else {
                this.f56533b.offer(t);
                if (!mo16548c()) {
                    return;
                }
            }
            m16703g();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f56536e = th;
            this.f56535d = true;
            if (mo16548c()) {
                m16703g();
            }
            this.f56532a.onError(th);
            m16704f();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f56535d = true;
            if (mo16548c()) {
                m16703g();
            }
            this.f56532a.onComplete();
            m16704f();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56534c = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56534c;
        }

        /* renamed from: f */
        void m16704f() {
            this.f58328N.dispose();
        }

        /* renamed from: a */
        void m16705a(UnicastSubject<T> unicastSubject) {
            this.f56533b.offer(new C18338b(unicastSubject, false));
            if (mo16548c()) {
                m16703g();
            }
        }

        /* renamed from: g */
        void m16703g() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f56533b;
            AbstractC17742ag<? super V> agVar = this.f56532a;
            List<UnicastSubject<T>> list = this.f58330P;
            int i = 1;
            while (!this.f58332R) {
                boolean z = this.f56535d;
                T t = (T) mpscLinkedQueue.poll();
                boolean z2 = t == null;
                boolean z3 = t instanceof C18338b;
                if (z && (z2 || z3)) {
                    mpscLinkedQueue.clear();
                    Throwable th = this.f56536e;
                    if (th != null) {
                        for (UnicastSubject<T> unicastSubject : list) {
                            unicastSubject.onError(th);
                        }
                    } else {
                        for (UnicastSubject<T> unicastSubject2 : list) {
                            unicastSubject2.onComplete();
                        }
                    }
                    m16704f();
                    list.clear();
                    return;
                } else if (z2) {
                    i = mo16551a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (z3) {
                    C18338b bVar = (C18338b) t;
                    if (!bVar.f58336b) {
                        list.remove(bVar.f58335a);
                        bVar.f58335a.onComplete();
                        if (list.isEmpty() && this.f56534c) {
                            this.f58332R = true;
                        }
                    } else if (!this.f56534c) {
                        UnicastSubject<T> i2 = UnicastSubject.m15590i(this.f58329O);
                        list.add(i2);
                        agVar.onNext(i2);
                        this.f58328N.mo16603a(new RunnableC18337a(i2), this.f58325K, this.f58327M);
                    }
                } else {
                    for (UnicastSubject<T> unicastSubject3 : list) {
                        unicastSubject3.onNext(t);
                    }
                }
            }
            this.f58331Q.dispose();
            m16704f();
            mpscLinkedQueue.clear();
            list.clear();
        }

        @Override // java.lang.Runnable
        public void run() {
            C18338b bVar = new C18338b(UnicastSubject.m15590i(this.f58329O), true);
            if (!this.f56534c) {
                this.f56533b.offer(bVar);
            }
            if (mo16548c()) {
                m16703g();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.observable.bx$c$b */
        /* loaded from: classes.dex */
        public static final class C18338b<T> {

            /* renamed from: a */
            final UnicastSubject<T> f58335a;

            /* renamed from: b */
            final boolean f58336b;

            C18338b(UnicastSubject<T> unicastSubject, boolean z) {
                this.f58335a = unicastSubject;
                this.f58336b = z;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.observable.bx$c$a */
        /* loaded from: classes.dex */
        public final class RunnableC18337a implements Runnable {

            /* renamed from: b */
            private final UnicastSubject<T> f58334b;

            RunnableC18337a(UnicastSubject<T> unicastSubject) {
                this.f58334b = unicastSubject;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC18336c.this.m16705a(this.f58334b);
            }
        }
    }
}
