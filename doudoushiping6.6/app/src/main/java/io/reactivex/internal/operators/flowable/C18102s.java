package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.C18589y;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.s */
/* loaded from: classes3.dex */
public final class C18102s<T> extends AbstractC17985a<C18589y<T>, T> {
    public C18102s(AbstractC18536j<C18589y<T>> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18103a(cVar));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.s$a */
    /* loaded from: classes.dex */
    static final class C18103a<T> implements AbstractC18541o<C18589y<T>>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57423a;

        /* renamed from: b */
        boolean f57424b;

        /* renamed from: c */
        AbstractC20361d f57425c;

        C18103a(AbstractC20360c<? super T> cVar) {
            this.f57423a = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57425c, dVar)) {
                this.f57425c = dVar;
                this.f57423a.onSubscribe(this);
            }
        }

        /* renamed from: a */
        public void onNext(C18589y<T> yVar) {
            if (this.f57424b) {
                if (yVar.m15534b()) {
                    C17793a.m17090a(yVar.m15531e());
                }
            } else if (yVar.m15534b()) {
                this.f57425c.cancel();
                onError(yVar.m15531e());
            } else if (yVar.m15537a()) {
                this.f57425c.cancel();
                onComplete();
            } else {
                this.f57423a.onNext(yVar.m15532d());
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57424b) {
                C17793a.m17090a(th);
                return;
            }
            this.f57424b = true;
            this.f57423a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57424b) {
                this.f57424b = true;
                this.f57423a.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57425c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57425c.cancel();
        }
    }
}
