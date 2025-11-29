package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableCollectSingle<T, U> extends Single<U> implements FuseToObservable<U> {

    /* renamed from: a */
    public final ObservableSource<T> f38083a;

    /* renamed from: b */
    public final Callable<? extends U> f38084b;

    /* renamed from: c */
    public final BiConsumer<? super U, ? super T> f38085c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super U> singleObserver) {
        try {
            U call = this.f38084b.call();
            ObjectHelper.m5573a(call, "The initialSupplier returned a null value");
            this.f38083a.mo4970a(new CollectObserver(singleObserver, call, this.f38085c));
        } catch (Throwable th) {
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }

    /* loaded from: classes2.dex */
    static final class CollectObserver<T, U> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super U> f38086a;

        /* renamed from: b */
        public final BiConsumer<? super U, ? super T> f38087b;

        /* renamed from: c */
        public final U f38088c;

        /* renamed from: d */
        public Disposable f38089d;

        /* renamed from: e */
        public boolean f38090e;

        public CollectObserver(SingleObserver<? super U> singleObserver, U u, BiConsumer<? super U, ? super T> biConsumer) {
            this.f38086a = singleObserver;
            this.f38087b = biConsumer;
            this.f38088c = u;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38089d, disposable)) {
                this.f38089d = disposable;
                this.f38086a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38090e) {
                this.f38090e = true;
                this.f38086a.mo4472c((U) this.f38088c);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38089d.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38089d.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38090e) {
                try {
                    this.f38087b.accept((U) this.f38088c, t);
                } catch (Throwable th) {
                    this.f38089d.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38090e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38090e = true;
            this.f38086a.mo4475a(th);
        }
    }
}
