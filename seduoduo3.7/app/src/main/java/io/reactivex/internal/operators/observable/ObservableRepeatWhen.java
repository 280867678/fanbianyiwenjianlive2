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
public final class ObservableRepeatWhen<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super Observable<Object>, ? extends ObservableSource<?>> f38668b;

    /* loaded from: classes2.dex */
    static final class RepeatWhenObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38669a;

        /* renamed from: d */
        public final Subject<Object> f38672d;

        /* renamed from: g */
        public final ObservableSource<T> f38675g;

        /* renamed from: h */
        public volatile boolean f38676h;

        /* renamed from: b */
        public final AtomicInteger f38670b = new AtomicInteger();

        /* renamed from: c */
        public final AtomicThrowable f38671c = new AtomicThrowable();

        /* renamed from: e */
        public final RepeatWhenObserver<T>.InnerRepeatObserver f38673e = new InnerRepeatObserver();

        /* renamed from: f */
        public final AtomicReference<Disposable> f38674f = new AtomicReference<>();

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
                RepeatWhenObserver.this.m4990b();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(Object obj) {
                RepeatWhenObserver.this.m4988e();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                RepeatWhenObserver.this.m4989b(th);
            }
        }

        public RepeatWhenObserver(Observer<? super T> observer, Subject<Object> subject, ObservableSource<T> observableSource) {
            this.f38669a = observer;
            this.f38672d = subject;
            this.f38675g = observableSource;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38674f, disposable);
        }

        /* renamed from: b */
        public void m4989b(Throwable th) {
            DisposableHelper.m5617a(this.f38674f);
            HalfSerializer.m4671a((Observer<?>) this.f38669a, th, (AtomicInteger) this, this.f38671c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            DisposableHelper.m5616a(this.f38674f, (Disposable) null);
            this.f38676h = false;
            this.f38672d.mo118a((Subject<Object>) 0);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38674f.get());
        }

        /* renamed from: e */
        public void m4988e() {
            m4987f();
        }

        /* renamed from: f */
        public void m4987f() {
            if (this.f38670b.getAndIncrement() == 0) {
                while (!mo123d()) {
                    if (!this.f38676h) {
                        this.f38676h = true;
                        this.f38675g.mo4970a(this);
                    }
                    if (this.f38670b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            HalfSerializer.m4672a(this.f38669a, t, this, this.f38671c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            DisposableHelper.m5617a(this.f38673e);
            HalfSerializer.m4671a((Observer<?>) this.f38669a, th, (AtomicInteger) this, this.f38671c);
        }

        /* renamed from: b */
        public void m4990b() {
            DisposableHelper.m5617a(this.f38674f);
            HalfSerializer.m4670a(this.f38669a, this, this.f38671c);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38674f);
            DisposableHelper.m5617a(this.f38673e);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        Subject<T> k = PublishSubject.m4493l().m4471k();
        try {
            ObservableSource<?> apply = this.f38668b.apply(k);
            ObjectHelper.m5573a(apply, "The handler returned a null ObservableSource");
            ObservableSource<?> observableSource = apply;
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(observer, k, this.f37911a);
            observer.mo119a((Disposable) repeatWhenObserver);
            observableSource.mo4970a(repeatWhenObserver.f38673e);
            repeatWhenObserver.m4987f();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
        }
    }
}
