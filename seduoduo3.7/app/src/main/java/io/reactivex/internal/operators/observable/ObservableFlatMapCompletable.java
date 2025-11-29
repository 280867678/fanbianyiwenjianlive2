package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableFlatMapCompletable<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super T, ? extends CompletableSource> f38321b;

    /* renamed from: c */
    public final boolean f38322c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new FlatMapCompletableMainObserver(observer, this.f38321b, this.f38322c));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapCompletableMainObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38323a;

        /* renamed from: c */
        public final Function<? super T, ? extends CompletableSource> f38325c;

        /* renamed from: d */
        public final boolean f38326d;

        /* renamed from: f */
        public Disposable f38328f;

        /* renamed from: g */
        public volatile boolean f38329g;

        /* renamed from: b */
        public final AtomicThrowable f38324b = new AtomicThrowable();

        /* renamed from: e */
        public final CompositeDisposable f38327e = new CompositeDisposable();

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
                FlatMapCompletableMainObserver.this.m5068a(this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                FlatMapCompletableMainObserver.this.m5067a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public FlatMapCompletableMainObserver(Observer<? super T> observer, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.f38323a = observer;
            this.f38325c = function;
            this.f38326d = z;
            lazySet(1);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return i & 2;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38328f, disposable)) {
                this.f38328f = disposable;
                this.f38323a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (decrementAndGet() == 0) {
                Throwable b = this.f38324b.m4695b();
                if (b != null) {
                    this.f38323a.mo117a(b);
                } else {
                    this.f38323a.mo115c();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38328f.mo123d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            return null;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            try {
                CompletableSource apply = this.f38325c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = apply;
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.f38329g && this.f38327e.mo5602b(innerObserver)) {
                    completableSource.mo5750a(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38328f.mo124a();
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f38324b.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (!this.f38326d) {
                mo124a();
                if (getAndSet(0) > 0) {
                    this.f38323a.mo117a(this.f38324b.m4695b());
                }
            } else if (decrementAndGet() == 0) {
                this.f38323a.mo117a(this.f38324b.m4695b());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38329g = true;
            this.f38328f.mo124a();
            this.f38327e.mo124a();
        }

        /* renamed from: a */
        public void m5068a(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver) {
            this.f38327e.mo5601c(innerObserver);
            mo115c();
        }

        /* renamed from: a */
        public void m5067a(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver, Throwable th) {
            this.f38327e.mo5601c(innerObserver);
            mo117a(th);
        }
    }
}
