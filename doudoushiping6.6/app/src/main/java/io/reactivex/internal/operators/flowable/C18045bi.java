package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p471f.C17813d;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bi */
/* loaded from: classes3.dex */
public final class C18045bi<T> extends AbstractC17985a<T, C17813d<T>> {

    /* renamed from: c */
    final AbstractC17743ah f57216c;

    /* renamed from: d */
    final TimeUnit f57217d;

    public C18045bi(AbstractC18536j<T> jVar, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        super(jVar);
        this.f57216c = ahVar;
        this.f57217d = timeUnit;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super C17813d<T>> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18046a(cVar, this.f57217d, this.f57216c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bi$a */
    /* loaded from: classes.dex */
    static final class C18046a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super C17813d<T>> f57218a;

        /* renamed from: b */
        final TimeUnit f57219b;

        /* renamed from: c */
        final AbstractC17743ah f57220c;

        /* renamed from: d */
        AbstractC20361d f57221d;

        /* renamed from: e */
        long f57222e;

        C18046a(AbstractC20360c<? super C17813d<T>> cVar, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f57218a = cVar;
            this.f57220c = ahVar;
            this.f57219b = timeUnit;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57221d, dVar)) {
                this.f57222e = this.f57220c.mo17008a(this.f57219b);
                this.f57221d = dVar;
                this.f57218a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            long a = this.f57220c.mo17008a(this.f57219b);
            long j = this.f57222e;
            this.f57222e = a;
            this.f57218a.onNext(new C17813d(t, a - j, this.f57219b));
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57218a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57218a.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57221d.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57221d.cancel();
        }
    }
}
