package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class MaybeFilterSingle<T> extends Maybe<T> {

    /* renamed from: a */
    public final SingleSource<T> f37487a;

    /* renamed from: b */
    public final Predicate<? super T> f37488b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37487a.mo5655a(new FilterMaybeObserver(maybeObserver, this.f37488b));
    }

    /* loaded from: classes2.dex */
    static final class FilterMaybeObserver<T> implements SingleObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37489a;

        /* renamed from: b */
        public final Predicate<? super T> f37490b;

        /* renamed from: c */
        public Disposable f37491c;

        public FilterMaybeObserver(MaybeObserver<? super T> maybeObserver, Predicate<? super T> predicate) {
            this.f37489a = maybeObserver;
            this.f37490b = predicate;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            Disposable disposable = this.f37491c;
            this.f37491c = DisposableHelper.DISPOSED;
            disposable.mo124a();
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                if (this.f37490b.test(t)) {
                    this.f37489a.mo4496c(t);
                } else {
                    this.f37489a.mo4497c();
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37489a.mo4500a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37491c.mo123d();
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37491c, disposable)) {
                this.f37491c = disposable;
                this.f37489a.mo4502a(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f37489a.mo4500a(th);
        }
    }
}
