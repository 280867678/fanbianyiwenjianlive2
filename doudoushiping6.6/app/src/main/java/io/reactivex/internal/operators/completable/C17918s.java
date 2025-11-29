package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.completable.C17916r;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.reactivex.internal.operators.completable.s */
/* loaded from: classes.dex */
public final class C17918s extends AbstractC17725a {

    /* renamed from: a */
    final Iterable<? extends AbstractC17814g> f56662a;

    public C17918s(Iterable<? extends AbstractC17814g> iterable) {
        this.f56662a = iterable;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        C17788a aVar = new C17788a();
        dVar.onSubscribe(aVar);
        try {
            Iterator it2 = (Iterator) C17871a.m16931a(this.f56662a.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            AtomicThrowable atomicThrowable = new AtomicThrowable();
            while (!aVar.isDisposed()) {
                try {
                    if (it2.hasNext()) {
                        if (!aVar.isDisposed()) {
                            try {
                                AbstractC17814g gVar = (AbstractC17814g) C17871a.m16931a(it2.next(), "The iterator returned a null CompletableSource");
                                if (!aVar.isDisposed()) {
                                    atomicInteger.getAndIncrement();
                                    gVar.mo16999a(new C17916r.C17917a(dVar, aVar, atomicThrowable, atomicInteger));
                                } else {
                                    return;
                                }
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                atomicThrowable.addThrowable(th);
                            }
                        } else {
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    atomicThrowable.addThrowable(th2);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    Throwable terminate = atomicThrowable.terminate();
                    if (terminate == null) {
                        dVar.onComplete();
                        return;
                    } else {
                        dVar.onError(terminate);
                        return;
                    }
                } else {
                    return;
                }
            }
        } catch (Throwable th3) {
            C17797a.m17024b(th3);
            dVar.onError(th3);
        }
    }
}
