package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;

/* renamed from: io.reactivex.internal.operators.completable.n */
/* loaded from: classes.dex */
public final class C17910n<T> extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17761ao<T> f56649a;

    public C17910n(AbstractC17761ao<T> aoVar) {
        this.f56649a = aoVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56649a.mo17163a(new C17911a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.n$a */
    /* loaded from: classes.dex */
    static final class C17911a<T> implements AbstractC17751al<T> {

        /* renamed from: a */
        final AbstractC17785d f56650a;

        C17911a(AbstractC17785d dVar) {
            this.f56650a = dVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f56650a.onError(th);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56650a.onSubscribe(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f56650a.onComplete();
        }
    }
}
