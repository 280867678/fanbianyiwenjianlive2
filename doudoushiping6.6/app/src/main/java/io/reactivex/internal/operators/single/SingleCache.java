package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleCache<T> extends AbstractC17748ai<T> implements AbstractC17751al<T> {

    /* renamed from: a */
    static final CacheDisposable[] f58621a = new CacheDisposable[0];

    /* renamed from: b */
    static final CacheDisposable[] f58622b = new CacheDisposable[0];

    /* renamed from: c */
    final AbstractC17761ao<? extends T> f58623c;

    /* renamed from: d */
    final AtomicInteger f58624d = new AtomicInteger();

    /* renamed from: e */
    final AtomicReference<CacheDisposable<T>[]> f58625e = new AtomicReference<>(f58621a);

    /* renamed from: f */
    T f58626f;

    /* renamed from: g */
    Throwable f58627g;

    @Override // io.reactivex.AbstractC17751al
    public void onSubscribe(AbstractC17789b bVar) {
    }

    public SingleCache(AbstractC17761ao<? extends T> aoVar) {
        this.f58623c = aoVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(alVar, this);
        alVar.onSubscribe(cacheDisposable);
        if (m16675a((CacheDisposable) cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                m16674b((CacheDisposable) cacheDisposable);
            }
            if (this.f58624d.getAndIncrement() == 0) {
                this.f58623c.mo17163a(this);
                return;
            }
            return;
        }
        Throwable th = this.f58627g;
        if (th != null) {
            alVar.onError(th);
        } else {
            alVar.onSuccess((T) this.f58626f);
        }
    }

    /* renamed from: a */
    boolean m16675a(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f58625e.get();
            if (cacheDisposableArr == f58622b) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!this.f58625e.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m16674b(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f58625e.get();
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
                        cacheDisposableArr2 = f58621a;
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
        } while (!this.f58625e.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSuccess(T t) {
        CacheDisposable<T>[] andSet;
        this.f58626f = t;
        for (CacheDisposable<T> cacheDisposable : this.f58625e.getAndSet(f58622b)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.actual.onSuccess(t);
            }
        }
    }

    @Override // io.reactivex.AbstractC17751al
    public void onError(Throwable th) {
        CacheDisposable<T>[] andSet;
        this.f58627g = th;
        for (CacheDisposable<T> cacheDisposable : this.f58625e.getAndSet(f58622b)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.actual.onError(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class CacheDisposable<T> extends AtomicBoolean implements AbstractC17789b {
        private static final long serialVersionUID = 7514387411091976596L;
        final AbstractC17751al<? super T> actual;
        final SingleCache<T> parent;

        CacheDisposable(AbstractC17751al<? super T> alVar, SingleCache<T> singleCache) {
            this.actual = alVar;
            this.parent = singleCache;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.m16674b((CacheDisposable) this);
            }
        }
    }
}
