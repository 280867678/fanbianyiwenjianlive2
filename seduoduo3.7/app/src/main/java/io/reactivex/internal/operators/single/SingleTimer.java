package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleTimer extends Single<Long> {

    /* renamed from: a */
    public final long f39556a;

    /* renamed from: b */
    public final TimeUnit f39557b;

    /* renamed from: c */
    public final Scheduler f39558c;

    /* loaded from: classes2.dex */
    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* renamed from: a */
        public final SingleObserver<? super Long> f39559a;

        public TimerDisposable(SingleObserver<? super Long> singleObserver) {
            this.f39559a = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39559a.mo4472c(0L);
        }

        /* renamed from: a */
        public void m4828a(Disposable disposable) {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Long> singleObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(singleObserver);
        singleObserver.mo4477a(timerDisposable);
        timerDisposable.m4828a(this.f39558c.mo4750a(timerDisposable, this.f39556a, this.f39557b));
    }
}
