package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class CompletableAndThenPublisher<R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC17814g f57668b;

    /* renamed from: c */
    final AbstractC20359b<? extends R> f57669c;

    public CompletableAndThenPublisher(AbstractC17814g gVar, AbstractC20359b<? extends R> bVar) {
        this.f57668b = gVar;
        this.f57669c = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57668b.mo16999a(new AndThenPublisherSubscriber(cVar, this.f57669c));
    }

    /* loaded from: classes.dex */
    static final class AndThenPublisherSubscriber<R> extends AtomicReference<AbstractC20361d> implements AbstractC17785d, AbstractC18541o<R>, AbstractC20361d {
        private static final long serialVersionUID = -8948264376121066672L;
        final AbstractC20360c<? super R> downstream;
        AbstractC20359b<? extends R> other;
        final AtomicLong requested = new AtomicLong();
        AbstractC17789b upstream;

        AndThenPublisherSubscriber(AbstractC20360c<? super R> cVar, AbstractC20359b<? extends R> bVar) {
            this.downstream = cVar;
            this.other = bVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            AbstractC20359b<? extends R> bVar = this.other;
            if (bVar == null) {
                this.downstream.onComplete();
                return;
            }
            this.other = null;
            bVar.subscribe(this);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, dVar);
        }
    }
}
