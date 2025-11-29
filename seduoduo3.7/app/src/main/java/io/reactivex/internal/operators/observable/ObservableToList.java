package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Collection;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableToList<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final Callable<U> f39004b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        try {
            U call = this.f39004b.call();
            ObjectHelper.m5573a(call, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f37911a.mo4970a(new ToListObserver(observer, call));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
        }
    }

    /* loaded from: classes2.dex */
    static final class ToListObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super U> f39005a;

        /* renamed from: b */
        public Disposable f39006b;

        /* renamed from: c */
        public U f39007c;

        public ToListObserver(Observer<? super U> observer, U u) {
            this.f39005a = observer;
            this.f39007c = u;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39006b, disposable)) {
                this.f39006b = disposable;
                this.f39005a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            U u = this.f39007c;
            this.f39007c = null;
            this.f39005a.mo118a((Observer<? super U>) u);
            this.f39005a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39006b.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39006b.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f39007c.add(t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f39007c = null;
            this.f39005a.mo117a(th);
        }
    }
}
