package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableAnySingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {

    /* renamed from: a */
    public final ObservableSource<T> f37962a;

    /* renamed from: b */
    public final Predicate<? super T> f37963b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        this.f37962a.mo4970a(new AnyObserver(singleObserver, this.f37963b));
    }

    /* loaded from: classes2.dex */
    static final class AnyObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f37964a;

        /* renamed from: b */
        public final Predicate<? super T> f37965b;

        /* renamed from: c */
        public Disposable f37966c;

        /* renamed from: d */
        public boolean f37967d;

        public AnyObserver(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
            this.f37964a = singleObserver;
            this.f37965b = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37966c, disposable)) {
                this.f37966c = disposable;
                this.f37964a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f37967d) {
                this.f37967d = true;
                this.f37964a.mo4472c(false);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37966c.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f37967d) {
                try {
                    if (this.f37965b.test(t)) {
                        this.f37967d = true;
                        this.f37966c.mo124a();
                        this.f37964a.mo4472c(true);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37966c.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37967d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37967d = true;
            this.f37964a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37966c.mo124a();
        }
    }
}
