package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeFlatMapSingle<T, R> extends Single<R> {

    /* renamed from: a */
    public final MaybeSource<T> f37528a;

    /* renamed from: b */
    public final Function<? super T, ? extends SingleSource<? extends R>> f37529b;

    /* loaded from: classes2.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super R> f37530a;

        /* renamed from: b */
        public final Function<? super T, ? extends SingleSource<? extends R>> f37531b;

        public FlatMapMaybeObserver(SingleObserver<? super R> singleObserver, Function<? super T, ? extends SingleSource<? extends R>> function) {
            this.f37530a = singleObserver;
            this.f37531b = function;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                SingleSource<? extends R> apply = this.f37531b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null SingleSource");
                SingleSource<? extends R> singleSource = apply;
                if (!mo123d()) {
                    singleSource.mo5655a(new FlatMapSingleObserver(this, this.f37530a));
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                mo4500a(th);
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
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f37530a.mo4477a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37530a.mo4475a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37530a.mo4475a(new NoSuchElementException());
        }
    }

    /* loaded from: classes2.dex */
    static final class FlatMapSingleObserver<R> implements SingleObserver<R> {

        /* renamed from: a */
        public final AtomicReference<Disposable> f37532a;

        /* renamed from: b */
        public final SingleObserver<? super R> f37533b;

        public FlatMapSingleObserver(AtomicReference<Disposable> atomicReference, SingleObserver<? super R> singleObserver) {
            this.f37532a = atomicReference;
            this.f37533b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            DisposableHelper.m5616a(this.f37532a, disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(R r) {
            this.f37533b.mo4472c(r);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f37533b.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        this.f37528a.mo5723a(new FlatMapMaybeObserver(singleObserver, this.f37529b));
    }
}
