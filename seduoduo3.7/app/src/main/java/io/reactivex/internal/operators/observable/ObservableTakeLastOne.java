package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class ObservableTakeLastOne<T> extends AbstractObservableWithUpstream<T, T> {
    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new TakeLastOneObserver(observer));
    }

    /* loaded from: classes2.dex */
    static final class TakeLastOneObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38896a;

        /* renamed from: b */
        public Disposable f38897b;

        /* renamed from: c */
        public T f38898c;

        public TakeLastOneObserver(Observer<? super T> observer) {
            this.f38896a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38897b, disposable)) {
                this.f38897b = disposable;
                this.f38896a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m4929b() {
            T t = this.f38898c;
            if (t != null) {
                this.f38898c = null;
                this.f38896a.mo118a((Observer<? super T>) t);
            }
            this.f38896a.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            m4929b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38897b.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38898c = t;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38898c = null;
            this.f38896a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38898c = null;
            this.f38897b.mo124a();
        }
    }
}
