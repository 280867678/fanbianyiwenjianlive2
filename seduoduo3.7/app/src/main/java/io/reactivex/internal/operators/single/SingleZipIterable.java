package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.single.SingleMap;
import io.reactivex.internal.operators.single.SingleZipArray;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class SingleZipIterable<T, R> extends Single<R> {

    /* renamed from: a */
    public final Iterable<? extends SingleSource<? extends T>> f39585a;

    /* renamed from: b */
    public final Function<? super Object[], ? extends R> f39586b;

    /* loaded from: classes2.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        public SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            R apply = SingleZipIterable.this.f39586b.apply(new Object[]{t});
            ObjectHelper.m5573a(apply, "The zipper returned a null value");
            return apply;
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        SingleSource[] singleSourceArr = new SingleSource[8];
        try {
            SingleSource[] singleSourceArr2 = singleSourceArr;
            int i = 0;
            for (SingleSource<? extends T> singleSource : this.f39585a) {
                if (singleSource == null) {
                    EmptyDisposable.m5605a(new NullPointerException("One of the sources is null"), singleObserver);
                    return;
                }
                if (i == singleSourceArr2.length) {
                    singleSourceArr2 = (SingleSource[]) Arrays.copyOf(singleSourceArr2, (i >> 2) + i);
                }
                i++;
                singleSourceArr2[i] = singleSource;
            }
            if (i == 0) {
                EmptyDisposable.m5605a(new NoSuchElementException(), singleObserver);
            } else if (i == 1) {
                singleSourceArr2[0].mo5655a(new SingleMap.MapSingleObserver(singleObserver, new SingletonArrayFunc()));
            } else {
                SingleZipArray.ZipCoordinator zipCoordinator = new SingleZipArray.ZipCoordinator(singleObserver, i, this.f39586b);
                singleObserver.mo4477a(zipCoordinator);
                for (int i2 = 0; i2 < i && !zipCoordinator.mo123d(); i2++) {
                    singleSourceArr2[i2].mo5655a(zipCoordinator.f39581c[i2]);
                }
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }
}
