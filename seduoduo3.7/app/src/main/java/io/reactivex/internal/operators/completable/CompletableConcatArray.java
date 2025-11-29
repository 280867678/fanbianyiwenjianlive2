package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class CompletableConcatArray extends Completable {

    /* renamed from: a */
    public final CompletableSource[] f35707a;

    /* loaded from: classes2.dex */
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {

        /* renamed from: a */
        public final CompletableObserver f35708a;

        /* renamed from: b */
        public final CompletableSource[] f35709b;

        /* renamed from: c */
        public int f35710c;

        /* renamed from: d */
        public final SequentialDisposable f35711d = new SequentialDisposable();

        public ConcatInnerObserver(CompletableObserver completableObserver, CompletableSource[] completableSourceArr) {
            this.f35708a = completableObserver;
            this.f35709b = completableSourceArr;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35711d.m5600a(disposable);
        }

        /* renamed from: b */
        public void m5546b() {
            if (!this.f35711d.mo123d() && getAndIncrement() == 0) {
                CompletableSource[] completableSourceArr = this.f35709b;
                while (!this.f35711d.mo123d()) {
                    int i = this.f35710c;
                    this.f35710c = i + 1;
                    if (i == completableSourceArr.length) {
                        this.f35708a.mo4503c();
                        return;
                    }
                    completableSourceArr[i].mo5750a(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            m5546b();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35708a.mo4506a(th);
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(completableObserver, this.f35707a);
        completableObserver.mo4508a(concatInnerObserver.f35711d);
        concatInnerObserver.m5546b();
    }
}
