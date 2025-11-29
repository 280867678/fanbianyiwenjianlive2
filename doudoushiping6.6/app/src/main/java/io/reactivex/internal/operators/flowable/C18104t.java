package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.t */
/* loaded from: classes3.dex */
public final class C18104t<T> extends AbstractC17985a<T, T> {
    public C18104t(AbstractC18536j<T> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18105a(cVar));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.t$a */
    /* loaded from: classes.dex */
    static final class C18105a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        AbstractC20360c<? super T> f57426a;

        /* renamed from: b */
        AbstractC20361d f57427b;

        C18105a(AbstractC20360c<? super T> cVar) {
            this.f57426a = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57427b.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            AbstractC20361d dVar = this.f57427b;
            this.f57427b = EmptyComponent.INSTANCE;
            this.f57426a = EmptyComponent.asSubscriber();
            dVar.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57427b, dVar)) {
                this.f57427b = dVar;
                this.f57426a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57426a.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            AbstractC20360c<? super T> cVar = this.f57426a;
            this.f57427b = EmptyComponent.INSTANCE;
            this.f57426a = EmptyComponent.asSubscriber();
            cVar.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            AbstractC20360c<? super T> cVar = this.f57426a;
            this.f57427b = EmptyComponent.INSTANCE;
            this.f57426a = EmptyComponent.asSubscriber();
            cVar.onComplete();
        }
    }
}
