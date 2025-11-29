package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableInterval extends Observable<Long> {

    /* renamed from: a */
    public final Scheduler f38481a;

    /* renamed from: b */
    public final long f38482b;

    /* renamed from: c */
    public final long f38483c;

    /* renamed from: d */
    public final TimeUnit f38484d;

    /* loaded from: classes2.dex */
    static final class IntervalObserver extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super Long> f38485a;

        /* renamed from: b */
        public long f38486b;

        public IntervalObserver(Observer<? super Long> observer) {
            this.f38485a = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != DisposableHelper.DISPOSED) {
                Observer<? super Long> observer = this.f38485a;
                long j = this.f38486b;
                this.f38486b = 1 + j;
                observer.mo118a((Observer<? super Long>) Long.valueOf(j));
            }
        }

        /* renamed from: a */
        public void m5027a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Long> observer) {
        IntervalObserver intervalObserver = new IntervalObserver(observer);
        observer.mo119a((Disposable) intervalObserver);
        Scheduler scheduler = this.f38481a;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker b = scheduler.mo4526b();
            intervalObserver.m5027a(b);
            b.mo4779a(intervalObserver, this.f38482b, this.f38483c, this.f38484d);
            return;
        }
        intervalObserver.m5027a(scheduler.mo4753a(intervalObserver, this.f38482b, this.f38483c, this.f38484d));
    }
}
