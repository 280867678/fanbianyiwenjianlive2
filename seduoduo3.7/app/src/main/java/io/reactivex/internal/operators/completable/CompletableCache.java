package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableCache extends Completable implements CompletableObserver {

    /* renamed from: a */
    public static final InnerCompletableCache[] f35686a = new InnerCompletableCache[0];

    /* renamed from: b */
    public static final InnerCompletableCache[] f35687b = new InnerCompletableCache[0];

    /* renamed from: c */
    public final CompletableSource f35688c;

    /* renamed from: d */
    public final AtomicReference<InnerCompletableCache[]> f35689d;

    /* renamed from: e */
    public final AtomicBoolean f35690e;

    /* renamed from: f */
    public Throwable f35691f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class InnerCompletableCache extends AtomicBoolean implements Disposable {

        /* renamed from: a */
        public final CompletableObserver f35692a;

        public InnerCompletableCache(CompletableObserver completableObserver) {
            this.f35692a = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (compareAndSet(false, true)) {
                CompletableCache.this.m5552b(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get();
        }
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4508a(Disposable disposable) {
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4506a(Throwable th) {
        InnerCompletableCache[] andSet;
        this.f35691f = th;
        for (InnerCompletableCache innerCompletableCache : this.f35689d.getAndSet(f35687b)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.f35692a.mo4506a(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        InnerCompletableCache innerCompletableCache = new InnerCompletableCache(completableObserver);
        completableObserver.mo4508a(innerCompletableCache);
        if (m5553a(innerCompletableCache)) {
            if (innerCompletableCache.mo123d()) {
                m5552b(innerCompletableCache);
            }
            if (this.f35690e.compareAndSet(false, true)) {
                this.f35688c.mo5750a(this);
                return;
            }
            return;
        }
        Throwable th = this.f35691f;
        if (th != null) {
            completableObserver.mo4506a(th);
        } else {
            completableObserver.mo4503c();
        }
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: c */
    public void mo4503c() {
        InnerCompletableCache[] andSet;
        for (InnerCompletableCache innerCompletableCache : this.f35689d.getAndSet(f35687b)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.f35692a.mo4503c();
            }
        }
    }

    /* renamed from: a */
    public boolean m5553a(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f35689d.get();
            if (innerCompletableCacheArr == f35687b) {
                return false;
            }
            int length = innerCompletableCacheArr.length;
            innerCompletableCacheArr2 = new InnerCompletableCache[length + 1];
            System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr2, 0, length);
            innerCompletableCacheArr2[length] = innerCompletableCache;
        } while (!this.f35689d.compareAndSet(innerCompletableCacheArr, innerCompletableCacheArr2));
        return true;
    }

    /* renamed from: b */
    public void m5552b(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f35689d.get();
            int length = innerCompletableCacheArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (innerCompletableCacheArr[i2] == innerCompletableCache) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        innerCompletableCacheArr2 = f35686a;
                    } else {
                        InnerCompletableCache[] innerCompletableCacheArr3 = new InnerCompletableCache[length - 1];
                        System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr3, 0, i);
                        System.arraycopy(innerCompletableCacheArr, i + 1, innerCompletableCacheArr3, i, (length - i) - 1);
                        innerCompletableCacheArr2 = innerCompletableCacheArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f35689d.compareAndSet(innerCompletableCacheArr, innerCompletableCacheArr2));
    }
}
