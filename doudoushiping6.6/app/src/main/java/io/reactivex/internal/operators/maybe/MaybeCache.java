package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeCache<T> extends AbstractC18571q<T> implements AbstractC18584t<T> {

    /* renamed from: a */
    static final CacheDisposable[] f57474a = new CacheDisposable[0];

    /* renamed from: b */
    static final CacheDisposable[] f57475b = new CacheDisposable[0];

    /* renamed from: c */
    final AtomicReference<AbstractC18587w<T>> f57476c;

    /* renamed from: d */
    final AtomicReference<CacheDisposable<T>[]> f57477d = new AtomicReference<>(f57474a);

    /* renamed from: e */
    T f57478e;

    /* renamed from: f */
    Throwable f57479f;

    @Override // io.reactivex.AbstractC18584t
    public void onSubscribe(AbstractC17789b bVar) {
    }

    public MaybeCache(AbstractC18587w<T> wVar) {
        this.f57476c = new AtomicReference<>(wVar);
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(tVar, this);
        tVar.onSubscribe(cacheDisposable);
        if (m16804a((CacheDisposable) cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                m16803b((CacheDisposable) cacheDisposable);
                return;
            }
            AbstractC18587w<T> andSet = this.f57476c.getAndSet(null);
            if (andSet != null) {
                andSet.mo15538a(this);
            }
        } else if (!cacheDisposable.isDisposed()) {
            Throwable th = this.f57479f;
            if (th != null) {
                tVar.onError(th);
                return;
            }
            Object obj = (T) this.f57478e;
            if (obj != null) {
                tVar.onSuccess(obj);
            } else {
                tVar.onComplete();
            }
        }
    }

    @Override // io.reactivex.AbstractC18584t
    public void onSuccess(T t) {
        CacheDisposable<T>[] andSet;
        this.f57478e = t;
        for (CacheDisposable<T> cacheDisposable : this.f57477d.getAndSet(f57475b)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.actual.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.AbstractC18584t
    public void onError(Throwable th) {
        CacheDisposable<T>[] andSet;
        this.f57479f = th;
        for (CacheDisposable<T> cacheDisposable : this.f57477d.getAndSet(f57475b)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.actual.onError(th);
            }
        }
    }

    @Override // io.reactivex.AbstractC18584t
    public void onComplete() {
        CacheDisposable<T>[] andSet;
        for (CacheDisposable<T> cacheDisposable : this.f57477d.getAndSet(f57475b)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.actual.onComplete();
            }
        }
    }

    /* renamed from: a */
    boolean m16804a(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f57477d.get();
            if (cacheDisposableArr == f57475b) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!this.f57477d.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m16803b(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f57477d.get();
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
                        cacheDisposableArr2 = f57474a;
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
        } while (!this.f57477d.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements AbstractC17789b {
        private static final long serialVersionUID = -5791853038359966195L;
        final AbstractC18584t<? super T> actual;

        CacheDisposable(AbstractC18584t<? super T> tVar, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.actual = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            MaybeCache<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m16803b((CacheDisposable) this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == null;
        }
    }
}
