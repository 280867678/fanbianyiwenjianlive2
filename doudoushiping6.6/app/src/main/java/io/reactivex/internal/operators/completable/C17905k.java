package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;

/* renamed from: io.reactivex.internal.operators.completable.k */
/* loaded from: classes.dex */
public final class C17905k<T> extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17740ae<T> f56643a;

    public C17905k(AbstractC17740ae<T> aeVar) {
        this.f56643a = aeVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56643a.subscribe(new C17906a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.k$a */
    /* loaded from: classes.dex */
    static final class C17906a<T> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final AbstractC17785d f56644a;

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
        }

        C17906a(AbstractC17785d dVar) {
            this.f56644a = dVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56644a.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f56644a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f56644a.onComplete();
        }
    }
}
