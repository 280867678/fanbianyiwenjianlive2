package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeFlatMapBiSelector<T, U, R> extends AbstractMaybeWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends MaybeSource<? extends U>> f37492b;

    /* renamed from: c */
    public final BiFunction<? super T, ? super U, ? extends R> f37493c;

    /* loaded from: classes2.dex */
    static final class FlatMapBiMainObserver<T, U, R> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final Function<? super T, ? extends MaybeSource<? extends U>> f37494a;

        /* renamed from: b */
        public final InnerObserver<T, U, R> f37495b;

        /* loaded from: classes2.dex */
        static final class InnerObserver<T, U, R> extends AtomicReference<Disposable> implements MaybeObserver<U> {

            /* renamed from: a */
            public final MaybeObserver<? super R> f37496a;

            /* renamed from: b */
            public final BiFunction<? super T, ? super U, ? extends R> f37497b;

            /* renamed from: c */
            public T f37498c;

            public InnerObserver(MaybeObserver<? super R> maybeObserver, BiFunction<? super T, ? super U, ? extends R> biFunction) {
                this.f37496a = maybeObserver;
                this.f37497b = biFunction;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(U u) {
                T t = this.f37498c;
                this.f37498c = null;
                try {
                    R apply = this.f37497b.apply(t, u);
                    ObjectHelper.m5573a(apply, "The resultSelector returned a null value");
                    this.f37496a.mo4496c(apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37496a.mo4500a(th);
                }
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37496a.mo4500a(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37496a.mo4497c();
            }
        }

        public FlatMapBiMainObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends MaybeSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.f37495b = new InnerObserver<>(maybeObserver, biFunction);
            this.f37494a = function;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f37495b);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                MaybeSource<? extends U> apply = this.f37494a.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends U> maybeSource = apply;
                if (DisposableHelper.m5616a(this.f37495b, (Disposable) null)) {
                    InnerObserver<T, U, R> innerObserver = this.f37495b;
                    innerObserver.f37498c = t;
                    maybeSource.mo5723a(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37495b.f37496a.mo4500a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f37495b.get());
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5613c(this.f37495b, disposable)) {
                this.f37495b.f37496a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37495b.f37496a.mo4500a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37495b.f37496a.mo4497c();
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        this.f37375a.mo5723a(new FlatMapBiMainObserver(maybeObserver, this.f37492b, this.f37493c));
    }
}
