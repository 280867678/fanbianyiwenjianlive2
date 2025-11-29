package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableSingleMaybe<T> extends Maybe<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38808a;

    public ObservableSingleMaybe(ObservableSource<T> observableSource) {
        this.f38808a = observableSource;
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f38808a.mo4970a(new SingleElementObserver(maybeObserver));
    }

    /* loaded from: classes2.dex */
    static final class SingleElementObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f38809a;

        /* renamed from: b */
        public Disposable f38810b;

        /* renamed from: c */
        public T f38811c;

        /* renamed from: d */
        public boolean f38812d;

        public SingleElementObserver(MaybeObserver<? super T> maybeObserver) {
            this.f38809a = maybeObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38810b, disposable)) {
                this.f38810b = disposable;
                this.f38809a.mo4502a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38812d) {
                this.f38812d = true;
                T t = this.f38811c;
                this.f38811c = null;
                if (t == null) {
                    this.f38809a.mo4497c();
                } else {
                    this.f38809a.mo4496c(t);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38810b.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38810b.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38812d) {
                if (this.f38811c != null) {
                    this.f38812d = true;
                    this.f38810b.mo124a();
                    this.f38809a.mo4500a(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f38811c = t;
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38812d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38812d = true;
            this.f38809a.mo4500a(th);
        }
    }
}
