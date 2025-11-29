package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class ObservableSkip<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38820b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new SkipObserver(observer, this.f38820b));
    }

    /* loaded from: classes2.dex */
    static final class SkipObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38821a;

        /* renamed from: b */
        public long f38822b;

        /* renamed from: c */
        public Disposable f38823c;

        public SkipObserver(Observer<? super T> observer, long j) {
            this.f38821a = observer;
            this.f38822b = j;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38823c, disposable)) {
                this.f38823c = disposable;
                this.f38821a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38821a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38823c.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            long j = this.f38822b;
            if (j != 0) {
                this.f38822b = j - 1;
            } else {
                this.f38821a.mo118a((Observer<? super T>) t);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38821a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38823c.mo124a();
        }
    }
}
