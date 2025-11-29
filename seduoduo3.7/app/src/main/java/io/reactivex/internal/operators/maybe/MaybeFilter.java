package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class MaybeFilter<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Predicate<? super T> f37483b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new FilterMaybeObserver(maybeObserver, this.f37483b));
    }

    /* loaded from: classes2.dex */
    static final class FilterMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37484a;

        /* renamed from: b */
        public final Predicate<? super T> f37485b;

        /* renamed from: c */
        public Disposable f37486c;

        public FilterMaybeObserver(MaybeObserver<? super T> maybeObserver, Predicate<? super T> predicate) {
            this.f37484a = maybeObserver;
            this.f37485b = predicate;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            Disposable disposable = this.f37486c;
            this.f37486c = DisposableHelper.DISPOSED;
            disposable.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                if (this.f37485b.test(t)) {
                    this.f37484a.mo4496c(t);
                } else {
                    this.f37484a.mo4497c();
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37484a.mo4500a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37486c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37486c, disposable)) {
                this.f37486c = disposable;
                this.f37484a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37484a.mo4497c();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37484a.mo4500a(th);
        }
    }
}
