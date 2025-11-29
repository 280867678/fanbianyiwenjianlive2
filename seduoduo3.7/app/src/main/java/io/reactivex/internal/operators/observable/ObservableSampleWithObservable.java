package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableSampleWithObservable<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final ObservableSource<?> f38746b;

    /* renamed from: c */
    public final boolean f38747c;

    /* loaded from: classes2.dex */
    static final class SampleMainEmitLast<T> extends SampleMainObserver<T> {

        /* renamed from: e */
        public final AtomicInteger f38748e = new AtomicInteger();

        /* renamed from: f */
        public volatile boolean f38749f;

        public SampleMainEmitLast(Observer<? super T> observer, ObservableSource<?> observableSource) {
            super(observer, observableSource);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* renamed from: e */
        public void mo4948e() {
            this.f38749f = true;
            if (this.f38748e.getAndIncrement() == 0) {
                m4947f();
                this.f38750a.mo115c();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* renamed from: g */
        public void mo4946g() {
            if (this.f38748e.getAndIncrement() == 0) {
                do {
                    boolean z = this.f38749f;
                    m4947f();
                    if (z) {
                        this.f38750a.mo115c();
                        return;
                    }
                } while (this.f38748e.decrementAndGet() != 0);
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class SampleMainNoLast<T> extends SampleMainObserver<T> {
        public SampleMainNoLast(Observer<? super T> observer, ObservableSource<?> observableSource) {
            super(observer, observableSource);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* renamed from: e */
        public void mo4948e() {
            this.f38750a.mo115c();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* renamed from: g */
        public void mo4946g() {
            m4947f();
        }
    }

    /* loaded from: classes2.dex */
    static abstract class SampleMainObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38750a;

        /* renamed from: b */
        public final ObservableSource<?> f38751b;

        /* renamed from: c */
        public final AtomicReference<Disposable> f38752c = new AtomicReference<>();

        /* renamed from: d */
        public Disposable f38753d;

        public SampleMainObserver(Observer<? super T> observer, ObservableSource<?> observableSource) {
            this.f38750a = observer;
            this.f38751b = observableSource;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38753d, disposable)) {
                this.f38753d = disposable;
                this.f38750a.mo119a((Disposable) this);
                if (this.f38752c.get() == null) {
                    this.f38751b.mo4970a(new SamplerObserver(this));
                }
            }
        }

        /* renamed from: b */
        public boolean m4950b(Disposable disposable) {
            return DisposableHelper.m5613c(this.f38752c, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            DisposableHelper.m5617a(this.f38752c);
            mo4948e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38752c.get() == DisposableHelper.DISPOSED;
        }

        /* renamed from: e */
        public abstract void mo4948e();

        /* renamed from: f */
        public void m4947f() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f38750a.mo118a((Observer<? super T>) andSet);
            }
        }

        /* renamed from: g */
        public abstract void mo4946g();

        /* renamed from: b */
        public void m4949b(Throwable th) {
            this.f38753d.mo124a();
            this.f38750a.mo117a(th);
        }

        /* renamed from: b */
        public void m4951b() {
            this.f38753d.mo124a();
            mo4948e();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            lazySet(t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            DisposableHelper.m5617a(this.f38752c);
            this.f38750a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38752c);
            this.f38753d.mo124a();
        }
    }

    /* loaded from: classes2.dex */
    static final class SamplerObserver<T> implements Observer<Object> {

        /* renamed from: a */
        public final SampleMainObserver<T> f38754a;

        public SamplerObserver(SampleMainObserver<T> sampleMainObserver) {
            this.f38754a = sampleMainObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38754a.m4950b(disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38754a.m4951b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            this.f38754a.mo4946g();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38754a.m4949b(th);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.f38747c) {
            this.f37911a.mo4970a(new SampleMainEmitLast(serializedObserver, this.f38746b));
        } else {
            this.f37911a.mo4970a(new SampleMainNoLast(serializedObserver, this.f38746b));
        }
    }
}
