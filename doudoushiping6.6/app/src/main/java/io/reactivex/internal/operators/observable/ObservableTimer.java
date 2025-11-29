package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableTimer extends AbstractC18590z<Long> {

    /* renamed from: a */
    final AbstractC17743ah f58005a;

    /* renamed from: b */
    final long f58006b;

    /* renamed from: c */
    final TimeUnit f58007c;

    public ObservableTimer(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f58006b = j;
        this.f58007c = timeUnit;
        this.f58005a = ahVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super Long> agVar) {
        TimerObserver timerObserver = new TimerObserver(agVar);
        agVar.onSubscribe(timerObserver);
        timerObserver.setResource(this.f58005a.mo16609a(timerObserver, this.f58006b, this.f58007c));
    }

    /* loaded from: classes.dex */
    static final class TimerObserver extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        final AbstractC17742ag<? super Long> actual;

        TimerObserver(AbstractC17742ag<? super Long> agVar) {
            this.actual = agVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!isDisposed()) {
                this.actual.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.actual.onComplete();
            }
        }

        public void setResource(AbstractC17789b bVar) {
            DisposableHelper.trySet(this, bVar);
        }
    }
}
