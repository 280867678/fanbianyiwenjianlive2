package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ObservableZipIterable<T, U, V> extends Observable<V> {

    /* renamed from: a */
    public final Observable<? extends T> f39174a;

    /* renamed from: b */
    public final Iterable<U> f39175b;

    /* renamed from: c */
    public final BiFunction<? super T, ? super U, ? extends V> f39176c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super V> observer) {
        try {
            Iterator<U> it = this.f39175b.iterator();
            ObjectHelper.m5573a(it, "The iterator returned by other is null");
            Iterator<U> it2 = it;
            try {
                if (!it2.hasNext()) {
                    EmptyDisposable.m5609a(observer);
                } else {
                    this.f39174a.mo4970a(new ZipIterableObserver(observer, it2, this.f39176c));
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5606a(th, observer);
            }
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            EmptyDisposable.m5606a(th2, observer);
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipIterableObserver<T, U, V> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super V> f39177a;

        /* renamed from: b */
        public final Iterator<U> f39178b;

        /* renamed from: c */
        public final BiFunction<? super T, ? super U, ? extends V> f39179c;

        /* renamed from: d */
        public Disposable f39180d;

        /* renamed from: e */
        public boolean f39181e;

        public ZipIterableObserver(Observer<? super V> observer, Iterator<U> it, BiFunction<? super T, ? super U, ? extends V> biFunction) {
            this.f39177a = observer;
            this.f39178b = it;
            this.f39179c = biFunction;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39180d, disposable)) {
                this.f39180d = disposable;
                this.f39177a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m4878b(Throwable th) {
            this.f39181e = true;
            this.f39180d.mo124a();
            this.f39177a.mo117a(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f39181e) {
                this.f39181e = true;
                this.f39177a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39180d.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39180d.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f39181e) {
                try {
                    U next = this.f39178b.next();
                    ObjectHelper.m5573a(next, "The iterator returned a null value");
                    try {
                        V apply = this.f39179c.apply(t, next);
                        ObjectHelper.m5573a(apply, "The zipper function returned a null value");
                        this.f39177a.mo118a((Observer<? super V>) apply);
                        try {
                            if (!this.f39178b.hasNext()) {
                                this.f39181e = true;
                                this.f39180d.mo124a();
                                this.f39177a.mo115c();
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            m4878b(th);
                        }
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        m4878b(th2);
                    }
                } catch (Throwable th3) {
                    Exceptions.m5628b(th3);
                    m4878b(th3);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f39181e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39181e = true;
            this.f39177a.mo117a(th);
        }
    }
}
