package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17784r;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bd */
/* loaded from: classes3.dex */
public final class C18036bd<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17784r<? super T> f57194c;

    public C18036bd(AbstractC18536j<T> jVar, AbstractC17784r<? super T> rVar) {
        super(jVar);
        this.f57194c = rVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18037a(cVar, this.f57194c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bd$a */
    /* loaded from: classes.dex */
    static final class C18037a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57195a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f57196b;

        /* renamed from: c */
        AbstractC20361d f57197c;

        /* renamed from: d */
        boolean f57198d;

        C18037a(AbstractC20360c<? super T> cVar, AbstractC17784r<? super T> rVar) {
            this.f57195a = cVar;
            this.f57196b = rVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57197c, dVar)) {
                this.f57197c = dVar;
                this.f57195a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.f57198d) {
                this.f57195a.onNext(t);
                return;
            }
            try {
                if (this.f57196b.test(t)) {
                    this.f57197c.request(1L);
                    return;
                }
                this.f57198d = true;
                this.f57195a.onNext(t);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57197c.cancel();
                this.f57195a.onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57195a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57195a.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57197c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57197c.cancel();
        }
    }
}
