package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeMap;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class MaybeZipIterable<T, R> extends Maybe<R> {

    /* renamed from: a */
    public final Iterable<? extends MaybeSource<? extends T>> f37694a;

    /* renamed from: b */
    public final Function<? super Object[], ? extends R> f37695b;

    /* loaded from: classes2.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        public SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            R apply = MaybeZipIterable.this.f37695b.apply(new Object[]{t});
            ObjectHelper.m5573a(apply, "The zipper returned a null value");
            return apply;
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        MaybeSource[] maybeSourceArr = new MaybeSource[8];
        try {
            MaybeSource[] maybeSourceArr2 = maybeSourceArr;
            int i = 0;
            for (MaybeSource<? extends T> maybeSource : this.f37694a) {
                if (maybeSource == null) {
                    EmptyDisposable.m5607a(new NullPointerException("One of the sources is null"), maybeObserver);
                    return;
                }
                if (i == maybeSourceArr2.length) {
                    maybeSourceArr2 = (MaybeSource[]) Arrays.copyOf(maybeSourceArr2, (i >> 2) + i);
                }
                i++;
                maybeSourceArr2[i] = maybeSource;
            }
            if (i == 0) {
                EmptyDisposable.m5610a(maybeObserver);
            } else if (i == 1) {
                maybeSourceArr2[0].mo5723a(new MaybeMap.MapMaybeObserver(maybeObserver, new SingletonArrayFunc()));
            } else {
                MaybeZipArray.ZipCoordinator zipCoordinator = new MaybeZipArray.ZipCoordinator(maybeObserver, i, this.f37695b);
                maybeObserver.mo4502a(zipCoordinator);
                for (int i2 = 0; i2 < i && !zipCoordinator.mo123d(); i2++) {
                    maybeSourceArr2[i2].mo5723a(zipCoordinator.f37690c[i2]);
                }
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5607a(th, maybeObserver);
        }
    }
}
