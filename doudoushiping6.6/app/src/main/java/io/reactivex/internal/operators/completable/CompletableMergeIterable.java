package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class CompletableMergeIterable extends AbstractC17725a {

    /* renamed from: a */
    final Iterable<? extends AbstractC17814g> f56599a;

    public CompletableMergeIterable(Iterable<? extends AbstractC17814g> iterable) {
        this.f56599a = iterable;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        C17788a aVar = new C17788a();
        dVar.onSubscribe(aVar);
        try {
            Iterator it2 = (Iterator) C17871a.m16931a(this.f56599a.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            MergeCompletableObserver mergeCompletableObserver = new MergeCompletableObserver(dVar, aVar, atomicInteger);
            while (!aVar.isDisposed()) {
                try {
                    if (!it2.hasNext()) {
                        mergeCompletableObserver.onComplete();
                        return;
                    } else if (!aVar.isDisposed()) {
                        try {
                            AbstractC17814g gVar = (AbstractC17814g) C17871a.m16931a(it2.next(), "The iterator returned a null CompletableSource");
                            if (!aVar.isDisposed()) {
                                atomicInteger.getAndIncrement();
                                gVar.mo16999a(mergeCompletableObserver);
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            aVar.dispose();
                            mergeCompletableObserver.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    aVar.dispose();
                    mergeCompletableObserver.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            C17797a.m17024b(th3);
            dVar.onError(th3);
        }
    }

    /* loaded from: classes.dex */
    static final class MergeCompletableObserver extends AtomicBoolean implements AbstractC17785d {
        private static final long serialVersionUID = -7730517613164279224L;
        final AbstractC17785d actual;
        final C17788a set;
        final AtomicInteger wip;

        MergeCompletableObserver(AbstractC17785d dVar, C17788a aVar, AtomicInteger atomicInteger) {
            this.actual = dVar;
            this.set = aVar;
            this.wip = atomicInteger;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.set.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.set.dispose();
            if (compareAndSet(false, true)) {
                this.actual.onError(th);
            } else {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            if (this.wip.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.actual.onComplete();
            }
        }
    }
}
