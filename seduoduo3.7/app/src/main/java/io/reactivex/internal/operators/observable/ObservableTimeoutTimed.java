package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableTimeoutTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38978b;

    /* renamed from: c */
    public final TimeUnit f38979c;

    /* renamed from: d */
    public final Scheduler f38980d;

    /* renamed from: e */
    public final ObservableSource<? extends T> f38981e;

    /* loaded from: classes2.dex */
    static final class FallbackObserver<T> implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38982a;

        /* renamed from: b */
        public final AtomicReference<Disposable> f38983b;

        public FallbackObserver(Observer<? super T> observer, AtomicReference<Disposable> atomicReference) {
            this.f38982a = observer;
            this.f38983b = atomicReference;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5616a(this.f38983b, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38982a.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38982a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38982a.mo117a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSupport {

        /* renamed from: a */
        public final Observer<? super T> f38984a;

        /* renamed from: b */
        public final long f38985b;

        /* renamed from: c */
        public final TimeUnit f38986c;

        /* renamed from: d */
        public final Scheduler.Worker f38987d;

        /* renamed from: e */
        public final SequentialDisposable f38988e = new SequentialDisposable();

        /* renamed from: f */
        public final AtomicLong f38989f = new AtomicLong();

        /* renamed from: g */
        public final AtomicReference<Disposable> f38990g = new AtomicReference<>();

        /* renamed from: h */
        public ObservableSource<? extends T> f38991h;

        public TimeoutFallbackObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker, ObservableSource<? extends T> observableSource) {
            this.f38984a = observer;
            this.f38985b = j;
            this.f38986c = timeUnit;
            this.f38987d = worker;
            this.f38991h = observableSource;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38990g, disposable);
        }

        /* renamed from: b */
        public void m4921b(long j) {
            this.f38988e.m5600a(this.f38987d.mo4524a(new TimeoutTask(j, this), this.f38985b, this.f38986c));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (this.f38989f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38988e.mo124a();
                this.f38984a.mo115c();
                this.f38987d.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            long j = this.f38989f.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.f38989f.compareAndSet(j, j2)) {
                    this.f38988e.get().mo124a();
                    this.f38984a.mo118a((Observer<? super T>) t);
                    m4921b(j2);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38989f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38988e.mo124a();
                this.f38984a.mo117a(th);
                this.f38987d.mo124a();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo4919a(long j) {
            if (this.f38989f.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.m5617a(this.f38990g);
                ObservableSource<? extends T> observableSource = this.f38991h;
                this.f38991h = null;
                observableSource.mo4970a(new FallbackObserver(this.f38984a, this));
                this.f38987d.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38990g);
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            this.f38987d.mo124a();
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSupport {

        /* renamed from: a */
        public final Observer<? super T> f38992a;

        /* renamed from: b */
        public final long f38993b;

        /* renamed from: c */
        public final TimeUnit f38994c;

        /* renamed from: d */
        public final Scheduler.Worker f38995d;

        /* renamed from: e */
        public final SequentialDisposable f38996e = new SequentialDisposable();

        /* renamed from: f */
        public final AtomicReference<Disposable> f38997f = new AtomicReference<>();

        public TimeoutObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f38992a = observer;
            this.f38993b = j;
            this.f38994c = timeUnit;
            this.f38995d = worker;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38997f, disposable);
        }

        /* renamed from: b */
        public void m4920b(long j) {
            this.f38996e.m5600a(this.f38995d.mo4524a(new TimeoutTask(j, this), this.f38993b, this.f38994c));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38996e.mo124a();
                this.f38992a.mo115c();
                this.f38995d.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38997f.get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    this.f38996e.get().mo124a();
                    this.f38992a.mo118a((Observer<? super T>) t);
                    m4920b(j2);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38996e.mo124a();
                this.f38992a.mo117a(th);
                this.f38995d.mo124a();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo4919a(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.m5617a(this.f38997f);
                this.f38992a.mo117a((Throwable) new TimeoutException(ExceptionHelper.m4677a(this.f38993b, this.f38994c)));
                this.f38995d.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38997f);
            this.f38995d.mo124a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface TimeoutSupport {
        /* renamed from: a */
        void mo4919a(long j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimeoutTask implements Runnable {

        /* renamed from: a */
        public final TimeoutSupport f38998a;

        /* renamed from: b */
        public final long f38999b;

        public TimeoutTask(long j, TimeoutSupport timeoutSupport) {
            this.f38999b = j;
            this.f38998a = timeoutSupport;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38998a.mo4919a(this.f38999b);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        if (this.f38981e == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(observer, this.f38978b, this.f38979c, this.f38980d.mo4526b());
            observer.mo119a((Disposable) timeoutObserver);
            timeoutObserver.m4920b(0L);
            this.f37911a.mo4970a(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(observer, this.f38978b, this.f38979c, this.f38980d.mo4526b(), this.f38981e);
        observer.mo119a((Disposable) timeoutFallbackObserver);
        timeoutFallbackObserver.m4921b(0L);
        this.f37911a.mo4970a(timeoutFallbackObserver);
    }
}
