package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class SingleAmb<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<? extends T>[] f39351a;

    /* renamed from: b */
    public final Iterable<? extends SingleSource<? extends T>> f39352b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        int i;
        SingleSource<? extends T>[] singleSourceArr = this.f39351a;
        if (singleSourceArr == null) {
            singleSourceArr = new SingleSource[8];
            try {
                i = 0;
                for (SingleSource<? extends T> singleSource : this.f39352b) {
                    if (singleSource == null) {
                        EmptyDisposable.m5605a(new NullPointerException("One of the sources is null"), singleObserver);
                        return;
                    }
                    if (i == singleSourceArr.length) {
                        SingleSource<? extends T>[] singleSourceArr2 = new SingleSource[(i >> 2) + i];
                        System.arraycopy(singleSourceArr, 0, singleSourceArr2, 0, i);
                        singleSourceArr = singleSourceArr2;
                    }
                    i++;
                    singleSourceArr[i] = singleSource;
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5605a(th, singleObserver);
                return;
            }
        } else {
            i = singleSourceArr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        singleObserver.mo4477a(compositeDisposable);
        for (int i2 = 0; i2 < i; i2++) {
            SingleSource<? extends T> singleSource2 = singleSourceArr[i2];
            if (compositeDisposable.mo123d()) {
                return;
            }
            if (singleSource2 == null) {
                compositeDisposable.mo124a();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    singleObserver.mo4475a(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.m4582b(nullPointerException);
                    return;
                }
            } else {
                singleSource2.mo5655a(new AmbSingleObserver(singleObserver, compositeDisposable, atomicBoolean));
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class AmbSingleObserver<T> implements SingleObserver<T> {

        /* renamed from: a */
        public final CompositeDisposable f39353a;

        /* renamed from: b */
        public final SingleObserver<? super T> f39354b;

        /* renamed from: c */
        public final AtomicBoolean f39355c;

        /* renamed from: d */
        public Disposable f39356d;

        public AmbSingleObserver(SingleObserver<? super T> singleObserver, CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean) {
            this.f39354b = singleObserver;
            this.f39353a = compositeDisposable;
            this.f39355c = atomicBoolean;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39356d = disposable;
            this.f39353a.mo5602b(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            if (this.f39355c.compareAndSet(false, true)) {
                this.f39353a.mo5601c(this.f39356d);
                this.f39353a.mo124a();
                this.f39354b.mo4472c(t);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            if (this.f39355c.compareAndSet(false, true)) {
                this.f39353a.mo5601c(this.f39356d);
                this.f39353a.mo124a();
                this.f39354b.mo4475a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
