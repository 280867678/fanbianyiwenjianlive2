package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ObservableDelay<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38209b;

    /* renamed from: c */
    public final TimeUnit f38210c;

    /* renamed from: d */
    public final Scheduler f38211d;

    /* renamed from: e */
    public final boolean f38212e;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DelayObserver(this.f38212e ? observer : new SerializedObserver(observer), this.f38209b, this.f38210c, this.f38211d.mo4526b(), this.f38212e));
    }

    /* loaded from: classes2.dex */
    static final class DelayObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38213a;

        /* renamed from: b */
        public final long f38214b;

        /* renamed from: c */
        public final TimeUnit f38215c;

        /* renamed from: d */
        public final Scheduler.Worker f38216d;

        /* renamed from: e */
        public final boolean f38217e;

        /* renamed from: f */
        public Disposable f38218f;

        /* loaded from: classes2.dex */
        final class OnComplete implements Runnable {
            public OnComplete() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelayObserver.this.f38213a.mo115c();
                } finally {
                    DelayObserver.this.f38216d.mo124a();
                }
            }
        }

        /* loaded from: classes2.dex */
        final class OnError implements Runnable {

            /* renamed from: a */
            public final Throwable f38219a;

            public OnError(Throwable th) {
                this.f38219a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelayObserver.this.f38213a.mo117a(this.f38219a);
                } finally {
                    DelayObserver.this.f38216d.mo124a();
                }
            }
        }

        /* loaded from: classes2.dex */
        final class OnNext implements Runnable {

            /* renamed from: a */
            public final T f38220a;

            public OnNext(T t) {
                this.f38220a = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                DelayObserver.this.f38213a.mo118a((Observer<? super T>) ((T) this.f38220a));
            }
        }

        public DelayObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.f38213a = observer;
            this.f38214b = j;
            this.f38215c = timeUnit;
            this.f38216d = worker;
            this.f38217e = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38218f, disposable)) {
                this.f38218f = disposable;
                this.f38213a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38216d.mo4524a(new OnComplete(), this.f38214b, this.f38215c);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38216d.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38216d.mo4524a(new OnNext(t), this.f38214b, this.f38215c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38216d.mo4524a(new OnError(th), this.f38217e ? this.f38214b : 0L, this.f38215c);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38218f.mo124a();
            this.f38216d.mo124a();
        }
    }
}
