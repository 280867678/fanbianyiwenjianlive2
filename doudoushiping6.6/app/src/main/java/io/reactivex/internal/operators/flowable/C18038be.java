package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.be */
/* loaded from: classes3.dex */
public final class C18038be<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC20359b<? extends T> f57199c;

    public C18038be(AbstractC18536j<T> jVar, AbstractC20359b<? extends T> bVar) {
        super(jVar);
        this.f57199c = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        C18039a aVar = new C18039a(cVar, this.f57199c);
        cVar.onSubscribe(aVar.f57202c);
        this.f57088b.m16385a((AbstractC18541o) aVar);
    }

    /* renamed from: io.reactivex.internal.operators.flowable.be$a */
    /* loaded from: classes.dex */
    static final class C18039a<T> implements AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57200a;

        /* renamed from: b */
        final AbstractC20359b<? extends T> f57201b;

        /* renamed from: d */
        boolean f57203d = true;

        /* renamed from: c */
        final SubscriptionArbiter f57202c = new SubscriptionArbiter();

        C18039a(AbstractC20360c<? super T> cVar, AbstractC20359b<? extends T> bVar) {
            this.f57200a = cVar;
            this.f57201b = bVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f57202c.setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.f57203d) {
                this.f57203d = false;
            }
            this.f57200a.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57200a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.f57203d) {
                this.f57203d = false;
                this.f57201b.subscribe(this);
                return;
            }
            this.f57200a.onComplete();
        }
    }
}
