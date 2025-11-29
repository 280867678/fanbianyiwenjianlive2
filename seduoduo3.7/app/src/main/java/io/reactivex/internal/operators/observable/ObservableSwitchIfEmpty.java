package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;

/* loaded from: classes2.dex */
public final class ObservableSwitchIfEmpty<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final ObservableSource<? extends T> f38862b;

    /* loaded from: classes2.dex */
    static final class SwitchIfEmptyObserver<T> implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38863a;

        /* renamed from: b */
        public final ObservableSource<? extends T> f38864b;

        /* renamed from: d */
        public boolean f38866d = true;

        /* renamed from: c */
        public final SequentialDisposable f38865c = new SequentialDisposable();

        public SwitchIfEmptyObserver(Observer<? super T> observer, ObservableSource<? extends T> observableSource) {
            this.f38863a = observer;
            this.f38864b = observableSource;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38865c.m5599b(disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (this.f38866d) {
                this.f38866d = false;
                this.f38864b.mo4970a(this);
                return;
            }
            this.f38863a.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f38866d) {
                this.f38866d = false;
            }
            this.f38863a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38863a.mo117a(th);
        }
    }

    public ObservableSwitchIfEmpty(ObservableSource<T> observableSource, ObservableSource<? extends T> observableSource2) {
        super(observableSource);
        this.f38862b = observableSource2;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SwitchIfEmptyObserver switchIfEmptyObserver = new SwitchIfEmptyObserver(observer, this.f38862b);
        observer.mo119a((Disposable) switchIfEmptyObserver.f38865c);
        this.f37911a.mo4970a(switchIfEmptyObserver);
    }
}
