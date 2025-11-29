package io.reactivex.internal.operators.observable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableFlatMapCompletableCompletable<T> extends Completable implements FuseToObservable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38330a;

    /* renamed from: b */
    public final Function<? super T, ? extends CompletableSource> f38331b;

    /* renamed from: c */
    public final boolean f38332c;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f38330a.mo4970a(new FlatMapCompletableMainObserver(completableObserver, this.f38331b, this.f38332c));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements Disposable, Observer<T> {

        /* renamed from: a */
        public final CompletableObserver f38333a;

        /* renamed from: c */
        public final Function<? super T, ? extends CompletableSource> f38335c;

        /* renamed from: d */
        public final boolean f38336d;

        /* renamed from: f */
        public Disposable f38338f;

        /* renamed from: g */
        public volatile boolean f38339g;

        /* renamed from: b */
        public final AtomicThrowable f38334b = new AtomicThrowable();

        /* renamed from: e */
        public final CompositeDisposable f38337e = new CompositeDisposable();

        /* loaded from: classes2.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            public InnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                FlatMapCompletableMainObserver.this.m5066a(this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                FlatMapCompletableMainObserver.this.m5065a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public FlatMapCompletableMainObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.f38333a = completableObserver;
            this.f38335c = function;
            this.f38336d = z;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38338f, disposable)) {
                this.f38338f = disposable;
                this.f38333a.mo4508a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (decrementAndGet() == 0) {
                Throwable b = this.f38334b.m4695b();
                if (b != null) {
                    this.f38333a.mo4506a(b);
                } else {
                    this.f38333a.mo4503c();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38338f.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            try {
                CompletableSource apply = this.f38335c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = apply;
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.f38339g && this.f38337e.mo5602b(innerObserver)) {
                    completableSource.mo5750a(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38338f.mo124a();
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f38334b.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (!this.f38336d) {
                mo124a();
                if (getAndSet(0) > 0) {
                    this.f38333a.mo4506a(this.f38334b.m4695b());
                }
            } else if (decrementAndGet() == 0) {
                this.f38333a.mo4506a(this.f38334b.m4695b());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38339g = true;
            this.f38338f.mo124a();
            this.f38337e.mo124a();
        }

        /* renamed from: a */
        public void m5066a(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver) {
            this.f38337e.mo5601c(innerObserver);
            mo115c();
        }

        /* renamed from: a */
        public void m5065a(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver, Throwable th) {
            this.f38337e.mo5601c(innerObserver);
            mo117a(th);
        }
    }
}
