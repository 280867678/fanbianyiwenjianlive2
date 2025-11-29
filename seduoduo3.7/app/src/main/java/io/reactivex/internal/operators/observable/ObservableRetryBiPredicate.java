package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableRetryBiPredicate<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final BiPredicate<? super Integer, ? super Throwable> f38713b;

    /* loaded from: classes2.dex */
    static final class RetryBiObserver<T> extends AtomicInteger implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38714a;

        /* renamed from: b */
        public final SequentialDisposable f38715b;

        /* renamed from: c */
        public final ObservableSource<? extends T> f38716c;

        /* renamed from: d */
        public final BiPredicate<? super Integer, ? super Throwable> f38717d;

        /* renamed from: e */
        public int f38718e;

        public RetryBiObserver(Observer<? super T> observer, BiPredicate<? super Integer, ? super Throwable> biPredicate, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.f38714a = observer;
            this.f38715b = sequentialDisposable;
            this.f38716c = observableSource;
            this.f38717d = biPredicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38715b.m5600a(disposable);
        }

        /* renamed from: b */
        public void m4960b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f38715b.mo123d()) {
                    this.f38716c.mo4970a(this);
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
            this.f38714a.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38714a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            try {
                BiPredicate<? super Integer, ? super Throwable> biPredicate = this.f38717d;
                int i = this.f38718e + 1;
                this.f38718e = i;
                if (!biPredicate.test(Integer.valueOf(i), th)) {
                    this.f38714a.mo117a(th);
                } else {
                    m4960b();
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f38714a.mo117a((Throwable) new CompositeException(th, th2));
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo119a((Disposable) sequentialDisposable);
        new RetryBiObserver(observer, this.f38713b, sequentialDisposable, this.f37911a).m4960b();
    }
}
