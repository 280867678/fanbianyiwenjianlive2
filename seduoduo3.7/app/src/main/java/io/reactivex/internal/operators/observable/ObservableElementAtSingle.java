package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class ObservableElementAtSingle<T> extends Single<T> implements FuseToObservable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38281a;

    /* renamed from: b */
    public final long f38282b;

    /* renamed from: c */
    public final T f38283c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f38281a.mo4970a(new ElementAtObserver(singleObserver, this.f38282b, this.f38283c));
    }

    /* loaded from: classes2.dex */
    static final class ElementAtObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f38284a;

        /* renamed from: b */
        public final long f38285b;

        /* renamed from: c */
        public final T f38286c;

        /* renamed from: d */
        public Disposable f38287d;

        /* renamed from: e */
        public long f38288e;

        /* renamed from: f */
        public boolean f38289f;

        public ElementAtObserver(SingleObserver<? super T> singleObserver, long j, T t) {
            this.f38284a = singleObserver;
            this.f38285b = j;
            this.f38286c = t;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38287d, disposable)) {
                this.f38287d = disposable;
                this.f38284a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38289f) {
                this.f38289f = true;
                T t = this.f38286c;
                if (t != null) {
                    this.f38284a.mo4472c(t);
                } else {
                    this.f38284a.mo4475a(new NoSuchElementException());
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38287d.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38287d.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38289f) {
                long j = this.f38288e;
                if (j == this.f38285b) {
                    this.f38289f = true;
                    this.f38287d.mo124a();
                    this.f38284a.mo4472c(t);
                    return;
                }
                this.f38288e = j + 1;
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38289f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38289f = true;
            this.f38284a.mo4475a(th);
        }
    }
}
