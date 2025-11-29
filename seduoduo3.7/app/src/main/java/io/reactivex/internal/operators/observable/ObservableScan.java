package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableScan<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final BiFunction<T, T, T> f38759b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new ScanObserver(observer, this.f38759b));
    }

    /* loaded from: classes2.dex */
    static final class ScanObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38760a;

        /* renamed from: b */
        public final BiFunction<T, T, T> f38761b;

        /* renamed from: c */
        public Disposable f38762c;

        /* renamed from: d */
        public T f38763d;

        /* renamed from: e */
        public boolean f38764e;

        public ScanObserver(Observer<? super T> observer, BiFunction<T, T, T> biFunction) {
            this.f38760a = observer;
            this.f38761b = biFunction;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38762c, disposable)) {
                this.f38762c = disposable;
                this.f38760a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38764e) {
                this.f38764e = true;
                this.f38760a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38762c.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38762c.mo124a();
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38764e) {
                Observer<? super T> observer = this.f38760a;
                T t2 = this.f38763d;
                if (t2 == null) {
                    this.f38763d = t;
                    observer.mo118a((Observer<? super T>) t);
                    return;
                }
                try {
                    T apply = this.f38761b.apply(t2, t);
                    ObjectHelper.m5573a((Object) apply, "The value returned by the accumulator is null");
                    this.f38763d = apply;
                    observer.mo118a((Observer<? super T>) apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38762c.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38764e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38764e = true;
            this.f38760a.mo117a(th);
        }
    }
}
