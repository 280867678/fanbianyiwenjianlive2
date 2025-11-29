package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableConcatWithSingle<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17761ao<? extends T> f57780b;

    public ObservableConcatWithSingle(AbstractC18590z<T> zVar, AbstractC17761ao<? extends T> aoVar) {
        super(zVar);
        this.f57780b = aoVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new ConcatWithObserver(agVar, this.f57780b));
    }

    /* loaded from: classes.dex */
    static final class ConcatWithObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17751al<T>, AbstractC17789b {
        private static final long serialVersionUID = -1953724749712440952L;
        final AbstractC17742ag<? super T> actual;
        boolean inSingle;
        AbstractC17761ao<? extends T> other;

        ConcatWithObserver(AbstractC17742ag<? super T> agVar, AbstractC17761ao<? extends T> aoVar) {
            this.actual = agVar;
            this.other = aoVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && !this.inSingle) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.actual.onNext(t);
            this.actual.onComplete();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.inSingle = true;
            DisposableHelper.replace(this, null);
            AbstractC17761ao<? extends T> aoVar = this.other;
            this.other = null;
            aoVar.mo17163a(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }
}
