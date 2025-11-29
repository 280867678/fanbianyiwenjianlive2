package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;

/* loaded from: classes.dex */
public final class SingleToObservable<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58687a;

    public SingleToObservable(AbstractC17761ao<? extends T> aoVar) {
        this.f58687a = aoVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58687a.mo17163a(m16668b((AbstractC17742ag) agVar));
    }

    @AbstractC17757d
    /* renamed from: b */
    public static <T> AbstractC17751al<T> m16668b(AbstractC17742ag<? super T> agVar) {
        return new SingleToObservableObserver(agVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements AbstractC17751al<T> {
        private static final long serialVersionUID = 3786543492451018833L;

        /* renamed from: d */
        AbstractC17789b f58688d;

        SingleToObservableObserver(AbstractC17742ag<? super T> agVar) {
            super(agVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58688d, bVar)) {
                this.f58688d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            complete(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            error(th);
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            super.dispose();
            this.f58688d.dispose();
        }
    }
}
