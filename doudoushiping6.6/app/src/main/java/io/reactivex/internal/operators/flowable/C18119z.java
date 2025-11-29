package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.z */
/* loaded from: classes3.dex */
public final class C18119z<T> extends AbstractC18571q<T> implements AbstractC17818b<T> {

    /* renamed from: a */
    final AbstractC18536j<T> f57465a;

    /* renamed from: b */
    final long f57466b;

    public C18119z(AbstractC18536j<T> jVar, long j) {
        this.f57465a = jVar;
        this.f57466b = j;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57465a.m16385a((AbstractC18541o) new C18120a(tVar, this.f57466b));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<T> mo16805M_() {
        return C17793a.m17098a(new FlowableElementAt(this.f57465a, this.f57466b, null, false));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.z$a */
    /* loaded from: classes.dex */
    static final class C18120a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57467a;

        /* renamed from: b */
        final long f57468b;

        /* renamed from: c */
        AbstractC20361d f57469c;

        /* renamed from: d */
        long f57470d;

        /* renamed from: e */
        boolean f57471e;

        C18120a(AbstractC18584t<? super T> tVar, long j) {
            this.f57467a = tVar;
            this.f57468b = j;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57469c, dVar)) {
                this.f57469c = dVar;
                this.f57467a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57471e) {
                long j = this.f57470d;
                if (j == this.f57468b) {
                    this.f57471e = true;
                    this.f57469c.cancel();
                    this.f57469c = SubscriptionHelper.CANCELLED;
                    this.f57467a.onSuccess(t);
                    return;
                }
                this.f57470d = j + 1;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57471e) {
                C17793a.m17090a(th);
                return;
            }
            this.f57471e = true;
            this.f57469c = SubscriptionHelper.CANCELLED;
            this.f57467a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57469c = SubscriptionHelper.CANCELLED;
            if (!this.f57471e) {
                this.f57471e = true;
                this.f57467a.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57469c.cancel();
            this.f57469c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57469c == SubscriptionHelper.CANCELLED;
        }
    }
}
