package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class CompletableMergeArray extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g[] f56598a;

    public CompletableMergeArray(AbstractC17814g[] gVarArr) {
        this.f56598a = gVarArr;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        AbstractC17814g[] gVarArr;
        C17788a aVar = new C17788a();
        InnerCompletableObserver innerCompletableObserver = new InnerCompletableObserver(dVar, new AtomicBoolean(), aVar, this.f56598a.length + 1);
        dVar.onSubscribe(aVar);
        for (AbstractC17814g gVar : this.f56598a) {
            if (!aVar.isDisposed()) {
                if (gVar == null) {
                    aVar.dispose();
                    innerCompletableObserver.onError(new NullPointerException("A completable source is null"));
                    return;
                }
                gVar.mo16999a(innerCompletableObserver);
            } else {
                return;
            }
        }
        innerCompletableObserver.onComplete();
    }

    /* loaded from: classes.dex */
    static final class InnerCompletableObserver extends AtomicInteger implements AbstractC17785d {
        private static final long serialVersionUID = -8360547806504310570L;
        final AbstractC17785d actual;
        final AtomicBoolean once;
        final C17788a set;

        InnerCompletableObserver(AbstractC17785d dVar, AtomicBoolean atomicBoolean, C17788a aVar, int i) {
            this.actual = dVar;
            this.once = atomicBoolean;
            this.set = aVar;
            lazySet(i);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.set.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.set.dispose();
            if (this.once.compareAndSet(false, true)) {
                this.actual.onError(th);
            } else {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (decrementAndGet() == 0 && this.once.compareAndSet(false, true)) {
                this.actual.onComplete();
            }
        }
    }
}
