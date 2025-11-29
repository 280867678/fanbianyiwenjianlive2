package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.al */
/* loaded from: classes3.dex */
public final class C18003al<T> extends AbstractC17725a implements AbstractC17818b<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f57120a;

    public C18003al(AbstractC18536j<T> jVar) {
        this.f57120a = jVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f57120a.m16385a((AbstractC18541o) new C18004a(dVar));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<T> mo16805M_() {
        return C17793a.m17098a(new C18001ak(this.f57120a));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.al$a */
    /* loaded from: classes.dex */
    static final class C18004a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17785d f57121a;

        /* renamed from: b */
        AbstractC20361d f57122b;

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
        }

        C18004a(AbstractC17785d dVar) {
            this.f57121a = dVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57122b, dVar)) {
                this.f57122b = dVar;
                this.f57121a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57122b = SubscriptionHelper.CANCELLED;
            this.f57121a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57122b = SubscriptionHelper.CANCELLED;
            this.f57121a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57122b.cancel();
            this.f57122b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57122b == SubscriptionHelper.CANCELLED;
        }
    }
}
