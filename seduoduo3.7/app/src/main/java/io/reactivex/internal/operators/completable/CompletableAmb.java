package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class CompletableAmb extends Completable {

    /* renamed from: a */
    public final CompletableSource[] f35674a;

    /* renamed from: b */
    public final Iterable<? extends CompletableSource> f35675b;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        int i;
        CompletableSource[] completableSourceArr = this.f35674a;
        if (completableSourceArr == null) {
            completableSourceArr = new CompletableSource[8];
            try {
                i = 0;
                for (CompletableSource completableSource : this.f35675b) {
                    if (completableSource == null) {
                        EmptyDisposable.m5608a(new NullPointerException("One of the sources is null"), completableObserver);
                        return;
                    }
                    if (i == completableSourceArr.length) {
                        CompletableSource[] completableSourceArr2 = new CompletableSource[(i >> 2) + i];
                        System.arraycopy(completableSourceArr, 0, completableSourceArr2, 0, i);
                        completableSourceArr = completableSourceArr2;
                    }
                    i++;
                    completableSourceArr[i] = completableSource;
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5608a(th, completableObserver);
                return;
            }
        } else {
            i = completableSourceArr.length;
        }
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo4508a(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i2 = 0; i2 < i; i2++) {
            CompletableSource completableSource2 = completableSourceArr[i2];
            if (!compositeDisposable.mo123d()) {
                if (completableSource2 == null) {
                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        compositeDisposable.mo124a();
                        completableObserver.mo4506a(nullPointerException);
                        return;
                    }
                    RxJavaPlugins.m4582b(nullPointerException);
                    return;
                }
                completableSource2.mo5750a(new Amb(atomicBoolean, compositeDisposable, completableObserver));
            } else {
                return;
            }
        }
        if (i == 0) {
            completableObserver.mo4503c();
        }
    }

    /* loaded from: classes2.dex */
    static final class Amb implements CompletableObserver {

        /* renamed from: a */
        public final AtomicBoolean f35676a;

        /* renamed from: b */
        public final CompositeDisposable f35677b;

        /* renamed from: c */
        public final CompletableObserver f35678c;

        /* renamed from: d */
        public Disposable f35679d;

        public Amb(AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, CompletableObserver completableObserver) {
            this.f35676a = atomicBoolean;
            this.f35677b = compositeDisposable;
            this.f35678c = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            if (this.f35676a.compareAndSet(false, true)) {
                this.f35677b.mo5601c(this.f35679d);
                this.f35677b.mo124a();
                this.f35678c.mo4506a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            if (this.f35676a.compareAndSet(false, true)) {
                this.f35677b.mo5601c(this.f35679d);
                this.f35677b.mo124a();
                this.f35678c.mo4503c();
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35679d = disposable;
            this.f35677b.mo5602b(disposable);
        }
    }
}
