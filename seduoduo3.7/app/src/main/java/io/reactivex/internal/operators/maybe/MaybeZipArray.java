package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeMap;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeZipArray<T, R> extends Maybe<R> {

    /* renamed from: a */
    public final MaybeSource<? extends T>[] f37686a;

    /* renamed from: b */
    public final Function<? super Object[], ? extends R> f37687b;

    /* loaded from: classes2.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        public SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            R apply = MaybeZipArray.this.f37687b.apply(new Object[]{t});
            ObjectHelper.m5573a(apply, "The zipper returned a null value");
            return apply;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ZipMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* renamed from: a */
        public final ZipCoordinator<T, ?> f37692a;

        /* renamed from: b */
        public final int f37693b;

        public ZipMaybeObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.f37692a = zipCoordinator;
            this.f37693b = i;
        }

        /* renamed from: a */
        public void m5195a() {
            DisposableHelper.m5617a(this);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37692a.m5198a((ZipCoordinator<T, ?>) t, this.f37693b);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37692a.m5196b(this.f37693b);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37692a.m5197a(th, this.f37693b);
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        MaybeSource<? extends T>[] maybeSourceArr = this.f37686a;
        int length = maybeSourceArr.length;
        if (length == 1) {
            maybeSourceArr[0].mo5723a(new MaybeMap.MapMaybeObserver(maybeObserver, new SingletonArrayFunc()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(maybeObserver, length, this.f37687b);
        maybeObserver.mo4502a(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.mo123d(); i++) {
            MaybeSource<? extends T> maybeSource = maybeSourceArr[i];
            if (maybeSource == null) {
                zipCoordinator.m5197a((Throwable) new NullPointerException("One of the sources is null"), i);
                return;
            } else {
                maybeSource.mo5723a(zipCoordinator.f37690c[i]);
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super R> f37688a;

        /* renamed from: b */
        public final Function<? super Object[], ? extends R> f37689b;

        /* renamed from: c */
        public final ZipMaybeObserver<T>[] f37690c;

        /* renamed from: d */
        public final Object[] f37691d;

        public ZipCoordinator(MaybeObserver<? super R> maybeObserver, int i, Function<? super Object[], ? extends R> function) {
            super(i);
            this.f37688a = maybeObserver;
            this.f37689b = function;
            ZipMaybeObserver<T>[] zipMaybeObserverArr = new ZipMaybeObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2] = new ZipMaybeObserver<>(this, i2);
            }
            this.f37690c = zipMaybeObserverArr;
            this.f37691d = new Object[i];
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (getAndSet(0) > 0) {
                for (ZipMaybeObserver<T> zipMaybeObserver : this.f37690c) {
                    zipMaybeObserver.m5195a();
                }
            }
        }

        /* renamed from: b */
        public void m5196b(int i) {
            if (getAndSet(0) > 0) {
                m5199a(i);
                this.f37688a.mo4497c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() <= 0;
        }

        /* renamed from: a */
        public void m5198a(T t, int i) {
            this.f37691d[i] = t;
            if (decrementAndGet() == 0) {
                try {
                    R apply = this.f37689b.apply(this.f37691d);
                    ObjectHelper.m5573a(apply, "The zipper returned a null value");
                    this.f37688a.mo4496c(apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37688a.mo4500a(th);
                }
            }
        }

        /* renamed from: a */
        public void m5199a(int i) {
            ZipMaybeObserver<T>[] zipMaybeObserverArr = this.f37690c;
            int length = zipMaybeObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2].m5195a();
            }
            while (true) {
                i++;
                if (i < length) {
                    zipMaybeObserverArr[i].m5195a();
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public void m5197a(Throwable th, int i) {
            if (getAndSet(0) > 0) {
                m5199a(i);
                this.f37688a.mo4500a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
