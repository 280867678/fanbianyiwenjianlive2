package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class CompletableMergeIterable extends Completable {

    /* renamed from: a */
    public final Iterable<? extends CompletableSource> f35786a;

    /* loaded from: classes2.dex */
    static final class MergeCompletableObserver extends AtomicBoolean implements CompletableObserver {

        /* renamed from: a */
        public final CompositeDisposable f35787a;

        /* renamed from: b */
        public final CompletableObserver f35788b;

        /* renamed from: c */
        public final AtomicInteger f35789c;

        public MergeCompletableObserver(CompletableObserver completableObserver, CompositeDisposable compositeDisposable, AtomicInteger atomicInteger) {
            this.f35788b = completableObserver;
            this.f35787a = compositeDisposable;
            this.f35789c = atomicInteger;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35787a.mo5602b(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            if (this.f35789c.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.f35788b.mo4503c();
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35787a.mo124a();
            if (compareAndSet(false, true)) {
                this.f35788b.mo4506a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo4508a(compositeDisposable);
        try {
            Iterator<? extends CompletableSource> it = this.f35786a.iterator();
            ObjectHelper.m5573a(it, "The source iterator returned is null");
            Iterator<? extends CompletableSource> it2 = it;
            AtomicInteger atomicInteger = new AtomicInteger(1);
            MergeCompletableObserver mergeCompletableObserver = new MergeCompletableObserver(completableObserver, compositeDisposable, atomicInteger);
            while (!compositeDisposable.mo123d()) {
                try {
                    if (!it2.hasNext()) {
                        mergeCompletableObserver.mo4503c();
                        return;
                    } else if (!compositeDisposable.mo123d()) {
                        try {
                            CompletableSource next = it2.next();
                            ObjectHelper.m5573a(next, "The iterator returned a null CompletableSource");
                            CompletableSource completableSource = next;
                            if (!compositeDisposable.mo123d()) {
                                atomicInteger.getAndIncrement();
                                completableSource.mo5750a(mergeCompletableObserver);
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            compositeDisposable.mo124a();
                            mergeCompletableObserver.mo4506a(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    compositeDisposable.mo124a();
                    mergeCompletableObserver.mo4506a(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            Exceptions.m5628b(th3);
            completableObserver.mo4506a(th3);
        }
    }
}
