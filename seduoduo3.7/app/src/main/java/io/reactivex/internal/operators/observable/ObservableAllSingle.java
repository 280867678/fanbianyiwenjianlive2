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
public final class ObservableAllSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {

    /* renamed from: a */
    public final ObservableSource<T> f37942a;

    /* renamed from: b */
    public final Predicate<? super T> f37943b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        this.f37942a.mo4970a(new AllObserver(singleObserver, this.f37943b));
    }

    /* loaded from: classes2.dex */
    static final class AllObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f37944a;

        /* renamed from: b */
        public final Predicate<? super T> f37945b;

        /* renamed from: c */
        public Disposable f37946c;

        /* renamed from: d */
        public boolean f37947d;

        public AllObserver(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
            this.f37944a = singleObserver;
            this.f37945b = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37946c, disposable)) {
                this.f37946c = disposable;
                this.f37944a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f37947d) {
                this.f37947d = true;
                this.f37944a.mo4472c(true);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37946c.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f37947d) {
                try {
                    if (!this.f37945b.test(t)) {
                        this.f37947d = true;
                        this.f37946c.mo124a();
                        this.f37944a.mo4472c(false);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37946c.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37947d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37947d = true;
            this.f37944a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37946c.mo124a();
        }
    }
}
