package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.C17887o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class SingleDelayWithPublisher<T, U> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58633a;

    /* renamed from: b */
    final AbstractC20359b<U> f58634b;

    public SingleDelayWithPublisher(AbstractC17761ao<T> aoVar, AbstractC20359b<U> bVar) {
        this.f58633a = aoVar;
        this.f58634b = bVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58634b.subscribe(new OtherSubscriber(alVar, this.f58633a));
    }

    /* loaded from: classes.dex */
    static final class OtherSubscriber<T, U> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18541o<U> {
        private static final long serialVersionUID = -8565274649390031272L;
        final AbstractC17751al<? super T> actual;
        boolean done;

        /* renamed from: s */
        AbstractC20361d f58635s;
        final AbstractC17761ao<T> source;

        OtherSubscriber(AbstractC17751al<? super T> alVar, AbstractC17761ao<T> aoVar) {
            this.actual = alVar;
            this.source = aoVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58635s, dVar)) {
                this.f58635s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(U u) {
            this.f58635s.cancel();
            onComplete();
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
                this.source.mo17163a(new C17887o(this, this.actual));
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58635s.cancel();
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }
}
