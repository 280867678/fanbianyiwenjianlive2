package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.completable.l */
/* loaded from: classes.dex */
public final class C17907l<T> extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC20359b<T> f56645a;

    public C17907l(AbstractC20359b<T> bVar) {
        this.f56645a = bVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56645a.subscribe(new C17908a(dVar));
    }

    /* renamed from: io.reactivex.internal.operators.completable.l$a */
    /* loaded from: classes.dex */
    static final class C17908a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17785d f56646a;

        /* renamed from: b */
        AbstractC20361d f56647b;

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
        }

        C17908a(AbstractC17785d dVar) {
            this.f56646a = dVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56647b, dVar)) {
                this.f56647b = dVar;
                this.f56646a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f56646a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f56646a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56647b.cancel();
            this.f56647b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56647b == SubscriptionHelper.CANCELLED;
        }
    }
}
