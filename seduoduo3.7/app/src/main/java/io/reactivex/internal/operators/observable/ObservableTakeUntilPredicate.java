package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableTakeUntilPredicate<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Predicate<? super T> f38920b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new TakeUntilPredicateObserver(observer, this.f38920b));
    }

    /* loaded from: classes2.dex */
    static final class TakeUntilPredicateObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38921a;

        /* renamed from: b */
        public final Predicate<? super T> f38922b;

        /* renamed from: c */
        public Disposable f38923c;

        /* renamed from: d */
        public boolean f38924d;

        public TakeUntilPredicateObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            this.f38921a = observer;
            this.f38922b = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38923c, disposable)) {
                this.f38923c = disposable;
                this.f38921a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38924d) {
                this.f38924d = true;
                this.f38921a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38923c.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38923c.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38924d) {
                this.f38921a.mo118a((Observer<? super T>) t);
                try {
                    if (this.f38922b.test(t)) {
                        this.f38924d = true;
                        this.f38923c.mo124a();
                        this.f38921a.mo115c();
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38923c.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f38924d) {
                this.f38924d = true;
                this.f38921a.mo117a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
