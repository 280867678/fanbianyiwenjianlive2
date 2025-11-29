package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class ObservableMaterialize<T> extends AbstractObservableWithUpstream<T, Notification<T>> {
    public ObservableMaterialize(ObservableSource<T> observableSource) {
        super(observableSource);
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Notification<T>> observer) {
        this.f37911a.mo4970a(new MaterializeObserver(observer));
    }

    /* loaded from: classes2.dex */
    static final class MaterializeObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super Notification<T>> f38539a;

        /* renamed from: b */
        public Disposable f38540b;

        public MaterializeObserver(Observer<? super Notification<T>> observer) {
            this.f38539a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38540b, disposable)) {
                this.f38540b = disposable;
                this.f38539a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38539a.mo118a((Observer<? super Notification<T>>) Notification.m5722a());
            this.f38539a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38540b.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38540b.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38539a.mo118a((Observer<? super Notification<T>>) Notification.m5721a(t));
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38539a.mo118a((Observer<? super Notification<T>>) Notification.m5720a(th));
            this.f38539a.mo115c();
        }
    }
}
