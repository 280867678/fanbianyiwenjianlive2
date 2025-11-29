package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: io.reactivex.internal.operators.completable.e */
/* loaded from: classes.dex */
public final class C17898e extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56634a;

    /* renamed from: b */
    final AbstractC17773g<? super Throwable> f56635b;

    public C17898e(AbstractC17814g gVar, AbstractC17773g<? super Throwable> gVar2) {
        this.f56634a = gVar;
        this.f56635b = gVar2;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56634a.mo16999a(new C17899a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.e$a */
    /* loaded from: classes.dex */
    final class C17899a implements AbstractC17785d {

        /* renamed from: b */
        private final AbstractC17785d f56637b;

        C17899a(AbstractC17785d dVar) {
            this.f56637b = dVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            try {
                C17898e.this.f56635b.accept(null);
                this.f56637b.onComplete();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f56637b.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            try {
                C17898e.this.f56635b.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f56637b.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56637b.onSubscribe(bVar);
        }
    }
}
