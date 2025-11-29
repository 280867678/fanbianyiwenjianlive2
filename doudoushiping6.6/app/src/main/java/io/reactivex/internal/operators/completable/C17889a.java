package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.reactivex.internal.operators.completable.a */
/* loaded from: classes.dex */
public final class C17889a extends AbstractC17725a {

    /* renamed from: a */
    private final AbstractC17814g[] f56614a;

    /* renamed from: b */
    private final Iterable<? extends AbstractC17814g> f56615b;

    public C17889a(AbstractC17814g[] gVarArr, Iterable<? extends AbstractC17814g> iterable) {
        this.f56614a = gVarArr;
        this.f56615b = iterable;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        int i;
        AbstractC17814g[] gVarArr = this.f56614a;
        if (gVarArr == null) {
            gVarArr = new AbstractC17814g[8];
            try {
                i = 0;
                for (AbstractC17814g gVar : this.f56615b) {
                    if (gVar == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), dVar);
                        return;
                    }
                    if (i == gVarArr.length) {
                        AbstractC17814g[] gVarArr2 = new AbstractC17814g[(i >> 2) + i];
                        System.arraycopy(gVarArr, 0, gVarArr2, 0, i);
                        gVarArr = gVarArr2;
                    }
                    i++;
                    gVarArr[i] = gVar;
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptyDisposable.error(th, dVar);
                return;
            }
        } else {
            i = gVarArr.length;
        }
        C17788a aVar = new C17788a();
        dVar.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        C17890a aVar2 = new C17890a(atomicBoolean, aVar, dVar);
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC17814g gVar2 = gVarArr[i2];
            if (!aVar.isDisposed()) {
                if (gVar2 == null) {
                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        aVar.dispose();
                        dVar.onError(nullPointerException);
                        return;
                    }
                    C17793a.m17090a(nullPointerException);
                    return;
                }
                gVar2.mo16999a(aVar2);
            } else {
                return;
            }
        }
        if (i == 0) {
            dVar.onComplete();
        }
    }

    /* renamed from: io.reactivex.internal.operators.completable.a$a */
    /* loaded from: classes.dex */
    static final class C17890a implements AbstractC17785d {

        /* renamed from: a */
        private final AtomicBoolean f56616a;

        /* renamed from: b */
        private final C17788a f56617b;

        /* renamed from: c */
        private final AbstractC17785d f56618c;

        C17890a(AtomicBoolean atomicBoolean, C17788a aVar, AbstractC17785d dVar) {
            this.f56616a = atomicBoolean;
            this.f56617b = aVar;
            this.f56618c = dVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (this.f56616a.compareAndSet(false, true)) {
                this.f56617b.dispose();
                this.f56618c.onComplete();
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            if (this.f56616a.compareAndSet(false, true)) {
                this.f56617b.dispose();
                this.f56618c.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56617b.mo16997a(bVar);
        }
    }
}
