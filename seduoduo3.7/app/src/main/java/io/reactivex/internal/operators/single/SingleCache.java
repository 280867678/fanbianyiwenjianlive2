package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleCache<T> extends Single<T> implements SingleObserver<T> {

    /* renamed from: a */
    public static final CacheDisposable[] f39357a = new CacheDisposable[0];

    /* renamed from: b */
    public static final CacheDisposable[] f39358b = new CacheDisposable[0];

    /* renamed from: c */
    public final SingleSource<? extends T> f39359c;

    /* renamed from: d */
    public final AtomicInteger f39360d;

    /* renamed from: e */
    public final AtomicReference<CacheDisposable<T>[]> f39361e;

    /* renamed from: f */
    public T f39362f;

    /* renamed from: g */
    public Throwable f39363g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CacheDisposable<T> extends AtomicBoolean implements Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39364a;

        /* renamed from: b */
        public final SingleCache<T> f39365b;

        public CacheDisposable(SingleObserver<? super T> singleObserver, SingleCache<T> singleCache) {
            this.f39364a = singleObserver;
            this.f39365b = singleCache;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (compareAndSet(false, true)) {
                this.f39365b.m4841b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get();
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4477a(Disposable disposable) {
    }

    /* renamed from: a */
    public boolean m4842a(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f39361e.get();
            if (cacheDisposableArr == f39358b) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!this.f39361e.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(singleObserver, this);
        singleObserver.mo4477a(cacheDisposable);
        if (m4842a((CacheDisposable) cacheDisposable)) {
            if (cacheDisposable.mo123d()) {
                m4841b(cacheDisposable);
            }
            if (this.f39360d.getAndIncrement() == 0) {
                this.f39359c.mo5655a(this);
                return;
            }
            return;
        }
        Throwable th = this.f39363g;
        if (th != null) {
            singleObserver.mo4475a(th);
        } else {
            singleObserver.mo4472c((T) this.f39362f);
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: c */
    public void mo4472c(T t) {
        CacheDisposable<T>[] andSet;
        this.f39362f = t;
        for (CacheDisposable<T> cacheDisposable : this.f39361e.getAndSet(f39358b)) {
            if (!cacheDisposable.mo123d()) {
                cacheDisposable.f39364a.mo4472c(t);
            }
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4475a(Throwable th) {
        CacheDisposable<T>[] andSet;
        this.f39363g = th;
        for (CacheDisposable<T> cacheDisposable : this.f39361e.getAndSet(f39358b)) {
            if (!cacheDisposable.mo123d()) {
                cacheDisposable.f39364a.mo4475a(th);
            }
        }
    }

    /* renamed from: b */
    public void m4841b(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f39361e.get();
            int length = cacheDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (cacheDisposableArr[i2] == cacheDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        cacheDisposableArr2 = f39357a;
                    } else {
                        CacheDisposable<T>[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                        System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i);
                        System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr3, i, (length - i) - 1);
                        cacheDisposableArr2 = cacheDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f39361e.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }
}
