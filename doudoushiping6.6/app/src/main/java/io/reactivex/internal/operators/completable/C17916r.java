package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.reactivex.internal.operators.completable.r */
/* loaded from: classes.dex */
public final class C17916r extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g[] f56657a;

    public C17916r(AbstractC17814g[] gVarArr) {
        this.f56657a = gVarArr;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        AbstractC17814g[] gVarArr;
        C17788a aVar = new C17788a();
        AtomicInteger atomicInteger = new AtomicInteger(this.f56657a.length + 1);
        AtomicThrowable atomicThrowable = new AtomicThrowable();
        dVar.onSubscribe(aVar);
        for (AbstractC17814g gVar : this.f56657a) {
            if (!aVar.isDisposed()) {
                if (gVar == null) {
                    atomicThrowable.addThrowable(new NullPointerException("A completable source is null"));
                    atomicInteger.decrementAndGet();
                } else {
                    gVar.mo16999a(new C17917a(dVar, aVar, atomicThrowable, atomicInteger));
                }
            } else {
                return;
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable terminate = atomicThrowable.terminate();
            if (terminate == null) {
                dVar.onComplete();
            } else {
                dVar.onError(terminate);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.completable.r$a */
    /* loaded from: classes.dex */
    static final class C17917a implements AbstractC17785d {

        /* renamed from: a */
        final AbstractC17785d f56658a;

        /* renamed from: b */
        final C17788a f56659b;

        /* renamed from: c */
        final AtomicThrowable f56660c;

        /* renamed from: d */
        final AtomicInteger f56661d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C17917a(AbstractC17785d dVar, C17788a aVar, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
            this.f56658a = dVar;
            this.f56659b = aVar;
            this.f56660c = atomicThrowable;
            this.f56661d = atomicInteger;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56659b.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            if (this.f56660c.addThrowable(th)) {
                m16912a();
            } else {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            m16912a();
        }

        /* renamed from: a */
        void m16912a() {
            if (this.f56661d.decrementAndGet() == 0) {
                Throwable terminate = this.f56660c.terminate();
                if (terminate == null) {
                    this.f56658a.onComplete();
                } else {
                    this.f56658a.onError(terminate);
                }
            }
        }
    }
}
