package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class MaybeToSingle<T> extends Single<T> implements HasUpstreamMaybeSource<T> {

    /* renamed from: a */
    public final MaybeSource<T> f37669a;

    /* renamed from: b */
    public final T f37670b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f37669a.mo5723a(new ToSingleMaybeSubscriber(singleObserver, this.f37670b));
    }

    /* loaded from: classes2.dex */
    static final class ToSingleMaybeSubscriber<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f37671a;

        /* renamed from: b */
        public final T f37672b;

        /* renamed from: c */
        public Disposable f37673c;

        public ToSingleMaybeSubscriber(SingleObserver<? super T> singleObserver, T t) {
            this.f37671a = singleObserver;
            this.f37672b = t;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37673c.mo124a();
            this.f37673c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37673c = DisposableHelper.DISPOSED;
            this.f37671a.mo4472c(t);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37673c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37673c, disposable)) {
                this.f37673c = disposable;
                this.f37671a.mo4477a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37673c = DisposableHelper.DISPOSED;
            T t = this.f37672b;
            if (t != null) {
                this.f37671a.mo4472c(t);
            } else {
                this.f37671a.mo4475a(new NoSuchElementException("The MaybeSource is empty"));
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37673c = DisposableHelper.DISPOSED;
            this.f37671a.mo4475a(th);
        }
    }
}
