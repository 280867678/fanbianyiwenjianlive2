package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableAll<T> extends AbstractObservableWithUpstream<T, Boolean> {

    /* renamed from: b */
    public final Predicate<? super T> f37937b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Boolean> observer) {
        this.f37911a.mo4970a(new AllObserver(observer, this.f37937b));
    }

    /* loaded from: classes2.dex */
    static final class AllObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super Boolean> f37938a;

        /* renamed from: b */
        public final Predicate<? super T> f37939b;

        /* renamed from: c */
        public Disposable f37940c;

        /* renamed from: d */
        public boolean f37941d;

        public AllObserver(Observer<? super Boolean> observer, Predicate<? super T> predicate) {
            this.f37938a = observer;
            this.f37939b = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37940c, disposable)) {
                this.f37940c = disposable;
                this.f37938a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f37941d) {
                this.f37941d = true;
                this.f37938a.mo118a((Observer<? super Boolean>) true);
                this.f37938a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37940c.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f37941d) {
                try {
                    if (!this.f37939b.test(t)) {
                        this.f37941d = true;
                        this.f37940c.mo124a();
                        this.f37938a.mo118a((Observer<? super Boolean>) false);
                        this.f37938a.mo115c();
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37940c.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37941d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37941d = true;
            this.f37938a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37940c.mo124a();
        }
    }
}
