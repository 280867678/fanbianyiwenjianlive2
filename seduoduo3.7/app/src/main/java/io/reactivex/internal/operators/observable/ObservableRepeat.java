package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableRepeat<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38658b;

    /* loaded from: classes2.dex */
    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38659a;

        /* renamed from: b */
        public final SequentialDisposable f38660b;

        /* renamed from: c */
        public final ObservableSource<? extends T> f38661c;

        /* renamed from: d */
        public long f38662d;

        public RepeatObserver(Observer<? super T> observer, long j, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.f38659a = observer;
            this.f38660b = sequentialDisposable;
            this.f38661c = observableSource;
            this.f38662d = j;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38660b.m5600a(disposable);
        }

        /* renamed from: b */
        public void m4992b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f38660b.mo123d()) {
                    this.f38661c.mo4970a(this);
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            long j = this.f38662d;
            if (j != Long.MAX_VALUE) {
                this.f38662d = j - 1;
            }
            if (j != 0) {
                m4992b();
            } else {
                this.f38659a.mo115c();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38659a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38659a.mo117a(th);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo119a((Disposable) sequentialDisposable);
        long j = this.f38658b;
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j - 1;
        }
        new RepeatObserver(observer, j2, sequentialDisposable, this.f37911a).m4992b();
    }
}
