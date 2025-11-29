package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class SingleFlatMapPublisher<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC17761ao<T> f58662b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f58663c;

    public SingleFlatMapPublisher(AbstractC17761ao<T> aoVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        this.f58662b = aoVar;
        this.f58663c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f58662b.mo17163a(new SingleFlatMapPublisherObserver(cVar, this.f58663c));
    }

    /* loaded from: classes.dex */
    static final class SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements AbstractC17751al<S>, AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 7759721921468635667L;
        final AbstractC20360c<? super T> actual;
        AbstractC17789b disposable;
        final AbstractC17774h<? super S, ? extends AbstractC20359b<? extends T>> mapper;
        final AtomicReference<AbstractC20361d> parent = new AtomicReference<>();

        SingleFlatMapPublisherObserver(AbstractC20360c<? super T> cVar, AbstractC17774h<? super S, ? extends AbstractC20359b<? extends T>> hVar) {
            this.actual = cVar;
            this.mapper = hVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.disposable = bVar;
            this.actual.onSubscribe(this);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(S s) {
            try {
                ((AbstractC20359b) C17871a.m16931a(this.mapper.apply(s), "the mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.parent, this, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.parent, this, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.disposable.dispose();
            SubscriptionHelper.cancel(this.parent);
        }
    }
}
