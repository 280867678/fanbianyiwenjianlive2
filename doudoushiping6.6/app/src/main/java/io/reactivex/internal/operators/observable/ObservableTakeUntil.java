package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableTakeUntil<T, U> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17740ae<? extends U> f57985b;

    public ObservableTakeUntil(AbstractC17740ae<T> aeVar, AbstractC17740ae<? extends U> aeVar2) {
        super(aeVar);
        this.f57985b = aeVar2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(agVar);
        agVar.onSubscribe(takeUntilMainObserver);
        this.f57985b.subscribe(takeUntilMainObserver.otherObserver);
        this.f58049a.subscribe(takeUntilMainObserver);
    }

    /* loaded from: classes.dex */
    static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 1418547743690811973L;
        final AbstractC17742ag<? super T> downstream;
        final AtomicReference<AbstractC17789b> upstream = new AtomicReference<>();
        final TakeUntilMainObserver<T, U>.OtherObserver otherObserver = new OtherObserver();
        final AtomicThrowable error = new AtomicThrowable();

        TakeUntilMainObserver(AbstractC17742ag<? super T> agVar) {
            this.downstream = agVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.otherObserver);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            C18526g.m16562a(this.downstream, t, this, this.error);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.otherObserver);
            C18526g.m16561a((AbstractC17742ag<?>) this.downstream, th, (AtomicInteger) this, this.error);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            DisposableHelper.dispose(this.otherObserver);
            C18526g.m16560a(this.downstream, this, this.error);
        }

        void otherError(Throwable th) {
            DisposableHelper.dispose(this.upstream);
            C18526g.m16561a((AbstractC17742ag<?>) this.downstream, th, (AtomicInteger) this, this.error);
        }

        void otherComplete() {
            DisposableHelper.dispose(this.upstream);
            C18526g.m16560a(this.downstream, this, this.error);
        }

        /* loaded from: classes.dex */
        final class OtherObserver extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<U> {
            private static final long serialVersionUID = -8693423678067375039L;

            OtherObserver() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(U u) {
                DisposableHelper.dispose(this);
                TakeUntilMainObserver.this.otherComplete();
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                TakeUntilMainObserver.this.otherError(th);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                TakeUntilMainObserver.this.otherComplete();
            }
        }
    }
}
