package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class CompletableMergeArray extends Completable {

    /* renamed from: a */
    public final CompletableSource[] f35776a;

    /* loaded from: classes2.dex */
    static final class InnerCompletableObserver extends AtomicInteger implements CompletableObserver {

        /* renamed from: a */
        public final CompletableObserver f35777a;

        /* renamed from: b */
        public final AtomicBoolean f35778b;

        /* renamed from: c */
        public final CompositeDisposable f35779c;

        public InnerCompletableObserver(CompletableObserver completableObserver, AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, int i) {
            this.f35777a = completableObserver;
            this.f35778b = atomicBoolean;
            this.f35779c = compositeDisposable;
            lazySet(i);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35779c.mo5602b(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            if (decrementAndGet() == 0 && this.f35778b.compareAndSet(false, true)) {
                this.f35777a.mo4503c();
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35779c.mo124a();
            if (this.f35778b.compareAndSet(false, true)) {
                this.f35777a.mo4506a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        CompletableSource[] completableSourceArr;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        InnerCompletableObserver innerCompletableObserver = new InnerCompletableObserver(completableObserver, new AtomicBoolean(), compositeDisposable, this.f35776a.length + 1);
        completableObserver.mo4508a(compositeDisposable);
        for (CompletableSource completableSource : this.f35776a) {
            if (!compositeDisposable.mo123d()) {
                if (completableSource == null) {
                    compositeDisposable.mo124a();
                    innerCompletableObserver.mo4506a(new NullPointerException("A completable source is null"));
                    return;
                }
                completableSource.mo5750a(innerCompletableObserver);
            } else {
                return;
            }
        }
        innerCompletableObserver.mo4503c();
    }
}
