package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.completable.CompletableMergeDelayErrorArray;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class CompletableMergeDelayErrorIterable extends Completable {

    /* renamed from: a */
    public final Iterable<? extends CompletableSource> f35785a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo4508a(compositeDisposable);
        try {
            Iterator<? extends CompletableSource> it = this.f35785a.iterator();
            ObjectHelper.m5573a(it, "The source iterator returned is null");
            Iterator<? extends CompletableSource> it2 = it;
            AtomicInteger atomicInteger = new AtomicInteger(1);
            AtomicThrowable atomicThrowable = new AtomicThrowable();
            while (!compositeDisposable.mo123d()) {
                try {
                    if (it2.hasNext()) {
                        if (!compositeDisposable.mo123d()) {
                            try {
                                CompletableSource next = it2.next();
                                ObjectHelper.m5573a(next, "The iterator returned a null CompletableSource");
                                CompletableSource completableSource = next;
                                if (!compositeDisposable.mo123d()) {
                                    atomicInteger.getAndIncrement();
                                    completableSource.mo5750a(new CompletableMergeDelayErrorArray.MergeInnerCompletableObserver(completableObserver, compositeDisposable, atomicThrowable, atomicInteger));
                                } else {
                                    return;
                                }
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                atomicThrowable.m4696a(th);
                            }
                        } else {
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    atomicThrowable.m4696a(th2);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    Throwable b = atomicThrowable.m4695b();
                    if (b == null) {
                        completableObserver.mo4503c();
                        return;
                    } else {
                        completableObserver.mo4506a(b);
                        return;
                    }
                } else {
                    return;
                }
            }
        } catch (Throwable th3) {
            Exceptions.m5628b(th3);
            completableObserver.mo4506a(th3);
        }
    }
}
