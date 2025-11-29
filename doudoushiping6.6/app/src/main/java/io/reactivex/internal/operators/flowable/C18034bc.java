package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bc */
/* loaded from: classes3.dex */
public final class C18034bc<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f57190c;

    public C18034bc(AbstractC18536j<T> jVar, long j) {
        super(jVar);
        this.f57190c = j;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18035a(cVar, this.f57190c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bc$a */
    /* loaded from: classes.dex */
    static final class C18035a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57191a;

        /* renamed from: b */
        long f57192b;

        /* renamed from: c */
        AbstractC20361d f57193c;

        C18035a(AbstractC20360c<? super T> cVar, long j) {
            this.f57191a = cVar;
            this.f57192b = j;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57193c, dVar)) {
                long j = this.f57192b;
                this.f57193c = dVar;
                this.f57191a.onSubscribe(this);
                dVar.request(j);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            long j = this.f57192b;
            if (j != 0) {
                this.f57192b = j - 1;
            } else {
                this.f57191a.onNext(t);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57191a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57191a.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57193c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57193c.cancel();
        }
    }
}
