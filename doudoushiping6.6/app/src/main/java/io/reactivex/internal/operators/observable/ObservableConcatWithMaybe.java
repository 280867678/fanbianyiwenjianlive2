package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableConcatWithMaybe<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC18587w<? extends T> f57779b;

    public ObservableConcatWithMaybe(AbstractC18590z<T> zVar, AbstractC18587w<? extends T> wVar) {
        super(zVar);
        this.f57779b = wVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new ConcatWithObserver(agVar, this.f57779b));
    }

    /* loaded from: classes.dex */
    static final class ConcatWithObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = -1953724749712440952L;
        final AbstractC17742ag<? super T> actual;
        boolean inMaybe;
        AbstractC18587w<? extends T> other;

        ConcatWithObserver(AbstractC17742ag<? super T> agVar, AbstractC18587w<? extends T> wVar) {
            this.actual = agVar;
            this.other = wVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && !this.inMaybe) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC18584t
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
            if (this.inMaybe) {
                this.actual.onComplete();
                return;
            }
            this.inMaybe = true;
            DisposableHelper.replace(this, null);
            AbstractC18587w<? extends T> wVar = this.other;
            this.other = null;
            wVar.mo15538a(this);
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
