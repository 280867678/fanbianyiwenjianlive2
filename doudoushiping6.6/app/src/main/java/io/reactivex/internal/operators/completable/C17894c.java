package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

@AbstractC17757d
/* renamed from: io.reactivex.internal.operators.completable.c */
/* loaded from: classes.dex */
public final class C17894c extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56625a;

    public C17894c(AbstractC17814g gVar) {
        this.f56625a = gVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56625a.mo16999a(new C17895a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.c$a */
    /* loaded from: classes.dex */
    static final class C17895a implements AbstractC17785d, AbstractC17789b {

        /* renamed from: a */
        AbstractC17785d f56626a;

        /* renamed from: b */
        AbstractC17789b f56627b;

        C17895a(AbstractC17785d dVar) {
            this.f56626a = dVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56626a = null;
            this.f56627b.dispose();
            this.f56627b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56627b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f56627b, bVar)) {
                this.f56627b = bVar;
                this.f56626a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.f56627b = DisposableHelper.DISPOSED;
            AbstractC17785d dVar = this.f56626a;
            if (dVar != null) {
                this.f56626a = null;
                dVar.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.f56627b = DisposableHelper.DISPOSED;
            AbstractC17785d dVar = this.f56626a;
            if (dVar != null) {
                this.f56626a = null;
                dVar.onComplete();
            }
        }
    }
}
