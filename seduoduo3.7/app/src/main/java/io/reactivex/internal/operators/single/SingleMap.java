package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes2.dex */
public final class SingleMap<T, R> extends Single<R> {

    /* renamed from: a */
    public final SingleSource<? extends T> f39514a;

    /* renamed from: b */
    public final Function<? super T, ? extends R> f39515b;

    /* loaded from: classes2.dex */
    static final class MapSingleObserver<T, R> implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super R> f39516a;

        /* renamed from: b */
        public final Function<? super T, ? extends R> f39517b;

        public MapSingleObserver(SingleObserver<? super R> singleObserver, Function<? super T, ? extends R> function) {
            this.f39516a = singleObserver;
            this.f39517b = function;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39516a.mo4477a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                R apply = this.f39517b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
                this.f39516a.mo4472c(apply);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                mo4475a(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39516a.mo4475a(th);
        }
    }

    public SingleMap(SingleSource<? extends T> singleSource, Function<? super T, ? extends R> function) {
        this.f39514a = singleSource;
        this.f39515b = function;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        this.f39514a.mo5655a(new MapSingleObserver(singleObserver, this.f39515b));
    }
}
