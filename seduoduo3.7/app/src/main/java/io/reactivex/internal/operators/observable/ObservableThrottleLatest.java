package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableThrottleLatest<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38940b;

    /* renamed from: c */
    public final TimeUnit f38941c;

    /* renamed from: d */
    public final Scheduler f38942d;

    /* renamed from: e */
    public final boolean f38943e;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new ThrottleLatestObserver(observer, this.f38940b, this.f38941c, this.f38942d.mo4526b(), this.f38943e));
    }

    /* loaded from: classes2.dex */
    static final class ThrottleLatestObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super T> f38944a;

        /* renamed from: b */
        public final long f38945b;

        /* renamed from: c */
        public final TimeUnit f38946c;

        /* renamed from: d */
        public final Scheduler.Worker f38947d;

        /* renamed from: e */
        public final boolean f38948e;

        /* renamed from: f */
        public final AtomicReference<T> f38949f = new AtomicReference<>();

        /* renamed from: g */
        public Disposable f38950g;

        /* renamed from: h */
        public volatile boolean f38951h;

        /* renamed from: i */
        public Throwable f38952i;

        /* renamed from: j */
        public volatile boolean f38953j;

        /* renamed from: k */
        public volatile boolean f38954k;

        /* renamed from: l */
        public boolean f38955l;

        public ThrottleLatestObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.f38944a = observer;
            this.f38945b = j;
            this.f38946c = timeUnit;
            this.f38947d = worker;
            this.f38948e = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38950g, disposable)) {
                this.f38950g = disposable;
                this.f38944a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m4925b() {
            if (getAndIncrement() == 0) {
                AtomicReference<T> atomicReference = this.f38949f;
                Observer<? super T> observer = this.f38944a;
                int i = 1;
                while (!this.f38953j) {
                    boolean z = this.f38951h;
                    if (!z || this.f38952i == null) {
                        boolean z2 = atomicReference.get() == null;
                        if (z) {
                            T andSet = atomicReference.getAndSet(null);
                            if (!z2 && this.f38948e) {
                                observer.mo118a((Observer<? super T>) andSet);
                            }
                            observer.mo115c();
                            this.f38947d.mo124a();
                            return;
                        }
                        if (z2) {
                            if (this.f38954k) {
                                this.f38955l = false;
                                this.f38954k = false;
                            }
                        } else if (!this.f38955l || this.f38954k) {
                            observer.mo118a((Observer<? super T>) atomicReference.getAndSet(null));
                            this.f38954k = false;
                            this.f38955l = true;
                            this.f38947d.mo4524a(this, this.f38945b, this.f38946c);
                        }
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        atomicReference.lazySet(null);
                        observer.mo117a(this.f38952i);
                        this.f38947d.mo124a();
                        return;
                    }
                }
                atomicReference.lazySet(null);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38951h = true;
            m4925b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38953j;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38954k = true;
            m4925b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38949f.set(t);
            m4925b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38952i = th;
            this.f38951h = true;
            m4925b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38953j = true;
            this.f38950g.mo124a();
            this.f38947d.mo124a();
            if (getAndIncrement() == 0) {
                this.f38949f.lazySet(null);
            }
        }
    }
}
