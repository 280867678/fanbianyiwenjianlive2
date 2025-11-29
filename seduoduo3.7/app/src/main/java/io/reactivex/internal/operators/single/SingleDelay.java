package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class SingleDelay<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<? extends T> f39373a;

    /* renamed from: b */
    public final long f39374b;

    /* renamed from: c */
    public final TimeUnit f39375c;

    /* renamed from: d */
    public final Scheduler f39376d;

    /* renamed from: e */
    public final boolean f39377e;

    /* loaded from: classes2.dex */
    final class Delay implements SingleObserver<T> {

        /* renamed from: a */
        public final SequentialDisposable f39378a;

        /* renamed from: b */
        public final SingleObserver<? super T> f39379b;

        /* loaded from: classes2.dex */
        final class OnError implements Runnable {

            /* renamed from: a */
            public final Throwable f39380a;

            public OnError(Throwable th) {
                this.f39380a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                Delay.this.f39379b.mo4475a(this.f39380a);
            }
        }

        /* loaded from: classes2.dex */
        final class OnSuccess implements Runnable {

            /* renamed from: a */
            public final T f39381a;

            public OnSuccess(T t) {
                this.f39381a = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                Delay.this.f39379b.mo4472c((T) this.f39381a);
            }
        }

        public Delay(SequentialDisposable sequentialDisposable, SingleObserver<? super T> singleObserver) {
            this.f39378a = sequentialDisposable;
            this.f39379b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39378a.m5600a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            SequentialDisposable sequentialDisposable = this.f39378a;
            Scheduler scheduler = SingleDelay.this.f39376d;
            OnSuccess onSuccess = new OnSuccess(t);
            SingleDelay singleDelay = SingleDelay.this;
            sequentialDisposable.m5600a(scheduler.mo4750a(onSuccess, singleDelay.f39374b, singleDelay.f39375c));
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            SequentialDisposable sequentialDisposable = this.f39378a;
            Scheduler scheduler = SingleDelay.this.f39376d;
            OnError onError = new OnError(th);
            SingleDelay singleDelay = SingleDelay.this;
            sequentialDisposable.m5600a(scheduler.mo4750a(onError, singleDelay.f39377e ? singleDelay.f39374b : 0L, SingleDelay.this.f39375c));
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        singleObserver.mo4477a(sequentialDisposable);
        this.f39373a.mo5655a(new Delay(sequentialDisposable, singleObserver));
    }
}
