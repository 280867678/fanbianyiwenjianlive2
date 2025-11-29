package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableAndThenObservable<R> extends Observable<R> {

    /* renamed from: a */
    public final CompletableSource f37696a;

    /* renamed from: b */
    public final ObservableSource<? extends R> f37697b;

    /* loaded from: classes2.dex */
    static final class AndThenObservableObserver<R> extends AtomicReference<Disposable> implements Observer<R>, CompletableObserver, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f37698a;

        /* renamed from: b */
        public ObservableSource<? extends R> f37699b;

        public AndThenObservableObserver(Observer<? super R> observer, ObservableSource<? extends R> observableSource) {
            this.f37699b = observableSource;
            this.f37698a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(R r) {
            this.f37698a.mo118a((Observer<? super R>) r);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            ObservableSource<? extends R> observableSource = this.f37699b;
            if (observableSource == null) {
                this.f37698a.mo115c();
                return;
            }
            this.f37699b = null;
            observableSource.mo4970a(this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f37698a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        AndThenObservableObserver andThenObservableObserver = new AndThenObservableObserver(observer, this.f37697b);
        observer.mo119a((Disposable) andThenObservableObserver);
        this.f37696a.mo5750a(andThenObservableObserver);
    }
}
