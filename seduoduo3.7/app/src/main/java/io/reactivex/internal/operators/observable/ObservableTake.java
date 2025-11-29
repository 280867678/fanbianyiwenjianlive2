package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableTake<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38886b;

    public ObservableTake(ObservableSource<T> observableSource, long j) {
        super(observableSource);
        this.f38886b = j;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new TakeObserver(observer, this.f38886b));
    }

    /* loaded from: classes2.dex */
    static final class TakeObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38887a;

        /* renamed from: b */
        public boolean f38888b;

        /* renamed from: c */
        public Disposable f38889c;

        /* renamed from: d */
        public long f38890d;

        public TakeObserver(Observer<? super T> observer, long j) {
            this.f38887a = observer;
            this.f38890d = j;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38889c, disposable)) {
                this.f38889c = disposable;
                if (this.f38890d == 0) {
                    this.f38888b = true;
                    disposable.mo124a();
                    EmptyDisposable.m5609a(this.f38887a);
                    return;
                }
                this.f38887a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38888b) {
                this.f38888b = true;
                this.f38889c.mo124a();
                this.f38887a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38889c.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38888b) {
                long j = this.f38890d;
                this.f38890d = j - 1;
                if (j > 0) {
                    boolean z = this.f38890d == 0;
                    this.f38887a.mo118a((Observer<? super T>) t);
                    if (z) {
                        mo115c();
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38888b) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38888b = true;
            this.f38889c.mo124a();
            this.f38887a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38889c.mo124a();
        }
    }
}
