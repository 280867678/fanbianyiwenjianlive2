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

/* renamed from: io.reactivex.internal.operators.flowable.e */
/* loaded from: classes3.dex */
public final class C18069e<T> extends AbstractC17748ai<Boolean> implements AbstractC17818b<Boolean> {

    /* renamed from: a */
    final AbstractC18536j<T> f57310a;

    /* renamed from: b */
    final AbstractC17784r<? super T> f57311b;

    public C18069e(AbstractC18536j<T> jVar, AbstractC17784r<? super T> rVar) {
        this.f57310a = jVar;
        this.f57311b = rVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        this.f57310a.m16385a((AbstractC18541o) new C18070a(alVar, this.f57311b));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<Boolean> mo16805M_() {
        return C17793a.m17098a(new FlowableAll(this.f57310a, this.f57311b));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.e$a */
    /* loaded from: classes.dex */
    static final class C18070a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super Boolean> f57312a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f57313b;

        /* renamed from: c */
        AbstractC20361d f57314c;

        /* renamed from: d */
        boolean f57315d;

        C18070a(AbstractC17751al<? super Boolean> alVar, AbstractC17784r<? super T> rVar) {
            this.f57312a = alVar;
            this.f57313b = rVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57314c, dVar)) {
                this.f57314c = dVar;
                this.f57312a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57315d) {
                try {
                    if (!this.f57313b.test(t)) {
                        this.f57315d = true;
                        this.f57314c.cancel();
                        this.f57314c = SubscriptionHelper.CANCELLED;
                        this.f57312a.onSuccess(false);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57314c.cancel();
                    this.f57314c = SubscriptionHelper.CANCELLED;
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57315d) {
                C17793a.m17090a(th);
                return;
            }
            this.f57315d = true;
            this.f57314c = SubscriptionHelper.CANCELLED;
            this.f57312a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57315d) {
                this.f57315d = true;
                this.f57314c = SubscriptionHelper.CANCELLED;
                this.f57312a.onSuccess(true);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57314c.cancel();
            this.f57314c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57314c == SubscriptionHelper.CANCELLED;
        }
    }
}
