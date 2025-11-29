package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleTimer extends AbstractC17748ai<Long> {

    /* renamed from: a */
    final long f58682a;

    /* renamed from: b */
    final TimeUnit f58683b;

    /* renamed from: c */
    final AbstractC17743ah f58684c;

    public SingleTimer(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f58682a = j;
        this.f58683b = timeUnit;
        this.f58684c = ahVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Long> alVar) {
        TimerDisposable timerDisposable = new TimerDisposable(alVar);
        alVar.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.f58684c.mo16609a(timerDisposable, this.f58682a, this.f58683b));
    }

    /* loaded from: classes.dex */
    static final class TimerDisposable extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = 8465401857522493082L;
        final AbstractC17751al<? super Long> actual;

        TimerDisposable(AbstractC17751al<? super Long> alVar) {
            this.actual = alVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.actual.onSuccess(0L);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        void setFuture(AbstractC17789b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }
}
