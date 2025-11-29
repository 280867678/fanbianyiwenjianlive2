package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableScanSeed<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final BiFunction<R, ? super T, R> f38765b;

    /* renamed from: c */
    public final Callable<R> f38766c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        try {
            R call = this.f38766c.call();
            ObjectHelper.m5573a(call, "The seed supplied is null");
            this.f37911a.mo4970a(new ScanSeedObserver(observer, this.f38765b, call));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
        }
    }

    /* loaded from: classes2.dex */
    static final class ScanSeedObserver<T, R> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f38767a;

        /* renamed from: b */
        public final BiFunction<R, ? super T, R> f38768b;

        /* renamed from: c */
        public R f38769c;

        /* renamed from: d */
        public Disposable f38770d;

        /* renamed from: e */
        public boolean f38771e;

        public ScanSeedObserver(Observer<? super R> observer, BiFunction<R, ? super T, R> biFunction, R r) {
            this.f38767a = observer;
            this.f38768b = biFunction;
            this.f38769c = r;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38770d, disposable)) {
                this.f38770d = disposable;
                this.f38767a.mo119a((Disposable) this);
                this.f38767a.mo118a((Observer<? super R>) ((R) this.f38769c));
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38771e) {
                this.f38771e = true;
                this.f38767a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38770d.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38770d.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38771e) {
                try {
                    R apply = this.f38768b.apply(this.f38769c, t);
                    ObjectHelper.m5573a(apply, "The accumulator returned a null value");
                    this.f38769c = apply;
                    this.f38767a.mo118a((Observer<? super R>) apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38770d.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38771e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38771e = true;
            this.f38767a.mo117a(th);
        }
    }
}
