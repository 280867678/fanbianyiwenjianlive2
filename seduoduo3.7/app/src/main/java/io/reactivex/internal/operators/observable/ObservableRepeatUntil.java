package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableRepeatUntil<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final BooleanSupplier f38663b;

    /* loaded from: classes2.dex */
    static final class RepeatUntilObserver<T> extends AtomicInteger implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38664a;

        /* renamed from: b */
        public final SequentialDisposable f38665b;

        /* renamed from: c */
        public final ObservableSource<? extends T> f38666c;

        /* renamed from: d */
        public final BooleanSupplier f38667d;

        public RepeatUntilObserver(Observer<? super T> observer, BooleanSupplier booleanSupplier, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.f38664a = observer;
            this.f38665b = sequentialDisposable;
            this.f38666c = observableSource;
            this.f38667d = booleanSupplier;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38665b.m5600a(disposable);
        }

        /* renamed from: b */
        public void m4991b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                do {
                    this.f38666c.mo4970a(this);
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            try {
                if (this.f38667d.getAsBoolean()) {
                    this.f38664a.mo115c();
                } else {
                    m4991b();
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38664a.mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38664a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38664a.mo117a(th);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo119a((Disposable) sequentialDisposable);
        new RepeatUntilObserver(observer, this.f38663b, sequentialDisposable, this.f37911a).m4991b();
    }
}
