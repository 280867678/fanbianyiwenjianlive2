package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17783q;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.y */
/* loaded from: classes3.dex */
public final class C18117y<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    private final AbstractC17773g<? super AbstractC20361d> f57457c;

    /* renamed from: d */
    private final AbstractC17783q f57458d;

    /* renamed from: e */
    private final AbstractC17767a f57459e;

    public C18117y(AbstractC18536j<T> jVar, AbstractC17773g<? super AbstractC20361d> gVar, AbstractC17783q qVar, AbstractC17767a aVar) {
        super(jVar);
        this.f57457c = gVar;
        this.f57458d = qVar;
        this.f57459e = aVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18118a(cVar, this.f57457c, this.f57458d, this.f57459e));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.y$a */
    /* loaded from: classes.dex */
    static final class C18118a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57460a;

        /* renamed from: b */
        final AbstractC17773g<? super AbstractC20361d> f57461b;

        /* renamed from: c */
        final AbstractC17783q f57462c;

        /* renamed from: d */
        final AbstractC17767a f57463d;

        /* renamed from: e */
        AbstractC20361d f57464e;

        C18118a(AbstractC20360c<? super T> cVar, AbstractC17773g<? super AbstractC20361d> gVar, AbstractC17783q qVar, AbstractC17767a aVar) {
            this.f57460a = cVar;
            this.f57461b = gVar;
            this.f57463d = aVar;
            this.f57462c = qVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            try {
                this.f57461b.accept(dVar);
                if (SubscriptionHelper.validate(this.f57464e, dVar)) {
                    this.f57464e = dVar;
                    this.f57460a.onSubscribe(this);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                dVar.cancel();
                this.f57464e = SubscriptionHelper.CANCELLED;
                EmptySubscription.error(th, this.f57460a);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57460a.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57464e != SubscriptionHelper.CANCELLED) {
                this.f57460a.onError(th);
            } else {
                C17793a.m17090a(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.f57464e != SubscriptionHelper.CANCELLED) {
                this.f57460a.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            try {
                this.f57462c.mo16942a(j);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
            this.f57464e.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            try {
                this.f57463d.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
            this.f57464e.cancel();
        }
    }
}
