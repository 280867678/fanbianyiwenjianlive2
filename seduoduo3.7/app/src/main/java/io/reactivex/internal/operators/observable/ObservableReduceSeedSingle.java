package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableReduceSeedSingle<T, R> extends Single<R> {

    /* renamed from: a */
    public final ObservableSource<T> f38633a;

    /* renamed from: b */
    public final R f38634b;

    /* renamed from: c */
    public final BiFunction<R, ? super T, R> f38635c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        this.f38633a.mo4970a(new ReduceSeedObserver(singleObserver, this.f38635c, this.f38634b));
    }

    /* loaded from: classes2.dex */
    static final class ReduceSeedObserver<T, R> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super R> f38636a;

        /* renamed from: b */
        public final BiFunction<R, ? super T, R> f38637b;

        /* renamed from: c */
        public R f38638c;

        /* renamed from: d */
        public Disposable f38639d;

        public ReduceSeedObserver(SingleObserver<? super R> singleObserver, BiFunction<R, ? super T, R> biFunction, R r) {
            this.f38636a = singleObserver;
            this.f38638c = r;
            this.f38637b = biFunction;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38639d, disposable)) {
                this.f38639d = disposable;
                this.f38636a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            R r = this.f38638c;
            if (r != null) {
                this.f38638c = null;
                this.f38636a.mo4472c(r);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38639d.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            R r = this.f38638c;
            if (r != null) {
                try {
                    R apply = this.f38637b.apply(r, t);
                    ObjectHelper.m5573a(apply, "The reducer returned a null value");
                    this.f38638c = apply;
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38639d.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38638c != null) {
                this.f38638c = null;
                this.f38636a.mo4475a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38639d.mo124a();
        }
    }
}
