package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class CompletableMergeDelayErrorArray extends Completable {

    /* renamed from: a */
    public final CompletableSource[] f35780a;

    /* loaded from: classes2.dex */
    static final class MergeInnerCompletableObserver implements CompletableObserver {

        /* renamed from: a */
        public final CompletableObserver f35781a;

        /* renamed from: b */
        public final CompositeDisposable f35782b;

        /* renamed from: c */
        public final AtomicThrowable f35783c;

        /* renamed from: d */
        public final AtomicInteger f35784d;

        public MergeInnerCompletableObserver(CompletableObserver completableObserver, CompositeDisposable compositeDisposable, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
            this.f35781a = completableObserver;
            this.f35782b = compositeDisposable;
            this.f35783c = atomicThrowable;
            this.f35784d = atomicInteger;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35782b.mo5602b(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            m5538a();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            if (this.f35783c.m4696a(th)) {
                m5538a();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        /* renamed from: a */
        public void m5538a() {
            if (this.f35784d.decrementAndGet() == 0) {
                Throwable b = this.f35783c.m4695b();
                if (b == null) {
                    this.f35781a.mo4503c();
                } else {
                    this.f35781a.mo4506a(b);
                }
            }
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        CompletableSource[] completableSourceArr;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        AtomicInteger atomicInteger = new AtomicInteger(this.f35780a.length + 1);
        AtomicThrowable atomicThrowable = new AtomicThrowable();
        completableObserver.mo4508a(compositeDisposable);
        for (CompletableSource completableSource : this.f35780a) {
            if (!compositeDisposable.mo123d()) {
                if (completableSource == null) {
                    atomicThrowable.m4696a(new NullPointerException("A completable source is null"));
                    atomicInteger.decrementAndGet();
                } else {
                    completableSource.mo5750a(new MergeInnerCompletableObserver(completableObserver, compositeDisposable, atomicThrowable, atomicInteger));
                }
            } else {
                return;
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable b = atomicThrowable.m4695b();
            if (b == null) {
                completableObserver.mo4503c();
            } else {
                completableObserver.mo4506a(b);
            }
        }
    }
}
