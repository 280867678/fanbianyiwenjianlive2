package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.reactivex.internal.operators.completable.x */
/* loaded from: classes.dex */
public final class C17927x extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56684a;

    /* renamed from: b */
    final long f56685b;

    /* renamed from: c */
    final TimeUnit f56686c;

    /* renamed from: d */
    final AbstractC17743ah f56687d;

    /* renamed from: e */
    final AbstractC17814g f56688e;

    public C17927x(AbstractC17814g gVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17814g gVar2) {
        this.f56684a = gVar;
        this.f56685b = j;
        this.f56686c = timeUnit;
        this.f56687d = ahVar;
        this.f56688e = gVar2;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        C17788a aVar = new C17788a();
        dVar.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        aVar.mo16997a(this.f56687d.mo16609a(new RunnableC17928a(atomicBoolean, aVar, dVar), this.f56685b, this.f56686c));
        this.f56684a.mo16999a(new C17930b(aVar, atomicBoolean, dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.x$b */
    /* loaded from: classes.dex */
    static final class C17930b implements AbstractC17785d {

        /* renamed from: a */
        private final C17788a f56694a;

        /* renamed from: b */
        private final AtomicBoolean f56695b;

        /* renamed from: c */
        private final AbstractC17785d f56696c;

        C17930b(C17788a aVar, AtomicBoolean atomicBoolean, AbstractC17785d dVar) {
            this.f56694a = aVar;
            this.f56695b = atomicBoolean;
            this.f56696c = dVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56694a.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            if (this.f56695b.compareAndSet(false, true)) {
                this.f56694a.dispose();
                this.f56696c.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (this.f56695b.compareAndSet(false, true)) {
                this.f56694a.dispose();
                this.f56696c.onComplete();
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.completable.x$a */
    /* loaded from: classes.dex */
    final class RunnableC17928a implements Runnable {

        /* renamed from: a */
        final C17788a f56689a;

        /* renamed from: b */
        final AbstractC17785d f56690b;

        /* renamed from: d */
        private final AtomicBoolean f56692d;

        RunnableC17928a(AtomicBoolean atomicBoolean, C17788a aVar, AbstractC17785d dVar) {
            this.f56692d = atomicBoolean;
            this.f56689a = aVar;
            this.f56690b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f56692d.compareAndSet(false, true)) {
                this.f56689a.m17132a();
                if (C17927x.this.f56688e == null) {
                    this.f56690b.onError(new TimeoutException());
                } else {
                    C17927x.this.f56688e.mo16999a(new C17929a());
                }
            }
        }

        /* renamed from: io.reactivex.internal.operators.completable.x$a$a */
        /* loaded from: classes.dex */
        final class C17929a implements AbstractC17785d {
            C17929a() {
            }

            @Override // io.reactivex.AbstractC17785d
            public void onSubscribe(AbstractC17789b bVar) {
                RunnableC17928a.this.f56689a.mo16997a(bVar);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onError(Throwable th) {
                RunnableC17928a.this.f56689a.dispose();
                RunnableC17928a.this.f56690b.onError(th);
            }

            @Override // io.reactivex.AbstractC17785d
            public void onComplete() {
                RunnableC17928a.this.f56689a.dispose();
                RunnableC17928a.this.f56690b.onComplete();
            }
        }
    }
}
