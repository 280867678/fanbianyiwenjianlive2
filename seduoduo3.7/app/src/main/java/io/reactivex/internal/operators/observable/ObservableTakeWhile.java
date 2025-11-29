package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableTakeWhile<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Predicate<? super T> f38925b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new TakeWhileObserver(observer, this.f38925b));
    }

    /* loaded from: classes2.dex */
    static final class TakeWhileObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38926a;

        /* renamed from: b */
        public final Predicate<? super T> f38927b;

        /* renamed from: c */
        public Disposable f38928c;

        /* renamed from: d */
        public boolean f38929d;

        public TakeWhileObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            this.f38926a = observer;
            this.f38927b = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38928c, disposable)) {
                this.f38928c = disposable;
                this.f38926a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38929d) {
                this.f38929d = true;
                this.f38926a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38928c.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38928c.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38929d) {
                try {
                    if (!this.f38927b.test(t)) {
                        this.f38929d = true;
                        this.f38928c.mo124a();
                        this.f38926a.mo115c();
                        return;
                    }
                    this.f38926a.mo118a((Observer<? super T>) t);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38928c.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38929d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38929d = true;
            this.f38926a.mo117a(th);
        }
    }
}
