package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableConcatWithCompletable<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17814g f57778b;

    public ObservableConcatWithCompletable(AbstractC18590z<T> zVar, AbstractC17814g gVar) {
        super(zVar);
        this.f57778b = gVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new ConcatWithObserver(agVar, this.f57778b));
    }

    /* loaded from: classes.dex */
    static final class ConcatWithObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = -1953724749712440952L;
        final AbstractC17742ag<? super T> actual;
        boolean inCompletable;
        AbstractC17814g other;

        ConcatWithObserver(AbstractC17742ag<? super T> agVar, AbstractC17814g gVar) {
            this.actual = agVar;
            this.other = gVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && !this.inCompletable) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (this.inCompletable) {
                this.actual.onComplete();
                return;
            }
            this.inCompletable = true;
            DisposableHelper.replace(this, null);
            AbstractC17814g gVar = this.other;
            this.other = null;
            gVar.mo16999a(this);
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
