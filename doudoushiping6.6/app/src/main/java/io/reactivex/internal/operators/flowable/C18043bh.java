package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bh */
/* loaded from: classes3.dex */
public final class C18043bh<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17784r<? super T> f57211c;

    public C18043bh(AbstractC18536j<T> jVar, AbstractC17784r<? super T> rVar) {
        super(jVar);
        this.f57211c = rVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18044a(cVar, this.f57211c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bh$a */
    /* loaded from: classes.dex */
    static final class C18044a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57212a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f57213b;

        /* renamed from: c */
        AbstractC20361d f57214c;

        /* renamed from: d */
        boolean f57215d;

        C18044a(AbstractC20360c<? super T> cVar, AbstractC17784r<? super T> rVar) {
            this.f57212a = cVar;
            this.f57213b = rVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57214c, dVar)) {
                this.f57214c = dVar;
                this.f57212a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57215d) {
                try {
                    if (!this.f57213b.test(t)) {
                        this.f57215d = true;
                        this.f57214c.cancel();
                        this.f57212a.onComplete();
                        return;
                    }
                    this.f57212a.onNext(t);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57214c.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57215d) {
                C17793a.m17090a(th);
                return;
            }
            this.f57215d = true;
            this.f57212a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57215d) {
                this.f57215d = true;
                this.f57212a.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57214c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57214c.cancel();
        }
    }
}
