package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableRetryPredicate<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Predicate<? super Throwable> f38719b;

    /* renamed from: c */
    public final long f38720c;

    /* loaded from: classes2.dex */
    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38721a;

        /* renamed from: b */
        public final SequentialDisposable f38722b;

        /* renamed from: c */
        public final ObservableSource<? extends T> f38723c;

        /* renamed from: d */
        public final Predicate<? super Throwable> f38724d;

        /* renamed from: e */
        public long f38725e;

        public RepeatObserver(Observer<? super T> observer, long j, Predicate<? super Throwable> predicate, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.f38721a = observer;
            this.f38722b = sequentialDisposable;
            this.f38723c = observableSource;
            this.f38724d = predicate;
            this.f38725e = j;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38722b.m5600a(disposable);
        }

        /* renamed from: b */
        public void m4959b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f38722b.mo123d()) {
                    this.f38723c.mo4970a(this);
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
            this.f38721a.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38721a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            long j = this.f38725e;
            if (j != Long.MAX_VALUE) {
                this.f38725e = j - 1;
            }
            if (j == 0) {
                this.f38721a.mo117a(th);
                return;
            }
            try {
                if (!this.f38724d.test(th)) {
                    this.f38721a.mo117a(th);
                } else {
                    m4959b();
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f38721a.mo117a((Throwable) new CompositeException(th, th2));
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo119a((Disposable) sequentialDisposable);
        new RepeatObserver(observer, this.f38720c, this.f38719b, sequentialDisposable, this.f37911a).m4959b();
    }
}
