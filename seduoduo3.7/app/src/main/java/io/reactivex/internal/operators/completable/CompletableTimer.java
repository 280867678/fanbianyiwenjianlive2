package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableTimer extends Completable {

    /* renamed from: a */
    public final long f35835a;

    /* renamed from: b */
    public final TimeUnit f35836b;

    /* renamed from: c */
    public final Scheduler f35837c;

    /* loaded from: classes2.dex */
    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* renamed from: a */
        public final CompletableObserver f35838a;

        public TimerDisposable(CompletableObserver completableObserver) {
            this.f35838a = completableObserver;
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
            this.f35838a.mo4503c();
        }

        /* renamed from: a */
        public void m5534a(Disposable disposable) {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(completableObserver);
        completableObserver.mo4508a(timerDisposable);
        timerDisposable.m5534a(this.f35837c.mo4750a(timerDisposable, this.f35835a, this.f35836b));
    }
}
