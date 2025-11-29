package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CompletableAndThenObservable<R> extends AbstractC18590z<R> {

    /* renamed from: a */
    final AbstractC17814g f57666a;

    /* renamed from: b */
    final AbstractC17740ae<? extends R> f57667b;

    public CompletableAndThenObservable(AbstractC17814g gVar, AbstractC17740ae<? extends R> aeVar) {
        this.f57666a = gVar;
        this.f57667b = aeVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        AndThenObservableObserver andThenObservableObserver = new AndThenObservableObserver(agVar, this.f57667b);
        agVar.onSubscribe(andThenObservableObserver);
        this.f57666a.mo16999a(andThenObservableObserver);
    }

    /* loaded from: classes.dex */
    static final class AndThenObservableObserver<R> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<R>, AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = -8948264376121066672L;
        final AbstractC17742ag<? super R> downstream;
        AbstractC17740ae<? extends R> other;

        AndThenObservableObserver(AbstractC17742ag<? super R> agVar, AbstractC17740ae<? extends R> aeVar) {
            this.other = aeVar;
            this.downstream = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            AbstractC17740ae<? extends R> aeVar = this.other;
            if (aeVar == null) {
                this.downstream.onComplete();
                return;
            }
            this.other = null;
            aeVar.subscribe(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }
}
