package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class ObservableSingleSingle<T> extends Single<T> {

    /* renamed from: a */
    public final ObservableSource<? extends T> f38813a;

    /* renamed from: b */
    public final T f38814b;

    public ObservableSingleSingle(ObservableSource<? extends T> observableSource, T t) {
        this.f38813a = observableSource;
        this.f38814b = t;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f38813a.mo4970a(new SingleElementObserver(singleObserver, this.f38814b));
    }

    /* loaded from: classes2.dex */
    static final class SingleElementObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f38815a;

        /* renamed from: b */
        public final T f38816b;

        /* renamed from: c */
        public Disposable f38817c;

        /* renamed from: d */
        public T f38818d;

        /* renamed from: e */
        public boolean f38819e;

        public SingleElementObserver(SingleObserver<? super T> singleObserver, T t) {
            this.f38815a = singleObserver;
            this.f38816b = t;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38817c, disposable)) {
                this.f38817c = disposable;
                this.f38815a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38819e) {
                this.f38819e = true;
                T t = this.f38818d;
                this.f38818d = null;
                if (t == null) {
                    t = this.f38816b;
                }
                if (t != null) {
                    this.f38815a.mo4472c(t);
                } else {
                    this.f38815a.mo4475a(new NoSuchElementException());
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38817c.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38817c.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38819e) {
                if (this.f38818d != null) {
                    this.f38819e = true;
                    this.f38817c.mo124a();
                    this.f38815a.mo4475a(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f38818d = t;
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38819e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38819e = true;
            this.f38815a.mo4475a(th);
        }
    }
}
