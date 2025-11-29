package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bg */
/* loaded from: classes3.dex */
public final class C18041bg<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17784r<? super T> f57206c;

    public C18041bg(AbstractC18536j<T> jVar, AbstractC17784r<? super T> rVar) {
        super(jVar);
        this.f57206c = rVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18042a(cVar, this.f57206c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bg$a */
    /* loaded from: classes.dex */
    static final class C18042a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57207a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f57208b;

        /* renamed from: c */
        AbstractC20361d f57209c;

        /* renamed from: d */
        boolean f57210d;

        C18042a(AbstractC20360c<? super T> cVar, AbstractC17784r<? super T> rVar) {
            this.f57207a = cVar;
            this.f57208b = rVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57209c, dVar)) {
                this.f57209c = dVar;
                this.f57207a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57210d) {
                this.f57207a.onNext(t);
                try {
                    if (this.f57208b.test(t)) {
                        this.f57210d = true;
                        this.f57209c.cancel();
                        this.f57207a.onComplete();
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57209c.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.f57210d) {
                this.f57210d = true;
                this.f57207a.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57210d) {
                this.f57210d = true;
                this.f57207a.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57209c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57209c.cancel();
        }
    }
}
