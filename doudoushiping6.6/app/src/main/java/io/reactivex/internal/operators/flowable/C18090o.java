package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.o */
/* loaded from: classes3.dex */
public final class C18090o<T> extends AbstractC17748ai<Long> implements AbstractC17818b<Long> {

    /* renamed from: a */
    final AbstractC18536j<T> f57394a;

    public C18090o(AbstractC18536j<T> jVar) {
        this.f57394a = jVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Long> alVar) {
        this.f57394a.m16385a((AbstractC18541o) new C18091a(alVar));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<Long> mo16805M_() {
        return C17793a.m17098a(new FlowableCount(this.f57394a));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.o$a */
    /* loaded from: classes.dex */
    static final class C18091a implements AbstractC17789b, AbstractC18541o<Object> {

        /* renamed from: a */
        final AbstractC17751al<? super Long> f57395a;

        /* renamed from: b */
        AbstractC20361d f57396b;

        /* renamed from: c */
        long f57397c;

        C18091a(AbstractC17751al<? super Long> alVar) {
            this.f57395a = alVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57396b, dVar)) {
                this.f57396b = dVar;
                this.f57395a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            this.f57397c++;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57396b = SubscriptionHelper.CANCELLED;
            this.f57395a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57396b = SubscriptionHelper.CANCELLED;
            this.f57395a.onSuccess(Long.valueOf(this.f57397c));
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57396b.cancel();
            this.f57396b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57396b == SubscriptionHelper.CANCELLED;
        }
    }
}
