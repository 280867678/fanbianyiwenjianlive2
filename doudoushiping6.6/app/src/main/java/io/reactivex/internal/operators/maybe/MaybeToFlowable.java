package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17822f;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.p551b.AbstractC20360c;

/* loaded from: classes.dex */
public final class MaybeToFlowable<T> extends AbstractC18536j<T> implements AbstractC17822f<T> {

    /* renamed from: b */
    final AbstractC18587w<T> f57555b;

    public MaybeToFlowable(AbstractC18587w<T> wVar) {
        this.f57555b = wVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public AbstractC18587w<T> mo16795N_() {
        return this.f57555b;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57555b.mo15538a(new MaybeToFlowableSubscriber(cVar));
    }

    /* loaded from: classes.dex */
    static final class MaybeToFlowableSubscriber<T> extends DeferredScalarSubscription<T> implements AbstractC18584t<T> {
        private static final long serialVersionUID = 7603343402964826922L;

        /* renamed from: d */
        AbstractC17789b f57556d;

        MaybeToFlowableSubscriber(AbstractC20360c<? super T> cVar) {
            super(cVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57556d, bVar)) {
                this.f57556d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            complete(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f57556d.dispose();
        }
    }
}
