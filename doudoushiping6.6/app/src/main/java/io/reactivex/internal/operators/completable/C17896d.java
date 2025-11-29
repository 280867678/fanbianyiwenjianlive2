package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.completable.d */
/* loaded from: classes.dex */
public final class C17896d extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56628a;

    /* renamed from: b */
    final AbstractC17743ah f56629b;

    public C17896d(AbstractC17814g gVar, AbstractC17743ah ahVar) {
        this.f56628a = gVar;
        this.f56629b = ahVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56628a.mo16999a(new RunnableC17897a(dVar, this.f56629b));
    }

    /* renamed from: io.reactivex.internal.operators.completable.d$a */
    /* loaded from: classes.dex */
    static final class RunnableC17897a implements AbstractC17785d, AbstractC17789b, Runnable {

        /* renamed from: a */
        final AbstractC17785d f56630a;

        /* renamed from: b */
        final AbstractC17743ah f56631b;

        /* renamed from: c */
        AbstractC17789b f56632c;

        /* renamed from: d */
        volatile boolean f56633d;

        RunnableC17897a(AbstractC17785d dVar, AbstractC17743ah ahVar) {
            this.f56630a = dVar;
            this.f56631b = ahVar;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (!this.f56633d) {
                this.f56630a.onComplete();
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            if (this.f56633d) {
                C17793a.m17090a(th);
            } else {
                this.f56630a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f56632c, bVar)) {
                this.f56632c = bVar;
                this.f56630a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56633d = true;
            this.f56631b.mo16610a(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56633d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f56632c.dispose();
            this.f56632c = DisposableHelper.DISPOSED;
        }
    }
}
