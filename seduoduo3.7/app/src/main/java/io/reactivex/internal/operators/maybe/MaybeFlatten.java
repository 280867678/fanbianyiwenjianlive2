package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeFlatten<T, R> extends AbstractMaybeWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f37540b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        this.f37375a.mo5723a(new FlatMapMaybeObserver(maybeObserver, this.f37540b));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super R> f37541a;

        /* renamed from: b */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f37542b;

        /* renamed from: c */
        public Disposable f37543c;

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
                FlatMapMaybeObserver.this.f37541a.mo4496c(r);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                FlatMapMaybeObserver.this.f37541a.mo4500a(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                FlatMapMaybeObserver.this.f37541a.mo4497c();
            }
        }

        public FlatMapMaybeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends MaybeSource<? extends R>> function) {
            this.f37541a = maybeObserver;
            this.f37542b = function;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            this.f37543c.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                MaybeSource<? extends R> apply = this.f37542b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = apply;
                if (!mo123d()) {
                    maybeSource.mo5723a(new InnerObserver());
                }
            } catch (Exception e) {
                Exceptions.m5628b(e);
                this.f37541a.mo4500a(e);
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
            if (DisposableHelper.m5618a(this.f37543c, disposable)) {
                this.f37543c = disposable;
                this.f37541a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37541a.mo4500a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37541a.mo4497c();
        }
    }
}
