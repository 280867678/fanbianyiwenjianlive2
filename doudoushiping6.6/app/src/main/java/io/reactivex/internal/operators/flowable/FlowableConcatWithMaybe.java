package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;

/* loaded from: classes3.dex */
public final class FlowableConcatWithMaybe<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC18587w<? extends T> f56763c;

    public FlowableConcatWithMaybe(AbstractC18536j<T> jVar, AbstractC18587w<? extends T> wVar) {
        super(jVar);
        this.f56763c = wVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new ConcatWithSubscriber(cVar, this.f56763c));
    }

    /* loaded from: classes.dex */
    static final class ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements AbstractC18584t<T> {
        private static final long serialVersionUID = -7346385463600070225L;
        boolean inMaybe;
        AbstractC18587w<? extends T> other;
        final AtomicReference<AbstractC17789b> otherDisposable = new AtomicReference<>();

        ConcatWithSubscriber(AbstractC20360c<? super T> cVar, AbstractC18587w<? extends T> wVar) {
            super(cVar);
            this.other = wVar;
        }

        @Override // io.reactivex.AbstractC18584t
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

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            complete(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.inMaybe) {
                this.actual.onComplete();
                return;
            }
            this.inMaybe = true;
            this.f58908s = SubscriptionHelper.CANCELLED;
            AbstractC18587w<? extends T> wVar = this.other;
            this.other = null;
            wVar.mo15538a(this);
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            DisposableHelper.dispose(this.otherDisposable);
        }
    }
}
