package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: io.reactivex.internal.operators.completable.u */
/* loaded from: classes.dex */
public final class C17920u extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56664a;

    /* renamed from: b */
    final AbstractC17784r<? super Throwable> f56665b;

    public C17920u(AbstractC17814g gVar, AbstractC17784r<? super Throwable> rVar) {
        this.f56664a = gVar;
        this.f56665b = rVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56664a.mo16999a(new C17921a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.u$a */
    /* loaded from: classes.dex */
    final class C17921a implements AbstractC17785d {

        /* renamed from: b */
        private final AbstractC17785d f56667b;

        C17921a(AbstractC17785d dVar) {
            this.f56667b = dVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.f56667b.onComplete();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            try {
                if (C17920u.this.f56665b.test(th)) {
                    this.f56667b.onComplete();
                } else {
                    this.f56667b.onError(th);
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f56667b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56667b.onSubscribe(bVar);
        }
    }
}
