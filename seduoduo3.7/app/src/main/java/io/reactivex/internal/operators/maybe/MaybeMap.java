package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes2.dex */
public final class MaybeMap<T, R> extends AbstractMaybeWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends R> f37570b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        this.f37375a.mo5723a(new MapMaybeObserver(maybeObserver, this.f37570b));
    }

    /* loaded from: classes2.dex */
    static final class MapMaybeObserver<T, R> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super R> f37571a;

        /* renamed from: b */
        public final Function<? super T, ? extends R> f37572b;

        /* renamed from: c */
        public Disposable f37573c;

        public MapMaybeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends R> function) {
            this.f37571a = maybeObserver;
            this.f37572b = function;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            Disposable disposable = this.f37573c;
            this.f37573c = DisposableHelper.DISPOSED;
            disposable.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                R apply = this.f37572b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null item");
                this.f37571a.mo4496c(apply);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37571a.mo4500a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37573c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37573c, disposable)) {
                this.f37573c = disposable;
                this.f37571a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37571a.mo4497c();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37571a.mo4500a(th);
        }
    }
}
