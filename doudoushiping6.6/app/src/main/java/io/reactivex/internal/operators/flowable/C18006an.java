package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.an */
/* loaded from: classes3.dex */
public final class C18006an<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final AbstractC20359b<T> f57124a;

    public C18006an(AbstractC20359b<T> bVar) {
        this.f57124a = bVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57124a.subscribe(new C18007a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.an$a */
    /* loaded from: classes.dex */
    static final class C18007a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57125a;

        /* renamed from: b */
        AbstractC20361d f57126b;

        /* renamed from: c */
        T f57127c;

        C18007a(AbstractC18584t<? super T> tVar) {
            this.f57125a = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57126b.cancel();
            this.f57126b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57126b == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57126b, dVar)) {
                this.f57126b = dVar;
                this.f57125a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57127c = t;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57126b = SubscriptionHelper.CANCELLED;
            this.f57127c = null;
            this.f57125a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57126b = SubscriptionHelper.CANCELLED;
            T t = this.f57127c;
            if (t != null) {
                this.f57127c = null;
                this.f57125a.onSuccess(t);
                return;
            }
            this.f57125a.onComplete();
        }
    }
}
