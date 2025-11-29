package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.single.SingleMap;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleZipArray<T, R> extends Single<R> {

    /* renamed from: a */
    public final SingleSource<? extends T>[] f39577a;

    /* renamed from: b */
    public final Function<? super Object[], ? extends R> f39578b;

    /* loaded from: classes2.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        public SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            R apply = SingleZipArray.this.f39578b.apply(new Object[]{t});
            ObjectHelper.m5573a(apply, "The zipper returned a null value");
            return apply;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ZipSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

        /* renamed from: a */
        public final ZipCoordinator<T, ?> f39583a;

        /* renamed from: b */
        public final int f39584b;

        public ZipSingleObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.f39583a = zipCoordinator;
            this.f39584b = i;
        }

        /* renamed from: a */
        public void m4822a() {
            DisposableHelper.m5617a(this);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39583a.m4824a((ZipCoordinator<T, ?>) t, this.f39584b);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39583a.m4823a(th, this.f39584b);
        }
    }

    public SingleZipArray(SingleSource<? extends T>[] singleSourceArr, Function<? super Object[], ? extends R> function) {
        this.f39577a = singleSourceArr;
        this.f39578b = function;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        SingleSource<? extends T>[] singleSourceArr = this.f39577a;
        int length = singleSourceArr.length;
        if (length == 1) {
            singleSourceArr[0].mo5655a(new SingleMap.MapSingleObserver(singleObserver, new SingletonArrayFunc()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(singleObserver, length, this.f39578b);
        singleObserver.mo4477a(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.mo123d(); i++) {
            SingleSource<? extends T> singleSource = singleSourceArr[i];
            if (singleSource == null) {
                zipCoordinator.m4823a((Throwable) new NullPointerException("One of the sources is null"), i);
                return;
            } else {
                singleSource.mo5655a(zipCoordinator.f39581c[i]);
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final SingleObserver<? super R> f39579a;

        /* renamed from: b */
        public final Function<? super Object[], ? extends R> f39580b;

        /* renamed from: c */
        public final ZipSingleObserver<T>[] f39581c;

        /* renamed from: d */
        public final Object[] f39582d;

        public ZipCoordinator(SingleObserver<? super R> singleObserver, int i, Function<? super Object[], ? extends R> function) {
            super(i);
            this.f39579a = singleObserver;
            this.f39580b = function;
            ZipSingleObserver<T>[] zipSingleObserverArr = new ZipSingleObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipSingleObserverArr[i2] = new ZipSingleObserver<>(this, i2);
            }
            this.f39581c = zipSingleObserverArr;
            this.f39582d = new Object[i];
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (getAndSet(0) > 0) {
                for (ZipSingleObserver<T> zipSingleObserver : this.f39581c) {
                    zipSingleObserver.m4822a();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() <= 0;
        }

        /* renamed from: a */
        public void m4824a(T t, int i) {
            this.f39582d[i] = t;
            if (decrementAndGet() == 0) {
                try {
                    R apply = this.f39580b.apply(this.f39582d);
                    ObjectHelper.m5573a(apply, "The zipper returned a null value");
                    this.f39579a.mo4472c(apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f39579a.mo4475a(th);
                }
            }
        }

        /* renamed from: a */
        public void m4825a(int i) {
            ZipSingleObserver<T>[] zipSingleObserverArr = this.f39581c;
            int length = zipSingleObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                zipSingleObserverArr[i2].m4822a();
            }
            while (true) {
                i++;
                if (i < length) {
                    zipSingleObserverArr[i].m4822a();
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public void m4823a(Throwable th, int i) {
            if (getAndSet(0) > 0) {
                m4825a(i);
                this.f39579a.mo4475a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
