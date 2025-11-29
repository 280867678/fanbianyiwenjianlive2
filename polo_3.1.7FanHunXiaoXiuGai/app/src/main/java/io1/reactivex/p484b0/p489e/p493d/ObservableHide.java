package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.DisposableHelper;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.e.d.m */
/* loaded from: classes2.dex */
public final class ObservableHide<T> extends AbstractObservableWithUpstream<T, T> {

    /* compiled from: ObservableHide.java */
    /* renamed from: f.a.b0.e.d.m$a */
    /* loaded from: classes2.dex */
    public static final class C6180a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final Observer<? super T> f20640b;

        /* renamed from: c */
        public Disposable f20641c;

        public C6180a(Observer<? super T> rVar) {
            this.f20640b = rVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20641c.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20641c.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f20640b.onComplete();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.f20640b.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.f20640b.onNext(t);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f20641c, bVar)) {
                this.f20641c = bVar;
                this.f20640b.onSubscribe(this);
            }
        }
    }

    public ObservableHide(ObservableSource<T> pVar) {
        super(pVar);
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new C6180a(rVar));
    }
}
