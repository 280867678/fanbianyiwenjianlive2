package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableRetryWhen<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super Observable<Throwable>, ? extends ObservableSource<?>> f38726b;

    /* loaded from: classes2.dex */
    static final class RepeatWhenObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38727a;

        /* renamed from: d */
        public final Subject<Throwable> f38730d;

        /* renamed from: g */
        public final ObservableSource<T> f38733g;

        /* renamed from: h */
        public volatile boolean f38734h;

        /* renamed from: b */
        public final AtomicInteger f38728b = new AtomicInteger();

        /* renamed from: c */
        public final AtomicThrowable f38729c = new AtomicThrowable();

        /* renamed from: e */
        public final RepeatWhenObserver<T>.InnerRepeatObserver f38731e = new InnerRepeatObserver();

        /* renamed from: f */
        public final AtomicReference<Disposable> f38732f = new AtomicReference<>();

        /* loaded from: classes2.dex */
        final class InnerRepeatObserver extends AtomicReference<Disposable> implements Observer<Object> {
            public InnerRepeatObserver() {
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                RepeatWhenObserver.this.m4958b();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(Object obj) {
                RepeatWhenObserver.this.m4956e();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                RepeatWhenObserver.this.m4957b(th);
            }
        }

        public RepeatWhenObserver(Observer<? super T> observer, Subject<Throwable> subject, ObservableSource<T> observableSource) {
            this.f38727a = observer;
            this.f38730d = subject;
            this.f38733g = observableSource;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5616a(this.f38732f, disposable);
        }

        /* renamed from: b */
        public void m4957b(Throwable th) {
            DisposableHelper.m5617a(this.f38732f);
            HalfSerializer.m4671a((Observer<?>) this.f38727a, th, (AtomicInteger) this, this.f38729c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            DisposableHelper.m5617a(this.f38731e);
            HalfSerializer.m4670a(this.f38727a, this, this.f38729c);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38732f.get());
        }

        /* renamed from: e */
        public void m4956e() {
            m4955f();
        }

        /* renamed from: f */
        public void m4955f() {
            if (this.f38728b.getAndIncrement() == 0) {
                while (!mo123d()) {
                    if (!this.f38734h) {
                        this.f38734h = true;
                        this.f38733g.mo4970a(this);
                    }
                    if (this.f38728b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            HalfSerializer.m4672a(this.f38727a, t, this, this.f38729c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            DisposableHelper.m5616a(this.f38732f, (Disposable) null);
            this.f38734h = false;
            this.f38730d.mo118a((Subject<Throwable>) th);
        }

        /* renamed from: b */
        public void m4958b() {
            DisposableHelper.m5617a(this.f38732f);
            HalfSerializer.m4670a(this.f38727a, this, this.f38729c);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38732f);
            DisposableHelper.m5617a(this.f38731e);
        }
    }

    public ObservableRetryWhen(ObservableSource<T> observableSource, Function<? super Observable<Throwable>, ? extends ObservableSource<?>> function) {
        super(observableSource);
        this.f38726b = function;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        Subject<T> k = PublishSubject.m4493l().m4471k();
        try {
            ObservableSource<?> apply = this.f38726b.apply(k);
            ObjectHelper.m5573a(apply, "The handler returned a null ObservableSource");
            ObservableSource<?> observableSource = apply;
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(observer, k, this.f37911a);
            observer.mo119a((Disposable) repeatWhenObserver);
            observableSource.mo4970a(repeatWhenObserver.f38731e);
            repeatWhenObserver.m4955f();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
        }
    }
}
