package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableTimeout<T, U, V> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final ObservableSource<U> f38963b;

    /* renamed from: c */
    public final Function<? super T, ? extends ObservableSource<V>> f38964c;

    /* renamed from: d */
    public final ObservableSource<? extends T> f38965d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimeoutConsumer extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* renamed from: a */
        public final TimeoutSelectorSupport f38966a;

        /* renamed from: b */
        public final long f38967b;

        public TimeoutConsumer(long j, TimeoutSelectorSupport timeoutSelectorSupport) {
            this.f38967b = j;
            this.f38966a = timeoutSelectorSupport;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper) {
                lazySet(disposableHelper);
                this.f38966a.mo4919a(this.f38967b);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            Disposable disposable = (Disposable) get();
            if (disposable != DisposableHelper.DISPOSED) {
                disposable.mo124a();
                lazySet(DisposableHelper.DISPOSED);
                this.f38966a.mo4919a(this.f38967b);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper) {
                lazySet(disposableHelper);
                this.f38966a.mo4922a(this.f38967b, th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSelectorSupport {

        /* renamed from: a */
        public final Observer<? super T> f38968a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<?>> f38969b;

        /* renamed from: c */
        public final SequentialDisposable f38970c = new SequentialDisposable();

        /* renamed from: d */
        public final AtomicLong f38971d = new AtomicLong();

        /* renamed from: e */
        public final AtomicReference<Disposable> f38972e = new AtomicReference<>();

        /* renamed from: f */
        public ObservableSource<? extends T> f38973f;

        public TimeoutFallbackObserver(Observer<? super T> observer, Function<? super T, ? extends ObservableSource<?>> function, ObservableSource<? extends T> observableSource) {
            this.f38968a = observer;
            this.f38969b = function;
            this.f38973f = observableSource;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38972e, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (this.f38971d.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38970c.mo124a();
                this.f38968a.mo115c();
                this.f38970c.mo124a();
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
            long j = this.f38971d.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.f38971d.compareAndSet(j, j2)) {
                    Disposable disposable = this.f38970c.get();
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    this.f38968a.mo118a((Observer<? super T>) t);
                    try {
                        ObservableSource<?> apply = this.f38969b.apply(t);
                        ObjectHelper.m5573a(apply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        ObservableSource<?> observableSource = apply;
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (this.f38970c.m5600a(timeoutConsumer)) {
                            observableSource.mo4970a(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f38972e.get().mo124a();
                        this.f38971d.getAndSet(Long.MAX_VALUE);
                        this.f38968a.mo117a(th);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m4924a(ObservableSource<?> observableSource) {
            if (observableSource != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f38970c.m5600a(timeoutConsumer)) {
                    observableSource.mo4970a(timeoutConsumer);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38971d.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38970c.mo124a();
                this.f38968a.mo117a(th);
                this.f38970c.mo124a();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo4919a(long j) {
            if (this.f38971d.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.m5617a(this.f38972e);
                ObservableSource<? extends T> observableSource = this.f38973f;
                this.f38973f = null;
                observableSource.mo4970a(new ObservableTimeoutTimed.FallbackObserver(this.f38968a, this));
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.TimeoutSelectorSupport
        /* renamed from: a */
        public void mo4922a(long j, Throwable th) {
            if (this.f38971d.compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
                this.f38968a.mo117a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38972e);
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            this.f38970c.mo124a();
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSelectorSupport {

        /* renamed from: a */
        public final Observer<? super T> f38974a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<?>> f38975b;

        /* renamed from: c */
        public final SequentialDisposable f38976c = new SequentialDisposable();

        /* renamed from: d */
        public final AtomicReference<Disposable> f38977d = new AtomicReference<>();

        public TimeoutObserver(Observer<? super T> observer, Function<? super T, ? extends ObservableSource<?>> function) {
            this.f38974a = observer;
            this.f38975b = function;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38977d, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38976c.mo124a();
                this.f38974a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38977d.get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    Disposable disposable = this.f38976c.get();
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    this.f38974a.mo118a((Observer<? super T>) t);
                    try {
                        ObservableSource<?> apply = this.f38975b.apply(t);
                        ObjectHelper.m5573a(apply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        ObservableSource<?> observableSource = apply;
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (this.f38976c.m5600a(timeoutConsumer)) {
                            observableSource.mo4970a(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f38977d.get().mo124a();
                        getAndSet(Long.MAX_VALUE);
                        this.f38974a.mo117a(th);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m4923a(ObservableSource<?> observableSource) {
            if (observableSource != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f38976c.m5600a(timeoutConsumer)) {
                    observableSource.mo4970a(timeoutConsumer);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f38976c.mo124a();
                this.f38974a.mo117a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo4919a(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.m5617a(this.f38977d);
                this.f38974a.mo117a((Throwable) new TimeoutException());
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableTimeout.TimeoutSelectorSupport
        /* renamed from: a */
        public void mo4922a(long j, Throwable th) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                DisposableHelper.m5617a(this.f38977d);
                this.f38974a.mo117a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38977d);
            this.f38976c.mo124a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface TimeoutSelectorSupport extends ObservableTimeoutTimed.TimeoutSupport {
        /* renamed from: a */
        void mo4922a(long j, Throwable th);
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        ObservableSource<? extends T> observableSource = this.f38965d;
        if (observableSource == null) {
            TimeoutObserver timeoutObserver = new TimeoutObserver(observer, this.f38964c);
            observer.mo119a((Disposable) timeoutObserver);
            timeoutObserver.m4923a((ObservableSource<?>) this.f38963b);
            this.f37911a.mo4970a(timeoutObserver);
            return;
        }
        TimeoutFallbackObserver timeoutFallbackObserver = new TimeoutFallbackObserver(observer, this.f38964c, observableSource);
        observer.mo119a((Disposable) timeoutFallbackObserver);
        timeoutFallbackObserver.m4924a((ObservableSource<?>) this.f38963b);
        this.f37911a.mo4970a(timeoutFallbackObserver);
    }
}
