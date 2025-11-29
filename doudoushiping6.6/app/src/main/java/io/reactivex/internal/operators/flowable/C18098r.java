package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.r */
/* loaded from: classes3.dex */
public final class C18098r<T, U> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC20359b<? extends T> f57414b;

    /* renamed from: c */
    final AbstractC20359b<U> f57415c;

    public C18098r(AbstractC20359b<? extends T> bVar, AbstractC20359b<U> bVar2) {
        this.f57414b = bVar;
        this.f57415c = bVar2;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter();
        cVar.onSubscribe(subscriptionArbiter);
        this.f57415c.subscribe(new C18099a(subscriptionArbiter, cVar));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.r$a */
    /* loaded from: classes.dex */
    final class C18099a implements AbstractC18541o<U> {

        /* renamed from: a */
        final SubscriptionArbiter f57416a;

        /* renamed from: b */
        final AbstractC20360c<? super T> f57417b;

        /* renamed from: c */
        boolean f57418c;

        C18099a(SubscriptionArbiter subscriptionArbiter, AbstractC20360c<? super T> cVar) {
            this.f57416a = subscriptionArbiter;
            this.f57417b = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f57416a.setSubscription(new C18100a(dVar));
            dVar.request(Long.MAX_VALUE);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(U u) {
            onComplete();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57418c) {
                C17793a.m17090a(th);
                return;
            }
            this.f57418c = true;
            this.f57417b.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57418c) {
                this.f57418c = true;
                C18098r.this.f57414b.subscribe(new C18101b());
            }
        }

        /* renamed from: io.reactivex.internal.operators.flowable.r$a$a */
        /* loaded from: classes.dex */
        final class C18100a implements AbstractC20361d {

            /* renamed from: b */
            private final AbstractC20361d f57421b;

            @Override // org.p551b.AbstractC20361d
            public void request(long j) {
            }

            C18100a(AbstractC20361d dVar) {
                this.f57421b = dVar;
            }

            @Override // org.p551b.AbstractC20361d
            public void cancel() {
                this.f57421b.cancel();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.flowable.r$a$b */
        /* loaded from: classes.dex */
        public final class C18101b implements AbstractC18541o<T> {
            C18101b() {
            }

            @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
            public void onSubscribe(AbstractC20361d dVar) {
                C18099a.this.f57416a.setSubscription(dVar);
            }

            @Override // org.p551b.AbstractC20360c
            public void onNext(T t) {
                C18099a.this.f57417b.onNext(t);
            }

            @Override // org.p551b.AbstractC20360c
            public void onError(Throwable th) {
                C18099a.this.f57417b.onError(th);
            }

            @Override // org.p551b.AbstractC20360c
            public void onComplete() {
                C18099a.this.f57417b.onComplete();
            }
        }
    }
}
