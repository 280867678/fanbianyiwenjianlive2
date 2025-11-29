package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleFlatMap<T, R> extends Single<R> {

    /* renamed from: a */
    public final SingleSource<? extends T> f39453a;

    /* renamed from: b */
    public final Function<? super T, ? extends SingleSource<? extends R>> f39454b;

    /* loaded from: classes2.dex */
    static final class SingleFlatMapCallback<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super R> f39455a;

        /* renamed from: b */
        public final Function<? super T, ? extends SingleSource<? extends R>> f39456b;

        /* loaded from: classes2.dex */
        static final class FlatMapSingleObserver<R> implements SingleObserver<R> {

            /* renamed from: a */
            public final AtomicReference<Disposable> f39457a;

            /* renamed from: b */
            public final SingleObserver<? super R> f39458b;

            public FlatMapSingleObserver(AtomicReference<Disposable> atomicReference, SingleObserver<? super R> singleObserver) {
                this.f39457a = atomicReference;
                this.f39458b = singleObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5616a(this.f39457a, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(R r) {
                this.f39458b.mo4472c(r);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f39458b.mo4475a(th);
            }
        }

        public SingleFlatMapCallback(SingleObserver<? super R> singleObserver, Function<? super T, ? extends SingleSource<? extends R>> function) {
            this.f39455a = singleObserver;
            this.f39456b = function;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                SingleSource<? extends R> apply = this.f39456b.apply(t);
                ObjectHelper.m5573a(apply, "The single returned by the mapper is null");
                SingleSource<? extends R> singleSource = apply;
                if (!mo123d()) {
                    singleSource.mo5655a(new FlatMapSingleObserver(this, this.f39455a));
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39455a.mo4475a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f39455a.mo4477a(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39455a.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        this.f39453a.mo5655a(new SingleFlatMapCallback(singleObserver, this.f39454b));
    }
}
