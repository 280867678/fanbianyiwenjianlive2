package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18536j;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.p551b.AbstractC20360c;

/* loaded from: classes.dex */
public final class SingleToFlowable<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC17761ao<? extends T> f58685b;

    public SingleToFlowable(AbstractC17761ao<? extends T> aoVar) {
        this.f58685b = aoVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f58685b.mo17163a(new SingleToFlowableObserver(cVar));
    }

    /* loaded from: classes.dex */
    static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements AbstractC17751al<T> {
        private static final long serialVersionUID = 187782011903685568L;

        /* renamed from: d */
        AbstractC17789b f58686d;

        SingleToFlowableObserver(AbstractC20360c<? super T> cVar) {
            super(cVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58686d, bVar)) {
                this.f58686d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            complete(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f58686d.dispose();
        }
    }
}
