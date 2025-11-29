package io.reactivex.internal.operators.single;

import f.a.f;
import f.a.u;
import f.a.v;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;

/* loaded from: classes2.dex */
public final class SingleToFlowable<T> extends f<T> {

    /* renamed from: c  reason: collision with root package name */
    public final v<? extends T> f14922c;

    /* loaded from: classes2.dex */
    public static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements u<T> {
        public static final long serialVersionUID = 187782011903685568L;
        public b upstream;

        public SingleToFlowableObserver(h.b.b<? super T> bVar) {
            super(bVar);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, h.b.c
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // f.a.u
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // f.a.u
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // f.a.u
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public SingleToFlowable(v<? extends T> vVar) {
        this.f14922c = vVar;
    }

    @Override // f.a.f
    public void b(h.b.b<? super T> bVar) {
        this.f14922c.a(new SingleToFlowableObserver(bVar));
    }
}
