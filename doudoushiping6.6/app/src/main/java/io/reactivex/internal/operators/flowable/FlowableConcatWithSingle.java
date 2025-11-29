package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;

/* loaded from: classes3.dex */
public final class FlowableConcatWithSingle<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17761ao<? extends T> f56764c;

    public FlowableConcatWithSingle(AbstractC18536j<T> jVar, AbstractC17761ao<? extends T> aoVar) {
        super(jVar);
        this.f56764c = aoVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new ConcatWithSubscriber(cVar, this.f56764c));
    }

    /* loaded from: classes.dex */
    static final class ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements AbstractC17751al<T> {
        private static final long serialVersionUID = -7346385463600070225L;
        AbstractC17761ao<? extends T> other;
        final AtomicReference<AbstractC17789b> otherDisposable = new AtomicReference<>();

        ConcatWithSubscriber(AbstractC20360c<? super T> cVar, AbstractC17761ao<? extends T> aoVar) {
            super(cVar);
            this.other = aoVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.otherDisposable, bVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.produced++;
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            complete(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f58908s = SubscriptionHelper.CANCELLED;
            AbstractC17761ao<? extends T> aoVar = this.other;
            this.other = null;
            aoVar.mo17163a(this);
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            DisposableHelper.dispose(this.otherDisposable);
        }
    }
}
