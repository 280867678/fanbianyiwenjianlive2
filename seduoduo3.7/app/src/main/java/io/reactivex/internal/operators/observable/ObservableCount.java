package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class ObservableCount<T> extends AbstractObservableWithUpstream<T, Long> {
    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Long> observer) {
        this.f37911a.mo4970a(new CountObserver(observer));
    }

    /* loaded from: classes2.dex */
    static final class CountObserver implements Observer<Object>, Disposable {

        /* renamed from: a */
        public final Observer<? super Long> f38168a;

        /* renamed from: b */
        public Disposable f38169b;

        /* renamed from: c */
        public long f38170c;

        public CountObserver(Observer<? super Long> observer) {
            this.f38168a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38169b, disposable)) {
                this.f38169b = disposable;
                this.f38168a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38168a.mo118a((Observer<? super Long>) Long.valueOf(this.f38170c));
            this.f38168a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38169b.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38169b.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            this.f38170c++;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38168a.mo117a(th);
        }
    }
}
