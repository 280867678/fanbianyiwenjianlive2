package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableDebounce<T, U> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super T, ? extends ObservableSource<U>> f38181b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DebounceObserver(new SerializedObserver(observer), this.f38181b));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DebounceObserver<T, U> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38182a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<U>> f38183b;

        /* renamed from: c */
        public Disposable f38184c;

        /* renamed from: d */
        public final AtomicReference<Disposable> f38185d = new AtomicReference<>();

        /* renamed from: e */
        public volatile long f38186e;

        /* renamed from: f */
        public boolean f38187f;

        public DebounceObserver(Observer<? super T> observer, Function<? super T, ? extends ObservableSource<U>> function) {
            this.f38182a = observer;
            this.f38183b = function;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38184c, disposable)) {
                this.f38184c = disposable;
                this.f38182a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38187f) {
                this.f38187f = true;
                Disposable disposable = this.f38185d.get();
                if (disposable != DisposableHelper.DISPOSED) {
                    ((DebounceInnerObserver) disposable).m5082g();
                    DisposableHelper.m5617a(this.f38185d);
                    this.f38182a.mo115c();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38184c.mo123d();
        }

        /* loaded from: classes2.dex */
        static final class DebounceInnerObserver<T, U> extends DisposableObserver<U> {

            /* renamed from: b */
            public final DebounceObserver<T, U> f38188b;

            /* renamed from: c */
            public final long f38189c;

            /* renamed from: d */
            public final T f38190d;

            /* renamed from: e */
            public boolean f38191e;

            /* renamed from: f */
            public final AtomicBoolean f38192f = new AtomicBoolean();

            public DebounceInnerObserver(DebounceObserver<T, U> debounceObserver, long j, T t) {
                this.f38188b = debounceObserver;
                this.f38189c = j;
                this.f38190d = t;
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(U u) {
                if (!this.f38191e) {
                    this.f38191e = true;
                    mo124a();
                    m5082g();
                }
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                if (!this.f38191e) {
                    this.f38191e = true;
                    m5082g();
                }
            }

            /* renamed from: g */
            public void m5082g() {
                if (this.f38192f.compareAndSet(false, true)) {
                    this.f38188b.m5083a(this.f38189c, this.f38190d);
                }
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                if (this.f38191e) {
                    RxJavaPlugins.m4582b(th);
                    return;
                }
                this.f38191e = true;
                this.f38188b.mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38187f) {
                long j = this.f38186e + 1;
                this.f38186e = j;
                Disposable disposable = this.f38185d.get();
                if (disposable != null) {
                    disposable.mo124a();
                }
                try {
                    ObservableSource<U> apply = this.f38183b.apply(t);
                    ObjectHelper.m5573a(apply, "The ObservableSource supplied is null");
                    ObservableSource<U> observableSource = apply;
                    DebounceInnerObserver debounceInnerObserver = new DebounceInnerObserver(this, j, t);
                    if (this.f38185d.compareAndSet(disposable, debounceInnerObserver)) {
                        observableSource.mo4970a(debounceInnerObserver);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    mo124a();
                    this.f38182a.mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            DisposableHelper.m5617a(this.f38185d);
            this.f38182a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38184c.mo124a();
            DisposableHelper.m5617a(this.f38185d);
        }

        /* renamed from: a */
        public void m5083a(long j, T t) {
            if (j == this.f38186e) {
                this.f38182a.mo118a((Observer<? super T>) t);
            }
        }
    }
}
