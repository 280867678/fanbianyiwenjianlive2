package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class ParallelReduce<T, R> extends AbstractC18562a<R> {

    /* renamed from: a */
    final AbstractC18562a<? extends T> f58526a;

    /* renamed from: b */
    final Callable<R> f58527b;

    /* renamed from: c */
    final AbstractC17769c<R, ? super T, R> f58528c;

    public ParallelReduce(AbstractC18562a<? extends T> aVar, Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        this.f58526a = aVar;
        this.f58527b = callable;
        this.f58528c = cVar;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super R>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<? super Object>[] cVarArr2 = new AbstractC20360c[length];
            for (int i = 0; i < length; i++) {
                try {
                    cVarArr2[i] = new ParallelReduceSubscriber(cVarArr[i], C17871a.m16931a(this.f58527b.call(), "The initialSupplier returned a null value"), this.f58528c);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    m16677a(cVarArr, th);
                    return;
                }
            }
            this.f58526a.mo15909a(cVarArr2);
        }
    }

    /* renamed from: a */
    void m16677a(AbstractC20360c<?>[] cVarArr, Throwable th) {
        for (AbstractC20360c<?> cVar : cVarArr) {
            EmptySubscription.error(th, cVar);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58526a.mo15940a();
    }

    /* loaded from: classes.dex */
    static final class ParallelReduceSubscriber<T, R> extends DeferredScalarSubscriber<T, R> {
        private static final long serialVersionUID = 8200530050639449080L;
        R accumulator;
        boolean done;
        final AbstractC17769c<R, ? super T, R> reducer;

        ParallelReduceSubscriber(AbstractC20360c<? super R> cVar, R r, AbstractC17769c<R, ? super T, R> cVar2) {
            super(cVar);
            this.accumulator = r;
            this.reducer = cVar2;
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
                    this.accumulator = (R) C17871a.m16931a(this.reducer.apply(this.accumulator, t), "The reducer returned a null value");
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
            this.accumulator = null;
            this.actual.onError(th);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                R r = this.accumulator;
                this.accumulator = null;
                complete(r);
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f58907s.cancel();
        }
    }
}
