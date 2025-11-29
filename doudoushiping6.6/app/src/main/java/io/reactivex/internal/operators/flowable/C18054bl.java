package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC18513h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.C18583e;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bl */
/* loaded from: classes3.dex */
public final class C18054bl<T> extends AbstractC17985a<T, AbstractC18536j<T>> {

    /* renamed from: c */
    final long f57245c;

    /* renamed from: d */
    final long f57246d;

    /* renamed from: e */
    final TimeUnit f57247e;

    /* renamed from: f */
    final AbstractC17743ah f57248f;

    /* renamed from: g */
    final long f57249g;

    /* renamed from: h */
    final int f57250h;

    /* renamed from: i */
    final boolean f57251i;

    public C18054bl(AbstractC18536j<T> jVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, long j3, int i, boolean z) {
        super(jVar);
        this.f57245c = j;
        this.f57246d = j2;
        this.f57247e = timeUnit;
        this.f57248f = ahVar;
        this.f57249g = j3;
        this.f57250h = i;
        this.f57251i = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super AbstractC18536j<T>> cVar) {
        C18583e eVar = new C18583e(cVar);
        if (this.f57245c != this.f57246d) {
            this.f57088b.m16385a((AbstractC18541o) new RunnableC18058c(eVar, this.f57245c, this.f57246d, this.f57247e, this.f57248f.mo16608b(), this.f57250h));
        } else if (this.f57249g == Long.MAX_VALUE) {
            this.f57088b.m16385a((AbstractC18541o) new RunnableC18057b(eVar, this.f57245c, this.f57247e, this.f57248f, this.f57250h));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new C18055a(eVar, this.f57245c, this.f57247e, this.f57248f, this.f57250h, this.f57249g, this.f57251i));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bl$b */
    /* loaded from: classes.dex */
    static final class RunnableC18057b<T> extends AbstractC18513h<T, Object, AbstractC18536j<T>> implements AbstractC18541o<T>, Runnable, AbstractC20361d {

        /* renamed from: h */
        static final Object f57267h = new Object();

        /* renamed from: a */
        final long f57268a;

        /* renamed from: b */
        final TimeUnit f57269b;

        /* renamed from: c */
        final AbstractC17743ah f57270c;

        /* renamed from: d */
        final int f57271d;

        /* renamed from: e */
        AbstractC20361d f57272e;

        /* renamed from: f */
        UnicastProcessor<T> f57273f;

        /* renamed from: g */
        final SequentialDisposable f57274g = new SequentialDisposable();

        /* renamed from: i */
        volatile boolean f57275i;

        RunnableC18057b(AbstractC20360c<? super AbstractC18536j<T>> cVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
            super(cVar, new MpscLinkedQueue());
            this.f57268a = j;
            this.f57269b = timeUnit;
            this.f57270c = ahVar;
            this.f57271d = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57272e, dVar)) {
                this.f57272e = dVar;
                this.f57273f = UnicastProcessor.m15819m(this.f57271d);
                AbstractC20360c<? super V> cVar = this.f58927n;
                cVar.onSubscribe(this);
                long h = mo16530h();
                if (h != 0) {
                    cVar.onNext(this.f57273f);
                    if (h != Long.MAX_VALUE) {
                        mo16536a(1L);
                    }
                    if (!this.f58929p) {
                        SequentialDisposable sequentialDisposable = this.f57274g;
                        AbstractC17743ah ahVar = this.f57270c;
                        long j = this.f57268a;
                        if (sequentialDisposable.replace(ahVar.mo16614a(this, j, j, this.f57269b))) {
                            dVar.request(Long.MAX_VALUE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.f58929p = true;
                dVar.cancel();
                cVar.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57275i) {
                if (m16590f()) {
                    this.f57273f.onNext(t);
                    if (mo16537a(-1) == 0) {
                        return;
                    }
                } else {
                    this.f58928o.offer(NotificationLite.next(t));
                    if (!mo16532e()) {
                        return;
                    }
                }
                m16830b();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f58931r = th;
            this.f58930q = true;
            if (mo16532e()) {
                m16830b();
            }
            this.f58927n.onError(th);
            m16831a();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f58930q = true;
            if (mo16532e()) {
                m16830b();
            }
            this.f58927n.onComplete();
            m16831a();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            m16592b(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58929p = true;
        }

        /* renamed from: a */
        public void m16831a() {
            DisposableHelper.dispose(this.f57274g);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f58929p) {
                this.f57275i = true;
                m16831a();
            }
            this.f58928o.offer(f57267h);
            if (mo16532e()) {
                m16830b();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
            r10.f57273f = null;
            r0.clear();
            m16831a();
            r0 = r10.f58931r;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void m16830b() {
            /*
                r10 = this;
                io.reactivex.internal.a.n<U> r0 = r10.f58928o
                org.b.c<? super V> r1 = r10.f58927n
                io.reactivex.processors.UnicastProcessor<T> r2 = r10.f57273f
                r3 = 1
            L7:
                boolean r4 = r10.f57275i
                boolean r5 = r10.f58930q
                java.lang.Object r6 = r0.poll()
                r7 = 0
                if (r5 == 0) goto L2c
                if (r6 == 0) goto L18
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.C18054bl.RunnableC18057b.f57267h
                if (r6 != r5) goto L2c
            L18:
                r10.f57273f = r7
                r0.clear()
                r10.m16831a()
                java.lang.Throwable r0 = r10.f58931r
                if (r0 == 0) goto L28
                r2.onError(r0)
                goto L2b
            L28:
                r2.onComplete()
            L2b:
                return
            L2c:
                if (r6 != 0) goto L36
                int r3 = -r3
                int r3 = r10.mo16537a(r3)
                if (r3 != 0) goto L7
                return
            L36:
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.C18054bl.RunnableC18057b.f57267h
                if (r6 != r5) goto L83
                r2.onComplete()
                if (r4 != 0) goto L7d
                int r2 = r10.f57271d
                io.reactivex.processors.UnicastProcessor r2 = io.reactivex.processors.UnicastProcessor.m15819m(r2)
                r10.f57273f = r2
                long r4 = r10.mo16530h()
                r8 = 0
                int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r6 == 0) goto L63
                r1.onNext(r2)
                r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r8 == 0) goto L7
                r4 = 1
                r10.mo16536a(r4)
                goto L7
            L63:
                r10.f57273f = r7
                io.reactivex.internal.a.n<U> r0 = r10.f58928o
                r0.clear()
                org.b.d r0 = r10.f57272e
                r0.cancel()
                r10.m16831a()
                io.reactivex.exceptions.MissingBackpressureException r0 = new io.reactivex.exceptions.MissingBackpressureException
                java.lang.String r2 = "Could not deliver first window due to lack of requests."
                r0.<init>(r2)
                r1.onError(r0)
                return
            L7d:
                org.b.d r4 = r10.f57272e
                r4.cancel()
                goto L7
            L83:
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.getValue(r6)
                r2.onNext(r4)
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.C18054bl.RunnableC18057b.m16830b():void");
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bl$a */
    /* loaded from: classes.dex */
    static final class C18055a<T> extends AbstractC18513h<T, Object, AbstractC18536j<T>> implements AbstractC20361d {

        /* renamed from: a */
        final long f57252a;

        /* renamed from: b */
        final TimeUnit f57253b;

        /* renamed from: c */
        final AbstractC17743ah f57254c;

        /* renamed from: d */
        final int f57255d;

        /* renamed from: e */
        final boolean f57256e;

        /* renamed from: f */
        final long f57257f;

        /* renamed from: g */
        final AbstractC17743ah.AbstractC17746c f57258g;

        /* renamed from: h */
        long f57259h;

        /* renamed from: i */
        long f57260i;

        /* renamed from: j */
        AbstractC20361d f57261j;

        /* renamed from: k */
        UnicastProcessor<T> f57262k;

        /* renamed from: l */
        volatile boolean f57263l;

        /* renamed from: m */
        final SequentialDisposable f57264m = new SequentialDisposable();

        C18055a(AbstractC20360c<? super AbstractC18536j<T>> cVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, long j2, boolean z) {
            super(cVar, new MpscLinkedQueue());
            this.f57252a = j;
            this.f57253b = timeUnit;
            this.f57254c = ahVar;
            this.f57255d = i;
            this.f57257f = j2;
            this.f57256e = z;
            if (z) {
                this.f57258g = ahVar.mo16608b();
            } else {
                this.f57258g = null;
            }
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            AbstractC17789b bVar;
            if (SubscriptionHelper.validate(this.f57261j, dVar)) {
                this.f57261j = dVar;
                AbstractC20360c<? super V> cVar = this.f58927n;
                cVar.onSubscribe(this);
                if (!this.f58929p) {
                    UnicastProcessor<T> m = UnicastProcessor.m15819m(this.f57255d);
                    this.f57262k = m;
                    long h = mo16530h();
                    if (h != 0) {
                        cVar.onNext(m);
                        if (h != Long.MAX_VALUE) {
                            mo16536a(1L);
                        }
                        RunnableC18056a aVar = new RunnableC18056a(this.f57260i, this);
                        if (this.f57256e) {
                            AbstractC17743ah.AbstractC17746c cVar2 = this.f57258g;
                            long j = this.f57252a;
                            bVar = cVar2.mo16638a(aVar, j, j, this.f57253b);
                        } else {
                            AbstractC17743ah ahVar = this.f57254c;
                            long j2 = this.f57252a;
                            bVar = ahVar.mo16614a(aVar, j2, j2, this.f57253b);
                        }
                        if (this.f57264m.replace(bVar)) {
                            dVar.request(Long.MAX_VALUE);
                            return;
                        }
                        return;
                    }
                    this.f58929p = true;
                    dVar.cancel();
                    cVar.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57263l) {
                if (m16590f()) {
                    UnicastProcessor<T> unicastProcessor = this.f57262k;
                    unicastProcessor.onNext(t);
                    long j = this.f57259h + 1;
                    if (j >= this.f57257f) {
                        this.f57260i++;
                        this.f57259h = 0L;
                        unicastProcessor.onComplete();
                        long h = mo16530h();
                        if (h != 0) {
                            UnicastProcessor<T> m = UnicastProcessor.m15819m(this.f57255d);
                            this.f57262k = m;
                            this.f58927n.onNext(m);
                            if (h != Long.MAX_VALUE) {
                                mo16536a(1L);
                            }
                            if (this.f57256e) {
                                this.f57264m.get().dispose();
                                AbstractC17743ah.AbstractC17746c cVar = this.f57258g;
                                RunnableC18056a aVar = new RunnableC18056a(this.f57260i, this);
                                long j2 = this.f57252a;
                                this.f57264m.replace(cVar.mo16638a(aVar, j2, j2, this.f57253b));
                            }
                        } else {
                            this.f57262k = null;
                            this.f57261j.cancel();
                            this.f58927n.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                            m16835a();
                            return;
                        }
                    } else {
                        this.f57259h = j;
                    }
                    if (mo16537a(-1) == 0) {
                        return;
                    }
                } else {
                    this.f58928o.offer(NotificationLite.next(t));
                    if (!mo16532e()) {
                        return;
                    }
                }
                m16833b();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f58931r = th;
            this.f58930q = true;
            if (mo16532e()) {
                m16833b();
            }
            this.f58927n.onError(th);
            m16835a();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f58930q = true;
            if (mo16532e()) {
                m16833b();
            }
            this.f58927n.onComplete();
            m16835a();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            m16592b(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58929p = true;
        }

        /* renamed from: a */
        public void m16835a() {
            DisposableHelper.dispose(this.f57264m);
            AbstractC17743ah.AbstractC17746c cVar = this.f57258g;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* renamed from: b */
        void m16833b() {
            AbstractC17831o oVar = this.f58928o;
            AbstractC20360c<? super V> cVar = this.f58927n;
            UnicastProcessor<T> unicastProcessor = this.f57262k;
            int i = 1;
            while (!this.f57263l) {
                boolean z = this.f58930q;
                Object poll = oVar.poll();
                boolean z2 = poll == null;
                boolean z3 = poll instanceof RunnableC18056a;
                if (z && (z2 || z3)) {
                    this.f57262k = null;
                    oVar.clear();
                    Throwable th = this.f58931r;
                    if (th != null) {
                        unicastProcessor.onError(th);
                    } else {
                        unicastProcessor.onComplete();
                    }
                    m16835a();
                    return;
                } else if (z2) {
                    i = mo16537a(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    i = i;
                    if (z3) {
                        RunnableC18056a aVar = (RunnableC18056a) poll;
                        if (this.f57256e || this.f57260i == aVar.f57265a) {
                            unicastProcessor.onComplete();
                            this.f57259h = 0L;
                            unicastProcessor = UnicastProcessor.m15819m(this.f57255d);
                            this.f57262k = unicastProcessor;
                            long h = mo16530h();
                            if (h != 0) {
                                cVar.onNext(unicastProcessor);
                                if (h != Long.MAX_VALUE) {
                                    mo16536a(1L);
                                }
                            } else {
                                this.f57262k = null;
                                this.f58928o.clear();
                                this.f57261j.cancel();
                                cVar.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                                m16835a();
                                return;
                            }
                        }
                    } else {
                        unicastProcessor.onNext(NotificationLite.getValue(poll));
                        long j = this.f57259h + 1;
                        if (j >= this.f57257f) {
                            this.f57260i++;
                            this.f57259h = 0L;
                            unicastProcessor.onComplete();
                            long h2 = mo16530h();
                            if (h2 != 0) {
                                UnicastProcessor<T> m = UnicastProcessor.m15819m(this.f57255d);
                                this.f57262k = m;
                                this.f58927n.onNext(m);
                                if (h2 != Long.MAX_VALUE) {
                                    mo16536a(1L);
                                }
                                if (this.f57256e) {
                                    this.f57264m.get().dispose();
                                    AbstractC17743ah.AbstractC17746c cVar2 = this.f57258g;
                                    RunnableC18056a aVar2 = new RunnableC18056a(this.f57260i, this);
                                    long j2 = this.f57252a;
                                    this.f57264m.replace(cVar2.mo16638a(aVar2, j2, j2, this.f57253b));
                                }
                                unicastProcessor = m;
                            } else {
                                this.f57262k = null;
                                this.f57261j.cancel();
                                this.f58927n.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                                m16835a();
                                return;
                            }
                        } else {
                            this.f57259h = j;
                        }
                    }
                }
            }
            this.f57261j.cancel();
            oVar.clear();
            m16835a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.flowable.bl$a$a */
        /* loaded from: classes.dex */
        public static final class RunnableC18056a implements Runnable {

            /* renamed from: a */
            final long f57265a;

            /* renamed from: b */
            final C18055a<?> f57266b;

            RunnableC18056a(long j, C18055a<?> aVar) {
                this.f57265a = j;
                this.f57266b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C18055a<?> aVar = this.f57266b;
                if (!((C18055a) aVar).f58929p) {
                    ((C18055a) aVar).f58928o.offer(this);
                } else {
                    aVar.f57263l = true;
                    aVar.m16835a();
                }
                if (aVar.mo16532e()) {
                    aVar.m16833b();
                }
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bl$c */
    /* loaded from: classes.dex */
    static final class RunnableC18058c<T> extends AbstractC18513h<T, Object, AbstractC18536j<T>> implements Runnable, AbstractC20361d {

        /* renamed from: a */
        final long f57276a;

        /* renamed from: b */
        final long f57277b;

        /* renamed from: c */
        final TimeUnit f57278c;

        /* renamed from: d */
        final AbstractC17743ah.AbstractC17746c f57279d;

        /* renamed from: e */
        final int f57280e;

        /* renamed from: f */
        final List<UnicastProcessor<T>> f57281f = new LinkedList();

        /* renamed from: g */
        AbstractC20361d f57282g;

        /* renamed from: h */
        volatile boolean f57283h;

        RunnableC18058c(AbstractC20360c<? super AbstractC18536j<T>> cVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar2, int i) {
            super(cVar, new MpscLinkedQueue());
            this.f57276a = j;
            this.f57277b = j2;
            this.f57278c = timeUnit;
            this.f57279d = cVar2;
            this.f57280e = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57282g, dVar)) {
                this.f57282g = dVar;
                this.f58927n.onSubscribe(this);
                if (!this.f58929p) {
                    long h = mo16530h();
                    if (h != 0) {
                        UnicastProcessor<T> m = UnicastProcessor.m15819m(this.f57280e);
                        this.f57281f.add(m);
                        this.f58927n.onNext(m);
                        if (h != Long.MAX_VALUE) {
                            mo16536a(1L);
                        }
                        this.f57279d.mo16603a(new RunnableC18059a(m), this.f57276a, this.f57278c);
                        AbstractC17743ah.AbstractC17746c cVar = this.f57279d;
                        long j = this.f57277b;
                        cVar.mo16638a(this, j, j, this.f57278c);
                        dVar.request(Long.MAX_VALUE);
                        return;
                    }
                    dVar.cancel();
                    this.f58927n.onError(new MissingBackpressureException("Could not emit the first window due to lack of requests"));
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (m16590f()) {
                for (UnicastProcessor<T> unicastProcessor : this.f57281f) {
                    unicastProcessor.onNext(t);
                }
                if (mo16537a(-1) == 0) {
                    return;
                }
            } else {
                this.f58928o.offer(t);
                if (!mo16532e()) {
                    return;
                }
            }
            m16827b();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f58931r = th;
            this.f58930q = true;
            if (mo16532e()) {
                m16827b();
            }
            this.f58927n.onError(th);
            m16829a();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f58930q = true;
            if (mo16532e()) {
                m16827b();
            }
            this.f58927n.onComplete();
            m16829a();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            m16592b(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58929p = true;
        }

        /* renamed from: a */
        public void m16829a() {
            this.f57279d.dispose();
        }

        /* renamed from: a */
        void m16828a(UnicastProcessor<T> unicastProcessor) {
            this.f58928o.offer(new C18060b(unicastProcessor, false));
            if (mo16532e()) {
                m16827b();
            }
        }

        /* renamed from: b */
        void m16827b() {
            AbstractC17831o oVar = this.f58928o;
            AbstractC20360c<? super V> cVar = this.f58927n;
            List<UnicastProcessor<T>> list = this.f57281f;
            int i = 1;
            while (!this.f57283h) {
                boolean z = this.f58930q;
                T t = (T) oVar.poll();
                boolean z2 = t == null;
                boolean z3 = t instanceof C18060b;
                if (z && (z2 || z3)) {
                    oVar.clear();
                    Throwable th = this.f58931r;
                    if (th != null) {
                        for (UnicastProcessor<T> unicastProcessor : list) {
                            unicastProcessor.onError(th);
                        }
                    } else {
                        for (UnicastProcessor<T> unicastProcessor2 : list) {
                            unicastProcessor2.onComplete();
                        }
                    }
                    list.clear();
                    m16829a();
                    return;
                } else if (z2) {
                    i = mo16537a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (z3) {
                    C18060b bVar = (C18060b) t;
                    if (!bVar.f57287b) {
                        list.remove(bVar.f57286a);
                        bVar.f57286a.onComplete();
                        if (list.isEmpty() && this.f58929p) {
                            this.f57283h = true;
                        }
                    } else if (!this.f58929p) {
                        long h = mo16530h();
                        if (h != 0) {
                            UnicastProcessor<T> m = UnicastProcessor.m15819m(this.f57280e);
                            list.add(m);
                            cVar.onNext(m);
                            if (h != Long.MAX_VALUE) {
                                mo16536a(1L);
                            }
                            this.f57279d.mo16603a(new RunnableC18059a(m), this.f57276a, this.f57278c);
                        } else {
                            cVar.onError(new MissingBackpressureException("Can't emit window due to lack of requests"));
                        }
                    }
                } else {
                    for (UnicastProcessor<T> unicastProcessor3 : list) {
                        unicastProcessor3.onNext(t);
                    }
                }
            }
            this.f57282g.cancel();
            m16829a();
            oVar.clear();
            list.clear();
        }

        @Override // java.lang.Runnable
        public void run() {
            C18060b bVar = new C18060b(UnicastProcessor.m15819m(this.f57280e), true);
            if (!this.f58929p) {
                this.f58928o.offer(bVar);
            }
            if (mo16532e()) {
                m16827b();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.flowable.bl$c$b */
        /* loaded from: classes.dex */
        public static final class C18060b<T> {

            /* renamed from: a */
            final UnicastProcessor<T> f57286a;

            /* renamed from: b */
            final boolean f57287b;

            C18060b(UnicastProcessor<T> unicastProcessor, boolean z) {
                this.f57286a = unicastProcessor;
                this.f57287b = z;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.flowable.bl$c$a */
        /* loaded from: classes.dex */
        public final class RunnableC18059a implements Runnable {

            /* renamed from: b */
            private final UnicastProcessor<T> f57285b;

            RunnableC18059a(UnicastProcessor<T> unicastProcessor) {
                this.f57285b = unicastProcessor;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC18058c.this.m16828a(this.f57285b);
            }
        }
    }
}
