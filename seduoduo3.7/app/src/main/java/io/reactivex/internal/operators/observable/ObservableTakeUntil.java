package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableTakeUntil<T, U> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final ObservableSource<? extends U> f38915b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(observer);
        observer.mo119a((Disposable) takeUntilMainObserver);
        this.f38915b.mo4970a(takeUntilMainObserver.f38918c);
        this.f37911a.mo4970a(takeUntilMainObserver);
    }

    /* loaded from: classes2.dex */
    static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38916a;

        /* renamed from: b */
        public final AtomicReference<Disposable> f38917b = new AtomicReference<>();

        /* renamed from: c */
        public final TakeUntilMainObserver<T, U>.OtherObserver f38918c = new OtherObserver();

        /* renamed from: d */
        public final AtomicThrowable f38919d = new AtomicThrowable();

        /* loaded from: classes2.dex */
        final class OtherObserver extends AtomicReference<Disposable> implements Observer<U> {
            public OtherObserver() {
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                TakeUntilMainObserver.this.m4927b();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(U u) {
                DisposableHelper.m5617a(this);
                TakeUntilMainObserver.this.m4927b();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                TakeUntilMainObserver.this.m4926b(th);
            }
        }

        public TakeUntilMainObserver(Observer<? super T> observer) {
            this.f38916a = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38917b);
            DisposableHelper.m5617a(this.f38918c);
        }

        /* renamed from: b */
        public void m4926b(Throwable th) {
            DisposableHelper.m5617a(this.f38917b);
            HalfSerializer.m4671a((Observer<?>) this.f38916a, th, (AtomicInteger) this, this.f38919d);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            DisposableHelper.m5617a(this.f38918c);
            HalfSerializer.m4670a(this.f38916a, this, this.f38919d);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38917b.get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38917b, disposable);
        }

        /* renamed from: b */
        public void m4927b() {
            DisposableHelper.m5617a(this.f38917b);
            HalfSerializer.m4670a(this.f38916a, this, this.f38919d);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            HalfSerializer.m4672a(this.f38916a, t, this, this.f38919d);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            DisposableHelper.m5617a(this.f38918c);
            HalfSerializer.m4671a((Observer<?>) this.f38916a, th, (AtomicInteger) this, this.f38919d);
        }
    }
}
