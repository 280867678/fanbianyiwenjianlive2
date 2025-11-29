package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class CompletableConcatIterable extends Completable {

    /* renamed from: a */
    public final Iterable<? extends CompletableSource> f35712a;

    /* loaded from: classes2.dex */
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {

        /* renamed from: a */
        public final CompletableObserver f35713a;

        /* renamed from: b */
        public final Iterator<? extends CompletableSource> f35714b;

        /* renamed from: c */
        public final SequentialDisposable f35715c = new SequentialDisposable();

        public ConcatInnerObserver(CompletableObserver completableObserver, Iterator<? extends CompletableSource> it) {
            this.f35713a = completableObserver;
            this.f35714b = it;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35715c.m5600a(disposable);
        }

        /* renamed from: b */
        public void m5545b() {
            if (!this.f35715c.mo123d() && getAndIncrement() == 0) {
                Iterator<? extends CompletableSource> it = this.f35714b;
                while (!this.f35715c.mo123d()) {
                    try {
                        if (!it.hasNext()) {
                            this.f35713a.mo4503c();
                            return;
                        }
                        try {
                            CompletableSource next = it.next();
                            ObjectHelper.m5573a(next, "The CompletableSource returned is null");
                            next.mo5750a(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            this.f35713a.mo4506a(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        this.f35713a.mo4506a(th2);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            m5545b();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35713a.mo4506a(th);
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        try {
            Iterator<? extends CompletableSource> it = this.f35712a.iterator();
            ObjectHelper.m5573a(it, "The iterator returned is null");
            ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(completableObserver, it);
            completableObserver.mo4508a(concatInnerObserver.f35715c);
            concatInnerObserver.m5545b();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5608a(th, completableObserver);
        }
    }
}
