package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io1.reactivex.Flowable;
import io1.reactivex.SingleObserver;
import io1.reactivex.SingleSource;
import io1.reactivex.disposables.Disposable;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public final class SingleToFlowable<T> extends Flowable<T> {

    /* renamed from: c */
    public final SingleSource<? extends T> f21240c;

    /* loaded from: classes2.dex */
    public static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements SingleObserver<T> {
        public static final long serialVersionUID = 187782011903685568L;
        public Disposable upstream;

        public SingleToFlowableObserver(Subscriber<? super T> bVar) {
            super(bVar);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, p522h.p534b.AbstractC6273c
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // p481f.p482a.SingleObserver
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // p481f.p482a.SingleObserver
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // p481f.p482a.SingleObserver
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public SingleToFlowable(SingleSource<? extends T> vVar) {
        this.f21240c = vVar;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        this.f21240c.mo459a(new SingleToFlowableObserver(bVar));
    }
}
