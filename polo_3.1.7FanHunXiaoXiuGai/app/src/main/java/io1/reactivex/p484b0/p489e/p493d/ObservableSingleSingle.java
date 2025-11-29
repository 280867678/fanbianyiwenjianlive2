package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.Single;
import io1.reactivex.SingleObserver;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.e.d.u */
/* loaded from: classes2.dex */
public final class ObservableSingleSingle<T> extends Single<T> {

    /* renamed from: a */
    public final ObservableSource<? extends T> f20657a;

    /* renamed from: b */
    public final T f20658b;

    /* compiled from: ObservableSingleSingle.java */
    /* renamed from: f.a.b0.e.d.u$a */
    /* loaded from: classes2.dex */
    public static final class C6184a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final SingleObserver<? super T> f20659b;

        /* renamed from: c */
        public final T f20660c;

        /* renamed from: d */
        public Disposable f20661d;

        /* renamed from: e */
        public T f20662e;

        /* renamed from: f */
        public boolean f20663f;

        public C6184a(SingleObserver<? super T> uVar, T t) {
            this.f20659b = uVar;
            this.f20660c = t;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20661d.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20661d.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.f20663f) {
                this.f20663f = true;
                T t = this.f20662e;
                this.f20662e = null;
                if (t == null) {
                    t = this.f20660c;
                }
                if (t != null) {
                    this.f20659b.onSuccess(t);
                } else {
                    this.f20659b.onError(new NoSuchElementException());
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.f20663f) {
                RxJavaPlugins.m586b(th);
                return;
            }
            this.f20663f = true;
            this.f20659b.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.f20663f) {
                if (this.f20662e != null) {
                    this.f20663f = true;
                    this.f20661d.dispose();
                    this.f20659b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f20662e = t;
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f20661d, bVar)) {
                this.f20661d = bVar;
                this.f20659b.onSubscribe(this);
            }
        }
    }

    public ObservableSingleSingle(ObservableSource<? extends T> pVar, T t) {
        this.f20657a = pVar;
        this.f20658b = t;
    }

    @Override // p481f.p482a.Single
    /* renamed from: b */
    public void mo107b(SingleObserver<? super T> uVar) {
        this.f20657a.mo118a(new C6184a(uVar, this.f20658b));
    }
}
