package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeFlatMapNotification<T, R> extends AbstractMaybeWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f37520b;

    /* renamed from: c */
    public final Function<? super Throwable, ? extends MaybeSource<? extends R>> f37521c;

    /* renamed from: d */
    public final Callable<? extends MaybeSource<? extends R>> f37522d;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        this.f37375a.mo5723a(new FlatMapMaybeObserver(maybeObserver, this.f37520b, this.f37521c, this.f37522d));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super R> f37523a;

        /* renamed from: b */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f37524b;

        /* renamed from: c */
        public final Function<? super Throwable, ? extends MaybeSource<? extends R>> f37525c;

        /* renamed from: d */
        public final Callable<? extends MaybeSource<? extends R>> f37526d;

        /* renamed from: e */
        public Disposable f37527e;

        /* loaded from: classes2.dex */
        final class InnerObserver implements MaybeObserver<R> {
            public InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(FlatMapMaybeObserver.this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(R r) {
                FlatMapMaybeObserver.this.f37523a.mo4496c(r);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                FlatMapMaybeObserver.this.f37523a.mo4500a(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                FlatMapMaybeObserver.this.f37523a.mo4497c();
            }
        }

        public FlatMapMaybeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends MaybeSource<? extends R>> function, Function<? super Throwable, ? extends MaybeSource<? extends R>> function2, Callable<? extends MaybeSource<? extends R>> callable) {
            this.f37523a = maybeObserver;
            this.f37524b = function;
            this.f37525c = function2;
            this.f37526d = callable;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            this.f37527e.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                MaybeSource<? extends R> apply = this.f37524b.apply(t);
                ObjectHelper.m5573a(apply, "The onSuccessMapper returned a null MaybeSource");
                apply.mo5723a(new InnerObserver());
            } catch (Exception e) {
                Exceptions.m5628b(e);
                this.f37523a.mo4500a(e);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37527e, disposable)) {
                this.f37527e = disposable;
                this.f37523a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            try {
                MaybeSource<? extends R> call = this.f37526d.call();
                ObjectHelper.m5573a(call, "The onCompleteSupplier returned a null MaybeSource");
                call.mo5723a(new InnerObserver());
            } catch (Exception e) {
                Exceptions.m5628b(e);
                this.f37523a.mo4500a(e);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            try {
                MaybeSource<? extends R> apply = this.f37525c.apply(th);
                ObjectHelper.m5573a(apply, "The onErrorMapper returned a null MaybeSource");
                apply.mo5723a(new InnerObserver());
            } catch (Exception e) {
                Exceptions.m5628b(e);
                this.f37523a.mo4500a(new CompositeException(th, e));
            }
        }
    }
}
