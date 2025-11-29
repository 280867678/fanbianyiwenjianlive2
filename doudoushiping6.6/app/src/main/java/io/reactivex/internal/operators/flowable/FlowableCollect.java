package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class FlowableCollect<T, U> extends AbstractC17985a<T, U> {

    /* renamed from: c */
    final Callable<? extends U> f56737c;

    /* renamed from: d */
    final AbstractC17768b<? super U, ? super T> f56738d;

    public FlowableCollect(AbstractC18536j<T> jVar, Callable<? extends U> callable, AbstractC17768b<? super U, ? super T> bVar) {
        super(jVar);
        this.f56737c = callable;
        this.f56738d = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super U> cVar) {
        try {
            this.f57088b.m16385a((AbstractC18541o) new CollectSubscriber(cVar, C17871a.m16931a(this.f56737c.call(), "The initial value supplied is null"), this.f56738d));
        } catch (Throwable th) {
            EmptySubscription.error(th, cVar);
        }
    }

    /* loaded from: classes.dex */
    static final class CollectSubscriber<T, U> extends DeferredScalarSubscription<U> implements AbstractC18541o<T> {
        private static final long serialVersionUID = -3589550218733891694L;
        final AbstractC17768b<? super U, ? super T> collector;
        boolean done;

        /* renamed from: s */
        AbstractC20361d f56739s;

        /* renamed from: u */
        final U f56740u;

        CollectSubscriber(AbstractC20360c<? super U> cVar, U u, AbstractC17768b<? super U, ? super T> bVar) {
            super(cVar);
            this.collector = bVar;
            this.f56740u = u;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56739s, dVar)) {
                this.f56739s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                try {
                    this.collector.accept((U) this.f56740u, t);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56739s.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                complete(this.f56740u);
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f56739s.cancel();
        }
    }
}
