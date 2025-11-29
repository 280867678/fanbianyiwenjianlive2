package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.aj */
/* loaded from: classes3.dex */
public final class C17999aj<T> extends AbstractC17985a<T, T> {
    public C17999aj(AbstractC18536j<T> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18000a(cVar));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.aj$a */
    /* loaded from: classes.dex */
    static final class C18000a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57116a;

        /* renamed from: b */
        AbstractC20361d f57117b;

        C18000a(AbstractC20360c<? super T> cVar) {
            this.f57116a = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57117b.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57117b.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57117b, dVar)) {
                this.f57117b = dVar;
                this.f57116a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57116a.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57116a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57116a.onComplete();
        }
    }
}
