package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class ObservableLastMaybe<T> extends Maybe<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38518a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f38518a.mo4970a(new LastObserver(maybeObserver));
    }

    /* loaded from: classes2.dex */
    static final class LastObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f38519a;

        /* renamed from: b */
        public Disposable f38520b;

        /* renamed from: c */
        public T f38521c;

        public LastObserver(MaybeObserver<? super T> maybeObserver) {
            this.f38519a = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38520b.mo124a();
            this.f38520b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38520b = DisposableHelper.DISPOSED;
            T t = this.f38521c;
            if (t != null) {
                this.f38521c = null;
                this.f38519a.mo4496c(t);
                return;
            }
            this.f38519a.mo4497c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38520b == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38520b, disposable)) {
                this.f38520b = disposable;
                this.f38519a.mo4502a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38521c = t;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38520b = DisposableHelper.DISPOSED;
            this.f38521c = null;
            this.f38519a.mo4500a(th);
        }
    }
}
