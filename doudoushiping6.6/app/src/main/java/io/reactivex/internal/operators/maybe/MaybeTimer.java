package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeTimer extends AbstractC18571q<Long> {

    /* renamed from: a */
    final long f57552a;

    /* renamed from: b */
    final TimeUnit f57553b;

    /* renamed from: c */
    final AbstractC17743ah f57554c;

    public MaybeTimer(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f57552a = j;
        this.f57553b = timeUnit;
        this.f57554c = ahVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super Long> tVar) {
        TimerDisposable timerDisposable = new TimerDisposable(tVar);
        tVar.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.f57554c.mo16609a(timerDisposable, this.f57552a, this.f57553b));
    }

    /* loaded from: classes.dex */
    static final class TimerDisposable extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = 2875964065294031672L;
        final AbstractC18584t<? super Long> actual;

        TimerDisposable(AbstractC18584t<? super Long> tVar) {
            this.actual = tVar;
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
