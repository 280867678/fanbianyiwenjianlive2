package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableDebounceTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38193b;

    /* renamed from: c */
    public final TimeUnit f38194c;

    /* renamed from: d */
    public final Scheduler f38195d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {

        /* renamed from: a */
        public final T f38196a;

        /* renamed from: b */
        public final long f38197b;

        /* renamed from: c */
        public final DebounceTimedObserver<T> f38198c;

        /* renamed from: d */
        public final AtomicBoolean f38199d = new AtomicBoolean();

        public DebounceEmitter(T t, long j, DebounceTimedObserver<T> debounceTimedObserver) {
            this.f38196a = t;
            this.f38197b = j;
            this.f38198c = debounceTimedObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f38199d.compareAndSet(false, true)) {
                this.f38198c.m5080a(this.f38197b, this.f38196a, this);
            }
        }

        /* renamed from: a */
        public void m5081a(Disposable disposable) {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DebounceTimedObserver(new SerializedObserver(observer), this.f38193b, this.f38194c, this.f38195d.mo4526b()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DebounceTimedObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38200a;

        /* renamed from: b */
        public final long f38201b;

        /* renamed from: c */
        public final TimeUnit f38202c;

        /* renamed from: d */
        public final Scheduler.Worker f38203d;

        /* renamed from: e */
        public Disposable f38204e;

        /* renamed from: f */
        public Disposable f38205f;

        /* renamed from: g */
        public volatile long f38206g;

        /* renamed from: h */
        public boolean f38207h;

        public DebounceTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f38200a = observer;
            this.f38201b = j;
            this.f38202c = timeUnit;
            this.f38203d = worker;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38204e, disposable)) {
                this.f38204e = disposable;
                this.f38200a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38207h) {
                this.f38207h = true;
                Disposable disposable = this.f38205f;
                if (disposable != null) {
                    disposable.mo124a();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) disposable;
                if (debounceEmitter != null) {
                    debounceEmitter.run();
                }
                this.f38200a.mo115c();
                this.f38203d.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38203d.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38207h) {
                long j = this.f38206g + 1;
                this.f38206g = j;
                Disposable disposable = this.f38205f;
                if (disposable != null) {
                    disposable.mo124a();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
                this.f38205f = debounceEmitter;
                debounceEmitter.m5081a(this.f38203d.mo4524a(debounceEmitter, this.f38201b, this.f38202c));
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38207h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            Disposable disposable = this.f38205f;
            if (disposable != null) {
                disposable.mo124a();
            }
            this.f38207h = true;
            this.f38200a.mo117a(th);
            this.f38203d.mo124a();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38204e.mo124a();
            this.f38203d.mo124a();
        }

        /* renamed from: a */
        public void m5080a(long j, T t, DebounceEmitter<T> debounceEmitter) {
            if (j == this.f38206g) {
                this.f38200a.mo118a((Observer<? super T>) t);
                debounceEmitter.mo124a();
            }
        }
    }
}
