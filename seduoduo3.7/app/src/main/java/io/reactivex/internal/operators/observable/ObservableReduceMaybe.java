package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableReduceMaybe<T> extends Maybe<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38626a;

    /* renamed from: b */
    public final BiFunction<T, T, T> f38627b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f38626a.mo4970a(new ReduceObserver(maybeObserver, this.f38627b));
    }

    /* loaded from: classes2.dex */
    static final class ReduceObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f38628a;

        /* renamed from: b */
        public final BiFunction<T, T, T> f38629b;

        /* renamed from: c */
        public boolean f38630c;

        /* renamed from: d */
        public T f38631d;

        /* renamed from: e */
        public Disposable f38632e;

        public ReduceObserver(MaybeObserver<? super T> maybeObserver, BiFunction<T, T, T> biFunction) {
            this.f38628a = maybeObserver;
            this.f38629b = biFunction;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38632e, disposable)) {
                this.f38632e = disposable;
                this.f38628a.mo4502a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38630c) {
                this.f38630c = true;
                T t = this.f38631d;
                this.f38631d = null;
                if (t != null) {
                    this.f38628a.mo4496c(t);
                } else {
                    this.f38628a.mo4497c();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38632e.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38630c) {
                T t2 = this.f38631d;
                if (t2 == null) {
                    this.f38631d = t;
                    return;
                }
                try {
                    T apply = this.f38629b.apply(t2, t);
                    ObjectHelper.m5573a((Object) apply, "The reducer returned a null value");
                    this.f38631d = apply;
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38632e.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38630c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38630c = true;
            this.f38631d = null;
            this.f38628a.mo4500a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38632e.mo124a();
        }
    }
}
