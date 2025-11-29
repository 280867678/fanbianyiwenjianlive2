package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.subjects.UnicastSubject;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableWindowTimed<T> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* renamed from: b */
    public final long f39096b;

    /* renamed from: c */
    public final long f39097c;

    /* renamed from: d */
    public final TimeUnit f39098d;

    /* renamed from: e */
    public final Scheduler f39099e;

    /* renamed from: f */
    public final long f39100f;

    /* renamed from: g */
    public final int f39101g;

    /* renamed from: h */
    public final boolean f39102h;

    /* loaded from: classes2.dex */
    static final class WindowExactBoundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {

        /* renamed from: g */
        public final long f39103g;

        /* renamed from: h */
        public final TimeUnit f39104h;

        /* renamed from: i */
        public final Scheduler f39105i;

        /* renamed from: j */
        public final int f39106j;

        /* renamed from: k */
        public final boolean f39107k;

        /* renamed from: l */
        public final long f39108l;

        /* renamed from: m */
        public final Scheduler.Worker f39109m;

        /* renamed from: n */
        public long f39110n;

        /* renamed from: o */
        public long f39111o;

        /* renamed from: p */
        public Disposable f39112p;

        /* renamed from: q */
        public UnicastSubject<T> f39113q;

        /* renamed from: r */
        public volatile boolean f39114r;

        /* renamed from: s */
        public final AtomicReference<Disposable> f39115s = new AtomicReference<>();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConsumerIndexHolder implements Runnable {

            /* renamed from: a */
            public final long f39116a;

            /* renamed from: b */
            public final WindowExactBoundedObserver<?> f39117b;

            public ConsumerIndexHolder(long j, WindowExactBoundedObserver<?> windowExactBoundedObserver) {
                this.f39116a = j;
                this.f39117b = windowExactBoundedObserver;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowExactBoundedObserver<?> windowExactBoundedObserver = this.f39117b;
                if (!windowExactBoundedObserver.f35666d) {
                    windowExactBoundedObserver.f35665c.offer(this);
                } else {
                    windowExactBoundedObserver.f39114r = true;
                    windowExactBoundedObserver.m4900g();
                }
                if (windowExactBoundedObserver.m5555e()) {
                    windowExactBoundedObserver.m4899h();
                }
            }
        }

        public WindowExactBoundedObserver(Observer<? super Observable<T>> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i, long j2, boolean z) {
            super(observer, new MpscLinkedQueue());
            this.f39103g = j;
            this.f39104h = timeUnit;
            this.f39105i = scheduler;
            this.f39106j = i;
            this.f39108l = j2;
            this.f39107k = z;
            if (z) {
                this.f39109m = scheduler.mo4526b();
            } else {
                this.f39109m = null;
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f35667e = true;
            if (m5555e()) {
                m4899h();
            }
            this.f35664b.mo115c();
            m4900g();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35666d;
        }

        /* renamed from: g */
        public void m4900g() {
            DisposableHelper.m5617a(this.f39115s);
            Scheduler.Worker worker = this.f39109m;
            if (worker != null) {
                worker.mo124a();
            }
        }

        /* renamed from: h */
        public void m4899h() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f35665c;
            Observer<? super V> observer = this.f35664b;
            UnicastSubject<T> unicastSubject = this.f39113q;
            int i = 1;
            while (!this.f39114r) {
                boolean z = this.f35667e;
                T t = (T) mpscLinkedQueue.poll();
                boolean z2 = t == null;
                boolean z3 = t instanceof ConsumerIndexHolder;
                if (z && (z2 || z3)) {
                    this.f39113q = null;
                    mpscLinkedQueue.clear();
                    m4900g();
                    Throwable th = this.f35668f;
                    if (th != null) {
                        unicastSubject.mo117a(th);
                        return;
                    } else {
                        unicastSubject.mo115c();
                        return;
                    }
                } else if (z2) {
                    i = mo4650a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (z3) {
                    ConsumerIndexHolder consumerIndexHolder = (ConsumerIndexHolder) t;
                    if (this.f39107k || this.f39111o == consumerIndexHolder.f39116a) {
                        unicastSubject.mo115c();
                        this.f39110n = 0L;
                        unicastSubject = UnicastSubject.m4468b(this.f39106j);
                        this.f39113q = unicastSubject;
                        observer.mo118a(unicastSubject);
                    }
                } else {
                    NotificationLite.m4657b(t);
                    unicastSubject.mo118a((UnicastSubject<T>) t);
                    long j = this.f39110n + 1;
                    if (j >= this.f39108l) {
                        this.f39111o++;
                        this.f39110n = 0L;
                        unicastSubject.mo115c();
                        unicastSubject = UnicastSubject.m4468b(this.f39106j);
                        this.f39113q = unicastSubject;
                        this.f35664b.mo118a(unicastSubject);
                        if (this.f39107k) {
                            Disposable disposable = this.f39115s.get();
                            disposable.mo124a();
                            Scheduler.Worker worker = this.f39109m;
                            ConsumerIndexHolder consumerIndexHolder2 = new ConsumerIndexHolder(this.f39111o, this);
                            long j2 = this.f39103g;
                            Disposable a = worker.mo4779a(consumerIndexHolder2, j2, j2, this.f39104h);
                            if (!this.f39115s.compareAndSet(disposable, a)) {
                                a.mo124a();
                            }
                        }
                    } else {
                        this.f39110n = j;
                    }
                }
            }
            this.f39112p.mo124a();
            mpscLinkedQueue.clear();
            m4900g();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            Disposable disposable2;
            if (DisposableHelper.m5618a(this.f39112p, disposable)) {
                this.f39112p = disposable;
                Observer<? super V> observer = this.f35664b;
                observer.mo119a((Disposable) this);
                if (!this.f35666d) {
                    UnicastSubject<T> b = UnicastSubject.m4468b(this.f39106j);
                    this.f39113q = b;
                    observer.mo118a(b);
                    ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f39111o, this);
                    if (this.f39107k) {
                        Scheduler.Worker worker = this.f39109m;
                        long j = this.f39103g;
                        disposable2 = worker.mo4779a(consumerIndexHolder, j, j, this.f39104h);
                    } else {
                        Scheduler scheduler = this.f39105i;
                        long j2 = this.f39103g;
                        disposable2 = scheduler.mo4753a(consumerIndexHolder, j2, j2, this.f39104h);
                    }
                    DisposableHelper.m5616a(this.f39115s, disposable2);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f39114r) {
                if (m5554f()) {
                    UnicastSubject<T> unicastSubject = this.f39113q;
                    unicastSubject.mo118a((UnicastSubject<T>) t);
                    long j = this.f39110n + 1;
                    if (j >= this.f39108l) {
                        this.f39111o++;
                        this.f39110n = 0L;
                        unicastSubject.mo115c();
                        UnicastSubject<T> b = UnicastSubject.m4468b(this.f39106j);
                        this.f39113q = b;
                        this.f35664b.mo118a(b);
                        if (this.f39107k) {
                            this.f39115s.get().mo124a();
                            Scheduler.Worker worker = this.f39109m;
                            ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f39111o, this);
                            long j2 = this.f39103g;
                            DisposableHelper.m5616a(this.f39115s, worker.mo4779a(consumerIndexHolder, j2, j2, this.f39104h));
                        }
                    } else {
                        this.f39110n = j;
                    }
                    if (mo4650a(-1) == 0) {
                        return;
                    }
                } else {
                    SimpleQueue simpleQueue = this.f35665c;
                    NotificationLite.m4651e(t);
                    simpleQueue.offer(t);
                    if (!m5555e()) {
                        return;
                    }
                }
                m4899h();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f35668f = th;
            this.f35667e = true;
            if (m5555e()) {
                m4899h();
            }
            this.f35664b.mo117a(th);
            m4900g();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35666d = true;
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Observable<T>> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        long j = this.f39096b;
        long j2 = this.f39097c;
        if (j == j2) {
            long j3 = this.f39100f;
            if (j3 == Long.MAX_VALUE) {
                this.f37911a.mo4970a(new WindowExactUnboundedObserver(serializedObserver, j, this.f39098d, this.f39099e, this.f39101g));
            } else {
                this.f37911a.mo4970a(new WindowExactBoundedObserver(serializedObserver, j, this.f39098d, this.f39099e, this.f39101g, j3, this.f39102h));
            }
        } else {
            this.f37911a.mo4970a(new WindowSkipObserver(serializedObserver, j, j2, this.f39098d, this.f39099e.mo4526b(), this.f39101g));
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowExactUnboundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Observer<T>, Disposable, Runnable {

        /* renamed from: g */
        public static final Object f39118g = new Object();

        /* renamed from: h */
        public final long f39119h;

        /* renamed from: i */
        public final TimeUnit f39120i;

        /* renamed from: j */
        public final Scheduler f39121j;

        /* renamed from: k */
        public final int f39122k;

        /* renamed from: l */
        public Disposable f39123l;

        /* renamed from: m */
        public UnicastSubject<T> f39124m;

        /* renamed from: n */
        public final AtomicReference<Disposable> f39125n = new AtomicReference<>();

        /* renamed from: o */
        public volatile boolean f39126o;

        public WindowExactUnboundedObserver(Observer<? super Observable<T>> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
            super(observer, new MpscLinkedQueue());
            this.f39119h = j;
            this.f39120i = timeUnit;
            this.f39121j = scheduler;
            this.f39122k = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39123l, disposable)) {
                this.f39123l = disposable;
                this.f39124m = UnicastSubject.m4468b(this.f39122k);
                Observer<? super V> observer = this.f35664b;
                observer.mo119a((Disposable) this);
                observer.mo118a(this.f39124m);
                if (!this.f35666d) {
                    Scheduler scheduler = this.f39121j;
                    long j = this.f39119h;
                    DisposableHelper.m5616a(this.f39125n, scheduler.mo4753a(this, j, j, this.f39120i));
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f35667e = true;
            if (m5555e()) {
                m4897h();
            }
            m4898g();
            this.f35664b.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35666d;
        }

        /* renamed from: g */
        public void m4898g() {
            DisposableHelper.m5617a(this.f39125n);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
            r2.mo117a(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
            r2.mo115c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
            r7.f39124m = null;
            r0.clear();
            m4898g();
            r0 = r7.f35668f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m4897h() {
            /*
                r7 = this;
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r7.f35665c
                io.reactivex.internal.queue.MpscLinkedQueue r0 = (io.reactivex.internal.queue.MpscLinkedQueue) r0
                io.reactivex.Observer<? super V> r1 = r7.f35664b
                io.reactivex.subjects.UnicastSubject<T> r2 = r7.f39124m
                r3 = 1
            L9:
                boolean r4 = r7.f39126o
                boolean r5 = r7.f35667e
                java.lang.Object r6 = r0.poll()
                if (r5 == 0) goto L2e
                if (r6 == 0) goto L19
                java.lang.Object r5 = io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.f39118g
                if (r6 != r5) goto L2e
            L19:
                r1 = 0
                r7.f39124m = r1
                r0.clear()
                r7.m4898g()
                java.lang.Throwable r0 = r7.f35668f
                if (r0 == 0) goto L2a
                r2.mo117a(r0)
                goto L2d
            L2a:
                r2.mo115c()
            L2d:
                return
            L2e:
                if (r6 != 0) goto L38
                int r3 = -r3
                int r3 = r7.mo4650a(r3)
                if (r3 != 0) goto L9
                return
            L38:
                java.lang.Object r5 = io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.f39118g
                if (r6 != r5) goto L53
                r2.mo115c()
                if (r4 != 0) goto L4d
                int r2 = r7.f39122k
                io.reactivex.subjects.UnicastSubject r2 = io.reactivex.subjects.UnicastSubject.m4468b(r2)
                r7.f39124m = r2
                r1.mo118a(r2)
                goto L9
            L4d:
                io.reactivex.disposables.Disposable r4 = r7.f39123l
                r4.mo124a()
                goto L9
            L53:
                io.reactivex.internal.util.NotificationLite.m4657b(r6)
                r2.mo118a(r6)
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.m4897h():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f35666d) {
                this.f39126o = true;
                m4898g();
            }
            this.f35665c.offer(f39118g);
            if (m5555e()) {
                m4897h();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f39126o) {
                if (m5554f()) {
                    this.f39124m.mo118a((UnicastSubject<T>) t);
                    if (mo4650a(-1) == 0) {
                        return;
                    }
                } else {
                    SimpleQueue simpleQueue = this.f35665c;
                    NotificationLite.m4651e(t);
                    simpleQueue.offer(t);
                    if (!m5555e()) {
                        return;
                    }
                }
                m4897h();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f35668f = th;
            this.f35667e = true;
            if (m5555e()) {
                m4897h();
            }
            m4898g();
            this.f35664b.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35666d = true;
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowSkipObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable, Runnable {

        /* renamed from: g */
        public final long f39127g;

        /* renamed from: h */
        public final long f39128h;

        /* renamed from: i */
        public final TimeUnit f39129i;

        /* renamed from: j */
        public final Scheduler.Worker f39130j;

        /* renamed from: k */
        public final int f39131k;

        /* renamed from: l */
        public final List<UnicastSubject<T>> f39132l = new LinkedList();

        /* renamed from: m */
        public Disposable f39133m;

        /* renamed from: n */
        public volatile boolean f39134n;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class CompletionTask implements Runnable {

            /* renamed from: a */
            public final UnicastSubject<T> f39135a;

            public CompletionTask(UnicastSubject<T> unicastSubject) {
                this.f39135a = unicastSubject;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowSkipObserver.this.m4896a((UnicastSubject) this.f39135a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SubjectWork<T> {

            /* renamed from: a */
            public final UnicastSubject<T> f39136a;

            /* renamed from: b */
            public final boolean f39137b;

            public SubjectWork(UnicastSubject<T> unicastSubject, boolean z) {
                this.f39136a = unicastSubject;
                this.f39137b = z;
            }
        }

        public WindowSkipObserver(Observer<? super Observable<T>> observer, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker, int i) {
            super(observer, new MpscLinkedQueue());
            this.f39127g = j;
            this.f39128h = j2;
            this.f39129i = timeUnit;
            this.f39130j = worker;
            this.f39131k = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39133m, disposable)) {
                this.f39133m = disposable;
                this.f35664b.mo119a((Disposable) this);
                if (!this.f35666d) {
                    UnicastSubject<T> b = UnicastSubject.m4468b(this.f39131k);
                    this.f39132l.add(b);
                    this.f35664b.mo118a(b);
                    this.f39130j.mo4524a(new CompletionTask(b), this.f39127g, this.f39129i);
                    Scheduler.Worker worker = this.f39130j;
                    long j = this.f39128h;
                    worker.mo4779a(this, j, j, this.f39129i);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f35667e = true;
            if (m5555e()) {
                m4894h();
            }
            this.f35664b.mo115c();
            m4895g();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35666d;
        }

        /* renamed from: g */
        public void m4895g() {
            this.f39130j.mo124a();
        }

        /* renamed from: h */
        public void m4894h() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f35665c;
            Observer<? super V> observer = this.f35664b;
            List<UnicastSubject<T>> list = this.f39132l;
            int i = 1;
            while (!this.f39134n) {
                boolean z = this.f35667e;
                T t = (T) mpscLinkedQueue.poll();
                boolean z2 = t == null;
                boolean z3 = t instanceof SubjectWork;
                if (z && (z2 || z3)) {
                    mpscLinkedQueue.clear();
                    Throwable th = this.f35668f;
                    if (th != null) {
                        for (UnicastSubject<T> unicastSubject : list) {
                            unicastSubject.mo117a(th);
                        }
                    } else {
                        for (UnicastSubject<T> unicastSubject2 : list) {
                            unicastSubject2.mo115c();
                        }
                    }
                    m4895g();
                    list.clear();
                    return;
                } else if (z2) {
                    i = mo4650a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (z3) {
                    SubjectWork subjectWork = (SubjectWork) t;
                    if (!subjectWork.f39137b) {
                        list.remove(subjectWork.f39136a);
                        subjectWork.f39136a.mo115c();
                        if (list.isEmpty() && this.f35666d) {
                            this.f39134n = true;
                        }
                    } else if (!this.f35666d) {
                        UnicastSubject<T> b = UnicastSubject.m4468b(this.f39131k);
                        list.add(b);
                        observer.mo118a(b);
                        this.f39130j.mo4524a(new CompletionTask(b), this.f39127g, this.f39129i);
                    }
                } else {
                    for (UnicastSubject<T> unicastSubject3 : list) {
                        unicastSubject3.mo118a((UnicastSubject<T>) t);
                    }
                }
            }
            this.f39133m.mo124a();
            m4895g();
            mpscLinkedQueue.clear();
            list.clear();
        }

        @Override // java.lang.Runnable
        public void run() {
            SubjectWork subjectWork = new SubjectWork(UnicastSubject.m4468b(this.f39131k), true);
            if (!this.f35666d) {
                this.f35665c.offer(subjectWork);
            }
            if (m5555e()) {
                m4894h();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (m5554f()) {
                for (UnicastSubject<T> unicastSubject : this.f39132l) {
                    unicastSubject.mo118a((UnicastSubject<T>) t);
                }
                if (mo4650a(-1) == 0) {
                    return;
                }
            } else {
                this.f35665c.offer(t);
                if (!m5555e()) {
                    return;
                }
            }
            m4894h();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f35668f = th;
            this.f35667e = true;
            if (m5555e()) {
                m4894h();
            }
            this.f35664b.mo117a(th);
            m4895g();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35666d = true;
        }

        /* renamed from: a */
        public void m4896a(UnicastSubject<T> unicastSubject) {
            this.f35665c.offer(new SubjectWork(unicastSubject, false));
            if (m5555e()) {
                m4894h();
            }
        }
    }
}
