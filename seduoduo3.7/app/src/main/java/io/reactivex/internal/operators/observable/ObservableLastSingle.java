package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class ObservableLastSingle<T> extends Single<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38522a;

    /* renamed from: b */
    public final T f38523b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f38522a.mo4970a(new LastObserver(singleObserver, this.f38523b));
    }

    /* loaded from: classes2.dex */
    static final class LastObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f38524a;

        /* renamed from: b */
        public final T f38525b;

        /* renamed from: c */
        public Disposable f38526c;

        /* renamed from: d */
        public T f38527d;

        public LastObserver(SingleObserver<? super T> singleObserver, T t) {
            this.f38524a = singleObserver;
            this.f38525b = t;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38526c.mo124a();
            this.f38526c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38526c = DisposableHelper.DISPOSED;
            T t = this.f38527d;
            if (t != null) {
                this.f38527d = null;
                this.f38524a.mo4472c(t);
                return;
            }
            T t2 = this.f38525b;
            if (t2 != null) {
                this.f38524a.mo4472c(t2);
            } else {
                this.f38524a.mo4475a(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38526c == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38526c, disposable)) {
                this.f38526c = disposable;
                this.f38524a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38527d = t;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38526c = DisposableHelper.DISPOSED;
            this.f38527d = null;
            this.f38524a.mo4475a(th);
        }
    }
}
