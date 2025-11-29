package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.f */
/* loaded from: classes3.dex */
public final class C18071f<T> extends AbstractC17748ai<Boolean> implements AbstractC17818b<Boolean> {

    /* renamed from: a */
    final AbstractC18536j<T> f57316a;

    /* renamed from: b */
    final AbstractC17784r<? super T> f57317b;

    public C18071f(AbstractC18536j<T> jVar, AbstractC17784r<? super T> rVar) {
        this.f57316a = jVar;
        this.f57317b = rVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        this.f57316a.m16385a((AbstractC18541o) new C18072a(alVar, this.f57317b));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<Boolean> mo16805M_() {
        return C17793a.m17098a(new FlowableAny(this.f57316a, this.f57317b));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.f$a */
    /* loaded from: classes.dex */
    static final class C18072a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super Boolean> f57318a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f57319b;

        /* renamed from: c */
        AbstractC20361d f57320c;

        /* renamed from: d */
        boolean f57321d;

        C18072a(AbstractC17751al<? super Boolean> alVar, AbstractC17784r<? super T> rVar) {
            this.f57318a = alVar;
            this.f57319b = rVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57320c, dVar)) {
                this.f57320c = dVar;
                this.f57318a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57321d) {
                try {
                    if (this.f57319b.test(t)) {
                        this.f57321d = true;
                        this.f57320c.cancel();
                        this.f57320c = SubscriptionHelper.CANCELLED;
                        this.f57318a.onSuccess(true);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57320c.cancel();
                    this.f57320c = SubscriptionHelper.CANCELLED;
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57321d) {
                C17793a.m17090a(th);
                return;
            }
            this.f57321d = true;
            this.f57320c = SubscriptionHelper.CANCELLED;
            this.f57318a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57321d) {
                this.f57321d = true;
                this.f57320c = SubscriptionHelper.CANCELLED;
                this.f57318a.onSuccess(false);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57320c.cancel();
            this.f57320c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57320c == SubscriptionHelper.CANCELLED;
        }
    }
}
