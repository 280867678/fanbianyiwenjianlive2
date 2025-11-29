package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@AbstractC17757d
/* loaded from: classes.dex */
public final class CompletableCache extends AbstractC17725a implements AbstractC17785d {

    /* renamed from: a */
    static final InnerCompletableCache[] f56572a = new InnerCompletableCache[0];

    /* renamed from: b */
    static final InnerCompletableCache[] f56573b = new InnerCompletableCache[0];

    /* renamed from: c */
    final AbstractC17814g f56574c;

    /* renamed from: d */
    final AtomicReference<InnerCompletableCache[]> f56575d = new AtomicReference<>(f56572a);

    /* renamed from: e */
    final AtomicBoolean f56576e = new AtomicBoolean();

    /* renamed from: f */
    Throwable f56577f;

    @Override // io.reactivex.AbstractC17785d
    public void onSubscribe(AbstractC17789b bVar) {
    }

    public CompletableCache(AbstractC17814g gVar) {
        this.f56574c = gVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        InnerCompletableCache innerCompletableCache = new InnerCompletableCache(dVar);
        dVar.onSubscribe(innerCompletableCache);
        if (m16914a(innerCompletableCache)) {
            if (innerCompletableCache.isDisposed()) {
                m16913b(innerCompletableCache);
            }
            if (this.f56576e.compareAndSet(false, true)) {
                this.f56574c.mo16999a(this);
                return;
            }
            return;
        }
        Throwable th = this.f56577f;
        if (th != null) {
            dVar.onError(th);
        } else {
            dVar.onComplete();
        }
    }

    @Override // io.reactivex.AbstractC17785d
    public void onError(Throwable th) {
        InnerCompletableCache[] andSet;
        this.f56577f = th;
        for (InnerCompletableCache innerCompletableCache : this.f56575d.getAndSet(f56573b)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.actual.onError(th);
            }
        }
    }

    @Override // io.reactivex.AbstractC17785d
    public void onComplete() {
        InnerCompletableCache[] andSet;
        for (InnerCompletableCache innerCompletableCache : this.f56575d.getAndSet(f56573b)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.actual.onComplete();
            }
        }
    }

    /* renamed from: a */
    boolean m16914a(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f56575d.get();
            if (innerCompletableCacheArr == f56573b) {
                return false;
            }
            int length = innerCompletableCacheArr.length;
            innerCompletableCacheArr2 = new InnerCompletableCache[length + 1];
            System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr2, 0, length);
            innerCompletableCacheArr2[length] = innerCompletableCache;
        } while (!this.f56575d.compareAndSet(innerCompletableCacheArr, innerCompletableCacheArr2));
        return true;
    }

    /* renamed from: b */
    void m16913b(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f56575d.get();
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
                        innerCompletableCacheArr2 = f56572a;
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
        } while (!this.f56575d.compareAndSet(innerCompletableCacheArr, innerCompletableCacheArr2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class InnerCompletableCache extends AtomicBoolean implements AbstractC17789b {
        private static final long serialVersionUID = 8943152917179642732L;
        final AbstractC17785d actual;

        InnerCompletableCache(AbstractC17785d dVar) {
            this.actual = dVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (compareAndSet(false, true)) {
                CompletableCache.this.m16913b(this);
            }
        }
    }
}
