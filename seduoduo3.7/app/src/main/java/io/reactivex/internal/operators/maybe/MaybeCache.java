package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeCache<T> extends Maybe<T> implements MaybeObserver<T> {

    /* renamed from: a */
    public static final CacheDisposable[] f37382a = new CacheDisposable[0];

    /* renamed from: b */
    public static final CacheDisposable[] f37383b = new CacheDisposable[0];

    /* renamed from: c */
    public final AtomicReference<MaybeSource<T>> f37384c;

    /* renamed from: d */
    public final AtomicReference<CacheDisposable<T>[]> f37385d;

    /* renamed from: e */
    public T f37386e;

    /* renamed from: f */
    public Throwable f37387f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37388a;

        public CacheDisposable(MaybeObserver<? super T> maybeObserver, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.f37388a = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            MaybeCache<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m5236b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == null;
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public void mo4502a(Disposable disposable) {
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public void mo4500a(Throwable th) {
        CacheDisposable<T>[] andSet;
        this.f37387f = th;
        for (CacheDisposable<T> cacheDisposable : this.f37385d.getAndSet(f37383b)) {
            if (!cacheDisposable.mo123d()) {
                cacheDisposable.f37388a.mo4500a(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(maybeObserver, this);
        maybeObserver.mo4502a(cacheDisposable);
        if (m5237a((CacheDisposable) cacheDisposable)) {
            if (cacheDisposable.mo123d()) {
                m5236b(cacheDisposable);
                return;
            }
            MaybeSource<T> andSet = this.f37384c.getAndSet(null);
            if (andSet != null) {
                andSet.mo5723a(this);
            }
        } else if (!cacheDisposable.mo123d()) {
            Throwable th = this.f37387f;
            if (th != null) {
                maybeObserver.mo4500a(th);
                return;
            }
            Object obj = (T) this.f37386e;
            if (obj != null) {
                maybeObserver.mo4496c(obj);
            } else {
                maybeObserver.mo4497c();
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4496c(T t) {
        CacheDisposable<T>[] andSet;
        this.f37386e = t;
        for (CacheDisposable<T> cacheDisposable : this.f37385d.getAndSet(f37383b)) {
            if (!cacheDisposable.mo123d()) {
                cacheDisposable.f37388a.mo4496c(t);
            }
        }
    }

    /* renamed from: a */
    public boolean m5237a(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f37385d.get();
            if (cacheDisposableArr == f37383b) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!this.f37385d.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4497c() {
        CacheDisposable<T>[] andSet;
        for (CacheDisposable<T> cacheDisposable : this.f37385d.getAndSet(f37383b)) {
            if (!cacheDisposable.mo123d()) {
                cacheDisposable.f37388a.mo4497c();
            }
        }
    }

    /* renamed from: b */
    public void m5236b(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f37385d.get();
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
                        cacheDisposableArr2 = f37382a;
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
        } while (!this.f37385d.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }
}
