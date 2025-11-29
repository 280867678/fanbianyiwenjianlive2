package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ObservableFlattenIterable<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends Iterable<? extends R>> f38362b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        this.f37911a.mo4970a(new FlattenIterableObserver(observer, this.f38362b));
    }

    /* loaded from: classes2.dex */
    static final class FlattenIterableObserver<T, R> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f38363a;

        /* renamed from: b */
        public final Function<? super T, ? extends Iterable<? extends R>> f38364b;

        /* renamed from: c */
        public Disposable f38365c;

        public FlattenIterableObserver(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.f38363a = observer;
            this.f38364b = function;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38365c, disposable)) {
                this.f38365c = disposable;
                this.f38363a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            Disposable disposable = this.f38365c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                this.f38365c = disposableHelper;
                this.f38363a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38365c.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f38365c != DisposableHelper.DISPOSED) {
                try {
                    Iterator<? extends R> it = this.f38364b.apply(t).iterator();
                    Observer<? super R> observer = this.f38363a;
                    while (it.hasNext()) {
                        try {
                            try {
                                Object obj = (R) it.next();
                                ObjectHelper.m5573a(obj, "The iterator returned a null value");
                                observer.mo118a((Observer<? super R>) obj);
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                this.f38365c.mo124a();
                                mo117a(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            this.f38365c.mo124a();
                            mo117a(th2);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    Exceptions.m5628b(th3);
                    this.f38365c.mo124a();
                    mo117a(th3);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            Disposable disposable = this.f38365c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38365c = disposableHelper;
            this.f38363a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38365c.mo124a();
            this.f38365c = DisposableHelper.DISPOSED;
        }
    }
}
