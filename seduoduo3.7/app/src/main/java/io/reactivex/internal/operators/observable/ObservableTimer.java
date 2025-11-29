package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableTimer extends Observable<Long> {

    /* renamed from: a */
    public final Scheduler f39000a;

    /* renamed from: b */
    public final long f39001b;

    /* renamed from: c */
    public final TimeUnit f39002c;

    /* loaded from: classes2.dex */
    static final class TimerObserver extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super Long> f39003a;

        public TimerObserver(Observer<? super Long> observer) {
            this.f39003a = observer;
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
            if (!mo123d()) {
                this.f39003a.mo118a((Observer<? super Long>) 0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.f39003a.mo115c();
            }
        }

        /* renamed from: a */
        public void m4918a(Disposable disposable) {
            DisposableHelper.m5612d(this, disposable);
        }
    }

    public ObservableTimer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.f39001b = j;
        this.f39002c = timeUnit;
        this.f39000a = scheduler;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Long> observer) {
        TimerObserver timerObserver = new TimerObserver(observer);
        observer.mo119a((Disposable) timerObserver);
        timerObserver.m4918a(this.f39000a.mo4750a(timerObserver, this.f39001b, this.f39002c));
    }
}
