package io.reactivex.internal.operators.single;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

@Experimental
/* loaded from: classes2.dex */
public final class SingleDematerialize<T, R> extends Maybe<R> {

    /* renamed from: a */
    public final Single<T> f39401a;

    /* renamed from: b */
    public final Function<? super T, Notification<R>> f39402b;

    /* loaded from: classes2.dex */
    static final class DematerializeObserver<T, R> implements SingleObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super R> f39403a;

        /* renamed from: b */
        public final Function<? super T, Notification<R>> f39404b;

        /* renamed from: c */
        public Disposable f39405c;

        public DematerializeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, Notification<R>> function) {
            this.f39403a = maybeObserver;
            this.f39404b = function;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39405c.mo124a();
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                Notification<R> apply = this.f39404b.apply(t);
                ObjectHelper.m5573a(apply, "The selector returned a null Notification");
                Notification<R> notification = apply;
                if (notification.m5715f()) {
                    this.f39403a.mo4496c(notification.m5718c());
                } else if (notification.m5717d()) {
                    this.f39403a.mo4497c();
                } else {
                    this.f39403a.mo4500a(notification.m5719b());
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39403a.mo4500a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39405c.mo123d();
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39405c, disposable)) {
                this.f39405c = disposable;
                this.f39403a.mo4502a(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39403a.mo4500a(th);
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        this.f39401a.mo5655a(new DematerializeObserver(maybeObserver, this.f39402b));
    }
}
