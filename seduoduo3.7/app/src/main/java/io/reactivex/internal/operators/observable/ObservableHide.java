package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class ObservableHide<T> extends AbstractObservableWithUpstream<T, T> {

    /* loaded from: classes2.dex */
    static final class HideDisposable<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38446a;

        /* renamed from: b */
        public Disposable f38447b;

        public HideDisposable(Observer<? super T> observer) {
            this.f38446a = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38447b.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38446a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38447b.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38447b, disposable)) {
                this.f38447b = disposable;
                this.f38446a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38446a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38446a.mo117a(th);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new HideDisposable(observer));
    }
}
