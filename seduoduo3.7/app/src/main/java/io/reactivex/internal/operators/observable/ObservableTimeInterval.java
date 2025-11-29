package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.schedulers.Timed;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ObservableTimeInterval<T> extends AbstractObservableWithUpstream<T, Timed<T>> {

    /* renamed from: b */
    public final Scheduler f38956b;

    /* renamed from: c */
    public final TimeUnit f38957c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Timed<T>> observer) {
        this.f37911a.mo4970a(new TimeIntervalObserver(observer, this.f38957c, this.f38956b));
    }

    /* loaded from: classes2.dex */
    static final class TimeIntervalObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super Timed<T>> f38958a;

        /* renamed from: b */
        public final TimeUnit f38959b;

        /* renamed from: c */
        public final Scheduler f38960c;

        /* renamed from: d */
        public long f38961d;

        /* renamed from: e */
        public Disposable f38962e;

        public TimeIntervalObserver(Observer<? super Timed<T>> observer, TimeUnit timeUnit, Scheduler scheduler) {
            this.f38958a = observer;
            this.f38960c = scheduler;
            this.f38959b = timeUnit;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38962e, disposable)) {
                this.f38962e = disposable;
                this.f38961d = this.f38960c.mo4527a(this.f38959b);
                this.f38958a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38958a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38962e.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38962e.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            long a = this.f38960c.mo4527a(this.f38959b);
            long j = this.f38961d;
            this.f38961d = a;
            this.f38958a.mo118a((Observer<? super Timed<T>>) new Timed(t, a - j, this.f38959b));
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38958a.mo117a(th);
        }
    }
}
