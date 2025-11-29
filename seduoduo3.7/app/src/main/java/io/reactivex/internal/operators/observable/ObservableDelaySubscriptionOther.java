package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableDelaySubscriptionOther<T, U> extends Observable<T> {

    /* renamed from: a */
    public final ObservableSource<? extends T> f38221a;

    /* renamed from: b */
    public final ObservableSource<U> f38222b;

    /* loaded from: classes2.dex */
    final class DelayObserver implements Observer<U> {

        /* renamed from: a */
        public final SequentialDisposable f38223a;

        /* renamed from: b */
        public final Observer<? super T> f38224b;

        /* renamed from: c */
        public boolean f38225c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class OnComplete implements Observer<T> {
            public OnComplete() {
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(Disposable disposable) {
                DelayObserver.this.f38223a.m5599b(disposable);
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                DelayObserver.this.f38224b.mo115c();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(T t) {
                DelayObserver.this.f38224b.mo118a((Observer<? super T>) t);
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                DelayObserver.this.f38224b.mo117a(th);
            }
        }

        public DelayObserver(SequentialDisposable sequentialDisposable, Observer<? super T> observer) {
            this.f38223a = sequentialDisposable;
            this.f38224b = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38223a.m5599b(disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38225c) {
                this.f38225c = true;
                ObservableDelaySubscriptionOther.this.f38221a.mo4970a(new OnComplete());
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(U u) {
            mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38225c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38225c = true;
            this.f38224b.mo117a(th);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo119a((Disposable) sequentialDisposable);
        this.f38222b.mo4970a(new DelayObserver(sequentialDisposable, observer));
    }
}
