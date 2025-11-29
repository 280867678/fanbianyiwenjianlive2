package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class MaybeAmb<T> extends Maybe<T> {

    /* renamed from: a */
    public final MaybeSource<? extends T>[] f37376a;

    /* renamed from: b */
    public final Iterable<? extends MaybeSource<? extends T>> f37377b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        int i;
        MaybeSource<? extends T>[] maybeSourceArr = this.f37376a;
        if (maybeSourceArr == null) {
            maybeSourceArr = new MaybeSource[8];
            try {
                i = 0;
                for (MaybeSource<? extends T> maybeSource : this.f37377b) {
                    if (maybeSource == null) {
                        EmptyDisposable.m5607a(new NullPointerException("One of the sources is null"), maybeObserver);
                        return;
                    }
                    if (i == maybeSourceArr.length) {
                        MaybeSource<? extends T>[] maybeSourceArr2 = new MaybeSource[(i >> 2) + i];
                        System.arraycopy(maybeSourceArr, 0, maybeSourceArr2, 0, i);
                        maybeSourceArr = maybeSourceArr2;
                    }
                    i++;
                    maybeSourceArr[i] = maybeSource;
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5607a(th, maybeObserver);
                return;
            }
        } else {
            i = maybeSourceArr.length;
        }
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        maybeObserver.mo4502a(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i2 = 0; i2 < i; i2++) {
            MaybeSource<? extends T> maybeSource2 = maybeSourceArr[i2];
            if (compositeDisposable.mo123d()) {
                return;
            }
            if (maybeSource2 == null) {
                compositeDisposable.mo124a();
                NullPointerException nullPointerException = new NullPointerException("One of the MaybeSources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    maybeObserver.mo4500a(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.m4582b(nullPointerException);
                    return;
                }
            } else {
                maybeSource2.mo5723a(new AmbMaybeObserver(maybeObserver, compositeDisposable, atomicBoolean));
            }
        }
        if (i == 0) {
            maybeObserver.mo4497c();
        }
    }

    /* loaded from: classes2.dex */
    static final class AmbMaybeObserver<T> implements MaybeObserver<T> {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37378a;

        /* renamed from: b */
        public final AtomicBoolean f37379b;

        /* renamed from: c */
        public final CompositeDisposable f37380c;

        /* renamed from: d */
        public Disposable f37381d;

        public AmbMaybeObserver(MaybeObserver<? super T> maybeObserver, CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean) {
            this.f37378a = maybeObserver;
            this.f37380c = compositeDisposable;
            this.f37379b = atomicBoolean;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            this.f37381d = disposable;
            this.f37380c.mo5602b(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            if (this.f37379b.compareAndSet(false, true)) {
                this.f37380c.mo5601c(this.f37381d);
                this.f37380c.mo124a();
                this.f37378a.mo4496c(t);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            if (this.f37379b.compareAndSet(false, true)) {
                this.f37380c.mo5601c(this.f37381d);
                this.f37380c.mo124a();
                this.f37378a.mo4500a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            if (this.f37379b.compareAndSet(false, true)) {
                this.f37380c.mo5601c(this.f37381d);
                this.f37380c.mo124a();
                this.f37378a.mo4497c();
            }
        }
    }
}
