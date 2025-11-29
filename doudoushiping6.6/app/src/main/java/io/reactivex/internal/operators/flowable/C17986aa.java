package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.NoSuchElementException;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.aa */
/* loaded from: classes3.dex */
public final class C17986aa<T> extends AbstractC17748ai<T> implements AbstractC17818b<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f57089a;

    /* renamed from: b */
    final long f57090b;

    /* renamed from: c */
    final T f57091c;

    public C17986aa(AbstractC18536j<T> jVar, long j, T t) {
        this.f57089a = jVar;
        this.f57090b = j;
        this.f57091c = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f57089a.m16385a((AbstractC18541o) new C17987a(alVar, this.f57090b, this.f57091c));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<T> mo16805M_() {
        return C17793a.m17098a(new FlowableElementAt(this.f57089a, this.f57090b, this.f57091c, true));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.aa$a */
    /* loaded from: classes.dex */
    static final class C17987a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super T> f57092a;

        /* renamed from: b */
        final long f57093b;

        /* renamed from: c */
        final T f57094c;

        /* renamed from: d */
        AbstractC20361d f57095d;

        /* renamed from: e */
        long f57096e;

        /* renamed from: f */
        boolean f57097f;

        C17987a(AbstractC17751al<? super T> alVar, long j, T t) {
            this.f57092a = alVar;
            this.f57093b = j;
            this.f57094c = t;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57095d, dVar)) {
                this.f57095d = dVar;
                this.f57092a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57097f) {
                long j = this.f57096e;
                if (j == this.f57093b) {
                    this.f57097f = true;
                    this.f57095d.cancel();
                    this.f57095d = SubscriptionHelper.CANCELLED;
                    this.f57092a.onSuccess(t);
                    return;
                }
                this.f57096e = j + 1;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57097f) {
                C17793a.m17090a(th);
                return;
            }
            this.f57097f = true;
            this.f57095d = SubscriptionHelper.CANCELLED;
            this.f57092a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57095d = SubscriptionHelper.CANCELLED;
            if (!this.f57097f) {
                this.f57097f = true;
                T t = this.f57094c;
                if (t != null) {
                    this.f57092a.onSuccess(t);
                } else {
                    this.f57092a.onError(new NoSuchElementException());
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57095d.cancel();
            this.f57095d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57095d == SubscriptionHelper.CANCELLED;
        }
    }
}
