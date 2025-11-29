package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableElementAtMaybe<T> extends Maybe<T> implements FuseToObservable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38274a;

    /* renamed from: b */
    public final long f38275b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f38274a.mo4970a(new ElementAtObserver(maybeObserver, this.f38275b));
    }

    /* loaded from: classes2.dex */
    static final class ElementAtObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f38276a;

        /* renamed from: b */
        public final long f38277b;

        /* renamed from: c */
        public Disposable f38278c;

        /* renamed from: d */
        public long f38279d;

        /* renamed from: e */
        public boolean f38280e;

        public ElementAtObserver(MaybeObserver<? super T> maybeObserver, long j) {
            this.f38276a = maybeObserver;
            this.f38277b = j;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38278c, disposable)) {
                this.f38278c = disposable;
                this.f38276a.mo4502a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38280e) {
                this.f38280e = true;
                this.f38276a.mo4497c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38278c.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38278c.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38280e) {
                long j = this.f38279d;
                if (j == this.f38277b) {
                    this.f38280e = true;
                    this.f38278c.mo124a();
                    this.f38276a.mo4496c(t);
                    return;
                }
                this.f38279d = j + 1;
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38280e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38280e = true;
            this.f38276a.mo4500a(th);
        }
    }
}
