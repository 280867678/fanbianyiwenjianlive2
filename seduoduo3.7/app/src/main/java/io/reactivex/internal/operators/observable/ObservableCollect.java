package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableCollect<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final Callable<? extends U> f38076b;

    /* renamed from: c */
    public final BiConsumer<? super U, ? super T> f38077c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        try {
            U call = this.f38076b.call();
            ObjectHelper.m5573a(call, "The initialSupplier returned a null value");
            this.f37911a.mo4970a(new CollectObserver(observer, call, this.f38077c));
        } catch (Throwable th) {
            EmptyDisposable.m5606a(th, observer);
        }
    }

    /* loaded from: classes2.dex */
    static final class CollectObserver<T, U> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super U> f38078a;

        /* renamed from: b */
        public final BiConsumer<? super U, ? super T> f38079b;

        /* renamed from: c */
        public final U f38080c;

        /* renamed from: d */
        public Disposable f38081d;

        /* renamed from: e */
        public boolean f38082e;

        public CollectObserver(Observer<? super U> observer, U u, BiConsumer<? super U, ? super T> biConsumer) {
            this.f38078a = observer;
            this.f38079b = biConsumer;
            this.f38080c = u;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38081d, disposable)) {
                this.f38081d = disposable;
                this.f38078a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38082e) {
                this.f38082e = true;
                this.f38078a.mo118a((Observer<? super U>) ((U) this.f38080c));
                this.f38078a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38081d.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38081d.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38082e) {
                try {
                    this.f38079b.accept((U) this.f38080c, t);
                } catch (Throwable th) {
                    this.f38081d.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38082e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38082e = true;
            this.f38078a.mo117a(th);
        }
    }
}
