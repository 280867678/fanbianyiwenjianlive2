package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.observable.an */
/* loaded from: classes3.dex */
public final class C18260an<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC20359b<? extends T> f58114a;

    public C18260an(AbstractC20359b<? extends T> bVar) {
        this.f58114a = bVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58114a.subscribe(new C18261a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.an$a */
    /* loaded from: classes.dex */
    static final class C18261a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58115a;

        /* renamed from: b */
        AbstractC20361d f58116b;

        C18261a(AbstractC17742ag<? super T> agVar) {
            this.f58115a = agVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f58115a.onComplete();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f58115a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f58115a.onNext(t);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58116b, dVar)) {
                this.f58116b = dVar;
                this.f58115a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58116b.cancel();
            this.f58116b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58116b == SubscriptionHelper.CANCELLED;
        }
    }
}
