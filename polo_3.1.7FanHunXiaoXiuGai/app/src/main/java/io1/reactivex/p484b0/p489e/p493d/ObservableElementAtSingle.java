package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.Single;
import io1.reactivex.SingleObserver;
import io1.reactivex.p484b0.p487c.FuseToObservable;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.e.d.e */
/* loaded from: classes2.dex */
public final class ObservableElementAtSingle<T> extends Single<T> implements FuseToObservable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f20613a;

    /* renamed from: b */
    public final long f20614b;

    /* renamed from: c */
    public final T f20615c;

    /* compiled from: ObservableElementAtSingle.java */
    /* renamed from: f.a.b0.e.d.e$a */
    /* loaded from: classes2.dex */
    public static final class C6176a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final SingleObserver<? super T> f20616b;

        /* renamed from: c */
        public final long f20617c;

        /* renamed from: d */
        public final T f20618d;

        /* renamed from: e */
        public Disposable f20619e;

        /* renamed from: f */
        public long f20620f;

        /* renamed from: g */
        public boolean f20621g;

        public C6176a(SingleObserver<? super T> uVar, long j, T t) {
            this.f20616b = uVar;
            this.f20617c = j;
            this.f20618d = t;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20619e.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20619e.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.f20621g) {
                this.f20621g = true;
                T t = this.f20618d;
                if (t != null) {
                    this.f20616b.onSuccess(t);
                } else {
                    this.f20616b.onError(new NoSuchElementException());
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.f20621g) {
                RxJavaPlugins.m586b(th);
                return;
            }
            this.f20621g = true;
            this.f20616b.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.f20621g) {
                long j = this.f20620f;
                if (j == this.f20617c) {
                    this.f20621g = true;
                    this.f20619e.dispose();
                    this.f20616b.onSuccess(t);
                    return;
                }
                this.f20620f = j + 1;
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f20619e, bVar)) {
                this.f20619e = bVar;
                this.f20616b.onSubscribe(this);
            }
        }
    }

    public ObservableElementAtSingle(ObservableSource<T> pVar, long j, T t) {
        this.f20613a = pVar;
        this.f20614b = j;
        this.f20615c = t;
    }

    @Override // p481f.p482a.Single
    /* renamed from: b */
    public void mo107b(SingleObserver<? super T> uVar) {
        this.f20613a.mo118a(new C6176a(uVar, this.f20614b, this.f20615c));
    }
}
