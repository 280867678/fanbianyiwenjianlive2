package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class ParallelCollect<T, C> extends AbstractC18562a<C> {

    /* renamed from: a */
    final AbstractC18562a<? extends T> f58513a;

    /* renamed from: b */
    final Callable<? extends C> f58514b;

    /* renamed from: c */
    final AbstractC17768b<? super C, ? super T> f58515c;

    public ParallelCollect(AbstractC18562a<? extends T> aVar, Callable<? extends C> callable, AbstractC17768b<? super C, ? super T> bVar) {
        this.f58513a = aVar;
        this.f58514b = callable;
        this.f58515c = bVar;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super C>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<? super Object>[] cVarArr2 = new AbstractC20360c[length];
            for (int i = 0; i < length; i++) {
                try {
                    cVarArr2[i] = new ParallelCollectSubscriber(cVarArr[i], C17871a.m16931a(this.f58514b.call(), "The initialSupplier returned a null value"), this.f58515c);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    m16678a(cVarArr, th);
                    return;
                }
            }
            this.f58513a.mo15909a(cVarArr2);
        }
    }

    /* renamed from: a */
    void m16678a(AbstractC20360c<?>[] cVarArr, Throwable th) {
        for (AbstractC20360c<?> cVar : cVarArr) {
            EmptySubscription.error(th, cVar);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58513a.mo15940a();
    }

    /* loaded from: classes.dex */
    static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C> {
        private static final long serialVersionUID = -4767392946044436228L;
        C collection;
        final AbstractC17768b<? super C, ? super T> collector;
        boolean done;

        ParallelCollectSubscriber(AbstractC20360c<? super C> cVar, C c, AbstractC17768b<? super C, ? super T> bVar) {
            super(cVar);
            this.collection = c;
            this.collector = bVar;
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58907s, dVar)) {
                this.f58907s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                try {
                    this.collector.accept((C) this.collection, t);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.collection = null;
            this.actual.onError(th);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                C c = this.collection;
                this.collection = null;
                complete(c);
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f58907s.cancel();
        }
    }
}
