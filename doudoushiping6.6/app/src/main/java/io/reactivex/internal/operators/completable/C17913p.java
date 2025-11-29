package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.completable.p */
/* loaded from: classes.dex */
public final class C17913p extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56652a;

    public C17913p(AbstractC17814g gVar) {
        this.f56652a = gVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56652a.mo16999a(new C17914a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.p$a */
    /* loaded from: classes.dex */
    static final class C17914a implements AbstractC17785d, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17785d f56653a;

        /* renamed from: b */
        AbstractC17789b f56654b;

        C17914a(AbstractC17785d dVar) {
            this.f56653a = dVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56654b.dispose();
            this.f56654b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56654b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f56654b, bVar)) {
                this.f56654b = bVar;
                this.f56653a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.f56653a.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.f56653a.onComplete();
        }
    }
}
