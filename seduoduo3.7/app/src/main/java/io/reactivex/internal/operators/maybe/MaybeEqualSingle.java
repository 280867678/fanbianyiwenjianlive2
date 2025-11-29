package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeEqualSingle<T> extends Single<Boolean> {

    /* renamed from: a */
    public final MaybeSource<? extends T> f37472a;

    /* renamed from: b */
    public final MaybeSource<? extends T> f37473b;

    /* renamed from: c */
    public final BiPredicate<? super T, ? super T> f37474c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class EqualObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* renamed from: a */
        public final EqualCoordinator<T> f37479a;

        /* renamed from: b */
        public Object f37480b;

        public EqualObserver(EqualCoordinator<T> equalCoordinator) {
            this.f37479a = equalCoordinator;
        }

        /* renamed from: a */
        public void m5223a() {
            DisposableHelper.m5617a(this);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37480b = t;
            this.f37479a.m5224b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37479a.m5225a(this, th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37479a.m5224b();
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.f37474c);
        singleObserver.mo4477a(equalCoordinator);
        equalCoordinator.m5226a(this.f37472a, this.f37473b);
    }

    /* loaded from: classes2.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f37475a;

        /* renamed from: b */
        public final EqualObserver<T> f37476b = new EqualObserver<>(this);

        /* renamed from: c */
        public final EqualObserver<T> f37477c = new EqualObserver<>(this);

        /* renamed from: d */
        public final BiPredicate<? super T, ? super T> f37478d;

        public EqualCoordinator(SingleObserver<? super Boolean> singleObserver, BiPredicate<? super T, ? super T> biPredicate) {
            super(2);
            this.f37475a = singleObserver;
            this.f37478d = biPredicate;
        }

        /* renamed from: a */
        public void m5226a(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2) {
            maybeSource.mo5723a(this.f37476b);
            maybeSource2.mo5723a(this.f37477c);
        }

        /* renamed from: b */
        public void m5224b() {
            if (decrementAndGet() == 0) {
                Object obj = this.f37476b.f37480b;
                Object obj2 = this.f37477c.f37480b;
                if (obj == null || obj2 == null) {
                    this.f37475a.mo4472c(Boolean.valueOf(obj == null && obj2 == null));
                    return;
                }
                try {
                    this.f37475a.mo4472c(Boolean.valueOf(this.f37478d.test(obj, obj2)));
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37475a.mo4475a(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f37476b.get());
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37476b.m5223a();
            this.f37477c.m5223a();
        }

        /* renamed from: a */
        public void m5225a(EqualObserver<T> equalObserver, Throwable th) {
            if (getAndSet(0) > 0) {
                EqualObserver<T> equalObserver2 = this.f37476b;
                if (equalObserver == equalObserver2) {
                    this.f37477c.m5223a();
                } else {
                    equalObserver2.m5223a();
                }
                this.f37475a.mo4475a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
