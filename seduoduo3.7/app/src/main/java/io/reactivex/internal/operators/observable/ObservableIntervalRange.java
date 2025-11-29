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
public final class ObservableIntervalRange extends Observable<Long> {

    /* renamed from: a */
    public final Scheduler f38487a;

    /* renamed from: b */
    public final long f38488b;

    /* renamed from: c */
    public final long f38489c;

    /* renamed from: d */
    public final long f38490d;

    /* renamed from: e */
    public final long f38491e;

    /* renamed from: f */
    public final TimeUnit f38492f;

    /* loaded from: classes2.dex */
    static final class IntervalRangeObserver extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super Long> f38493a;

        /* renamed from: b */
        public final long f38494b;

        /* renamed from: c */
        public long f38495c;

        public IntervalRangeObserver(Observer<? super Long> observer, long j, long j2) {
            this.f38493a = observer;
            this.f38495c = j;
            this.f38494b = j2;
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
                long j = this.f38495c;
                this.f38493a.mo118a((Observer<? super Long>) Long.valueOf(j));
                if (j == this.f38494b) {
                    DisposableHelper.m5617a((AtomicReference<Disposable>) this);
                    this.f38493a.mo115c();
                    return;
                }
                this.f38495c = j + 1;
            }
        }

        /* renamed from: a */
        public void m5026a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Long> observer) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(observer, this.f38488b, this.f38489c);
        observer.mo119a((Disposable) intervalRangeObserver);
        Scheduler scheduler = this.f38487a;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker b = scheduler.mo4526b();
            intervalRangeObserver.m5026a(b);
            b.mo4779a(intervalRangeObserver, this.f38490d, this.f38491e, this.f38492f);
            return;
        }
        intervalRangeObserver.m5026a(scheduler.mo4753a(intervalRangeObserver, this.f38490d, this.f38491e, this.f38492f));
    }
}
