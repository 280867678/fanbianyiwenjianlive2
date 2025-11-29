package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableSampleTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38735b;

    /* renamed from: c */
    public final TimeUnit f38736c;

    /* renamed from: d */
    public final Scheduler f38737d;

    /* renamed from: e */
    public final boolean f38738e;

    /* loaded from: classes2.dex */
    static final class SampleTimedEmitLast<T> extends SampleTimedObserver<T> {

        /* renamed from: g */
        public final AtomicInteger f38739g = new AtomicInteger(1);

        public SampleTimedEmitLast(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, j, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        /* renamed from: e */
        public void mo4953e() {
            m4952f();
            if (this.f38739g.decrementAndGet() == 0) {
                this.f38740a.mo115c();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f38739g.incrementAndGet() == 2) {
                m4952f();
                if (this.f38739g.decrementAndGet() == 0) {
                    this.f38740a.mo115c();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class SampleTimedNoLast<T> extends SampleTimedObserver<T> {
        public SampleTimedNoLast(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, j, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        /* renamed from: e */
        public void mo4953e() {
            this.f38740a.mo115c();
        }

        @Override // java.lang.Runnable
        public void run() {
            m4952f();
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.f38738e) {
            this.f37911a.mo4970a(new SampleTimedEmitLast(serializedObserver, this.f38735b, this.f38736c, this.f38737d));
        } else {
            this.f37911a.mo4970a(new SampleTimedNoLast(serializedObserver, this.f38735b, this.f38736c, this.f38737d));
        }
    }

    /* loaded from: classes2.dex */
    static abstract class SampleTimedObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super T> f38740a;

        /* renamed from: b */
        public final long f38741b;

        /* renamed from: c */
        public final TimeUnit f38742c;

        /* renamed from: d */
        public final Scheduler f38743d;

        /* renamed from: e */
        public final AtomicReference<Disposable> f38744e = new AtomicReference<>();

        /* renamed from: f */
        public Disposable f38745f;

        public SampleTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.f38740a = observer;
            this.f38741b = j;
            this.f38742c = timeUnit;
            this.f38743d = scheduler;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38745f, disposable)) {
                this.f38745f = disposable;
                this.f38740a.mo119a((Disposable) this);
                Scheduler scheduler = this.f38743d;
                long j = this.f38741b;
                DisposableHelper.m5616a(this.f38744e, scheduler.mo4753a(this, j, j, this.f38742c));
            }
        }

        /* renamed from: b */
        public void m4954b() {
            DisposableHelper.m5617a(this.f38744e);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            m4954b();
            mo4953e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38745f.mo123d();
        }

        /* renamed from: e */
        public abstract void mo4953e();

        /* renamed from: f */
        public void m4952f() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f38740a.mo118a((Observer<? super T>) andSet);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            lazySet(t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            m4954b();
            this.f38740a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            m4954b();
            this.f38745f.mo124a();
        }
    }
}
