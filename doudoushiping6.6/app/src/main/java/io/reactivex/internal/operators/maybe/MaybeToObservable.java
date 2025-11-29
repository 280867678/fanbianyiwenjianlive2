package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.internal.p472a.AbstractC17822f;

/* loaded from: classes.dex */
public final class MaybeToObservable<T> extends AbstractC18590z<T> implements AbstractC17822f<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57557a;

    public MaybeToObservable(AbstractC18587w<T> wVar) {
        this.f57557a = wVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public AbstractC18587w<T> mo16795N_() {
        return this.f57557a;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f57557a.mo15538a(m16800b((AbstractC17742ag) agVar));
    }

    @AbstractC17757d
    /* renamed from: b */
    public static <T> AbstractC18584t<T> m16800b(AbstractC17742ag<? super T> agVar) {
        return new MaybeToObservableObserver(agVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements AbstractC18584t<T> {
        private static final long serialVersionUID = 7603343402964826922L;

        /* renamed from: d */
        AbstractC17789b f57558d;

        MaybeToObservableObserver(AbstractC17742ag<? super T> agVar) {
            super(agVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57558d, bVar)) {
                this.f57558d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            complete(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            error(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            complete();
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            super.dispose();
            this.f57558d.dispose();
        }
    }
}
