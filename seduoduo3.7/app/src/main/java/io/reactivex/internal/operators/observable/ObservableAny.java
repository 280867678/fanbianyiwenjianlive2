package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableAny<T> extends AbstractObservableWithUpstream<T, Boolean> {

    /* renamed from: b */
    public final Predicate<? super T> f37957b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Boolean> observer) {
        this.f37911a.mo4970a(new AnyObserver(observer, this.f37957b));
    }

    /* loaded from: classes2.dex */
    static final class AnyObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super Boolean> f37958a;

        /* renamed from: b */
        public final Predicate<? super T> f37959b;

        /* renamed from: c */
        public Disposable f37960c;

        /* renamed from: d */
        public boolean f37961d;

        public AnyObserver(Observer<? super Boolean> observer, Predicate<? super T> predicate) {
            this.f37958a = observer;
            this.f37959b = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37960c, disposable)) {
                this.f37960c = disposable;
                this.f37958a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f37961d) {
                this.f37961d = true;
                this.f37958a.mo118a((Observer<? super Boolean>) false);
                this.f37958a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37960c.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f37961d) {
                try {
                    if (this.f37959b.test(t)) {
                        this.f37961d = true;
                        this.f37960c.mo124a();
                        this.f37958a.mo118a((Observer<? super Boolean>) true);
                        this.f37958a.mo115c();
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37960c.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37961d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37961d = true;
            this.f37958a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37960c.mo124a();
        }
    }
}
