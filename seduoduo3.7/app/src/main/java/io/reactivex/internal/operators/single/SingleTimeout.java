package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleTimeout<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39544a;

    /* renamed from: b */
    public final long f39545b;

    /* renamed from: c */
    public final TimeUnit f39546c;

    /* renamed from: d */
    public final Scheduler f39547d;

    /* renamed from: e */
    public final SingleSource<? extends T> f39548e;

    /* loaded from: classes2.dex */
    static final class TimeoutMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Runnable, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39549a;

        /* renamed from: b */
        public final AtomicReference<Disposable> f39550b = new AtomicReference<>();

        /* renamed from: c */
        public final TimeoutFallbackObserver<T> f39551c;

        /* renamed from: d */
        public SingleSource<? extends T> f39552d;

        /* renamed from: e */
        public final long f39553e;

        /* renamed from: f */
        public final TimeUnit f39554f;

        /* loaded from: classes2.dex */
        static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

            /* renamed from: a */
            public final SingleObserver<? super T> f39555a;

            public TimeoutFallbackObserver(SingleObserver<? super T> singleObserver) {
                this.f39555a = singleObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(T t) {
                this.f39555a.mo4472c(t);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f39555a.mo4475a(th);
            }
        }

        public TimeoutMainObserver(SingleObserver<? super T> singleObserver, SingleSource<? extends T> singleSource, long j, TimeUnit timeUnit) {
            this.f39549a = singleObserver;
            this.f39552d = singleSource;
            this.f39553e = j;
            this.f39554f = timeUnit;
            if (singleSource != null) {
                this.f39551c = new TimeoutFallbackObserver<>(singleObserver);
            } else {
                this.f39551c = null;
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper && compareAndSet(disposable, disposableHelper)) {
                DisposableHelper.m5617a(this.f39550b);
                this.f39549a.mo4472c(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper && compareAndSet(disposable, disposableHelper)) {
                if (disposable != null) {
                    disposable.mo124a();
                }
                SingleSource<? extends T> singleSource = this.f39552d;
                if (singleSource == null) {
                    this.f39549a.mo4475a(new TimeoutException(ExceptionHelper.m4677a(this.f39553e, this.f39554f)));
                    return;
                }
                this.f39552d = null;
                singleSource.mo5655a(this.f39551c);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || !compareAndSet(disposable, disposableHelper)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            DisposableHelper.m5617a(this.f39550b);
            this.f39549a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            DisposableHelper.m5617a(this.f39550b);
            TimeoutFallbackObserver<T> timeoutFallbackObserver = this.f39551c;
            if (timeoutFallbackObserver != null) {
                DisposableHelper.m5617a(timeoutFallbackObserver);
            }
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        TimeoutMainObserver timeoutMainObserver = new TimeoutMainObserver(singleObserver, this.f39548e, this.f39545b, this.f39546c);
        singleObserver.mo4477a(timeoutMainObserver);
        DisposableHelper.m5616a(timeoutMainObserver.f39550b, this.f39547d.mo4750a(timeoutMainObserver, this.f39545b, this.f39546c));
        this.f39544a.mo5655a(timeoutMainObserver);
    }
}
