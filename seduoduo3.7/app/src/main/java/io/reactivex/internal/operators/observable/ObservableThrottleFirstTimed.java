package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableThrottleFirstTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38930b;

    /* renamed from: c */
    public final TimeUnit f38931c;

    /* renamed from: d */
    public final Scheduler f38932d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DebounceTimedObserver(new SerializedObserver(observer), this.f38930b, this.f38931c, this.f38932d.mo4526b()));
    }

    /* loaded from: classes2.dex */
    static final class DebounceTimedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super T> f38933a;

        /* renamed from: b */
        public final long f38934b;

        /* renamed from: c */
        public final TimeUnit f38935c;

        /* renamed from: d */
        public final Scheduler.Worker f38936d;

        /* renamed from: e */
        public Disposable f38937e;

        /* renamed from: f */
        public volatile boolean f38938f;

        /* renamed from: g */
        public boolean f38939g;

        public DebounceTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f38933a = observer;
            this.f38934b = j;
            this.f38935c = timeUnit;
            this.f38936d = worker;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38937e, disposable)) {
                this.f38937e = disposable;
                this.f38933a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38939g) {
                this.f38939g = true;
                this.f38933a.mo115c();
                this.f38936d.mo124a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38936d.mo123d();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38938f = false;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38938f && !this.f38939g) {
                this.f38938f = true;
                this.f38933a.mo118a((Observer<? super T>) t);
                Disposable disposable = get();
                if (disposable != null) {
                    disposable.mo124a();
                }
                DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f38936d.mo4524a(this, this.f38934b, this.f38935c));
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38939g) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38939g = true;
            this.f38933a.mo117a(th);
            this.f38936d.mo124a();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38937e.mo124a();
            this.f38936d.mo124a();
        }
    }
}
