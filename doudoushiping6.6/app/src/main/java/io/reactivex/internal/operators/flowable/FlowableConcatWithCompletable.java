package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableConcatWithCompletable<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17814g f56762c;

    public FlowableConcatWithCompletable(AbstractC18536j<T> jVar, AbstractC17814g gVar) {
        super(jVar);
        this.f56762c = gVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new ConcatWithSubscriber(cVar, this.f56762c));
    }

    /* loaded from: classes.dex */
    static final class ConcatWithSubscriber<T> extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -7346385463600070225L;
        final AbstractC20360c<? super T> actual;
        boolean inCompletable;
        AbstractC17814g other;
        AbstractC20361d upstream;

        ConcatWithSubscriber(AbstractC20360c<? super T> cVar, AbstractC17814g gVar) {
            this.actual = cVar;
            this.other = gVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.upstream, dVar)) {
                this.upstream = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (this.inCompletable) {
                this.actual.onComplete();
                return;
            }
            this.inCompletable = true;
            this.upstream = SubscriptionHelper.CANCELLED;
            AbstractC17814g gVar = this.other;
            this.other = null;
            gVar.mo16999a(this);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.upstream.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.upstream.cancel();
            DisposableHelper.dispose(this);
        }
    }
}
