package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.C17887o;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleDelayWithObservable<T, U> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58631a;

    /* renamed from: b */
    final AbstractC17740ae<U> f58632b;

    public SingleDelayWithObservable(AbstractC17761ao<T> aoVar, AbstractC17740ae<U> aeVar) {
        this.f58631a = aoVar;
        this.f58632b = aeVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58632b.subscribe(new OtherSubscriber(alVar, this.f58631a));
    }

    /* loaded from: classes.dex */
    static final class OtherSubscriber<T, U> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<U>, AbstractC17789b {
        private static final long serialVersionUID = -8565274649390031272L;
        final AbstractC17751al<? super T> actual;
        boolean done;
        final AbstractC17761ao<T> source;

        OtherSubscriber(AbstractC17751al<? super T> alVar, AbstractC17761ao<T> aoVar) {
            this.actual = alVar;
            this.source = aoVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.set(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(U u) {
            get().dispose();
            onComplete();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.source.mo17163a(new C17887o(this, this.actual));
            }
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
