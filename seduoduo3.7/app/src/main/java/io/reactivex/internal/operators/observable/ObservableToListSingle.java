package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableToListSingle<T, U extends Collection<? super T>> extends Single<U> implements FuseToObservable<U> {

    /* renamed from: a */
    public final ObservableSource<T> f39008a;

    /* renamed from: b */
    public final Callable<U> f39009b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super U> singleObserver) {
        try {
            U call = this.f39009b.call();
            ObjectHelper.m5573a(call, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f39008a.mo4970a(new ToListObserver(singleObserver, call));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }

    /* loaded from: classes2.dex */
    static final class ToListObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super U> f39010a;

        /* renamed from: b */
        public U f39011b;

        /* renamed from: c */
        public Disposable f39012c;

        public ToListObserver(SingleObserver<? super U> singleObserver, U u) {
            this.f39010a = singleObserver;
            this.f39011b = u;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39012c, disposable)) {
                this.f39012c = disposable;
                this.f39010a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            U u = this.f39011b;
            this.f39011b = null;
            this.f39010a.mo4472c(u);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39012c.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39012c.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f39011b.add(t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f39011b = null;
            this.f39010a.mo4475a(th);
        }
    }
}
