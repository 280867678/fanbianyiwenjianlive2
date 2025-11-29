package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class MaybeFlatMapPublisher<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC18587w<T> f57701b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f57702c;

    public MaybeFlatMapPublisher(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        this.f57701b = wVar;
        this.f57702c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57701b.mo15538a(new FlatMapPublisherSubscriber(cVar, this.f57702c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapPublisherSubscriber<T, R> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<R>, AbstractC18584t<T>, AbstractC20361d {
        private static final long serialVersionUID = -8948264376121066672L;
        final AbstractC20360c<? super R> downstream;
        final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> mapper;
        final AtomicLong requested = new AtomicLong();
        AbstractC17789b upstream;

        FlatMapPublisherSubscriber(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
            this.downstream = cVar;
            this.mapper = hVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.downstream.onComplete();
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

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                ((AbstractC20359b) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.downstream.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, dVar);
        }
    }
}
