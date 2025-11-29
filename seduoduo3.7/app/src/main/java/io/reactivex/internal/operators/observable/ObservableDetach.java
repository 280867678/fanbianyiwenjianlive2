package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* loaded from: classes2.dex */
public final class ObservableDetach<T> extends AbstractObservableWithUpstream<T, T> {
    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DetachObserver(observer));
    }

    /* loaded from: classes2.dex */
    static final class DetachObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public Observer<? super T> f38231a;

        /* renamed from: b */
        public Disposable f38232b;

        public DetachObserver(Observer<? super T> observer) {
            this.f38231a = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            Disposable disposable = this.f38232b;
            this.f38232b = EmptyComponent.INSTANCE;
            this.f38231a = EmptyComponent.m4685e();
            disposable.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            Observer<? super T> observer = this.f38231a;
            this.f38232b = EmptyComponent.INSTANCE;
            this.f38231a = EmptyComponent.m4685e();
            observer.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38232b.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38232b, disposable)) {
                this.f38232b = disposable;
                this.f38231a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38231a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            Observer<? super T> observer = this.f38231a;
            this.f38232b = EmptyComponent.INSTANCE;
            this.f38231a = EmptyComponent.m4685e();
            observer.mo117a(th);
        }
    }
}
