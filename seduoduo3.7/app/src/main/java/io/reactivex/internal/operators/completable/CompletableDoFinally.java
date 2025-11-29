package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class CompletableDoFinally extends Completable {

    /* renamed from: a */
    public final CompletableSource f35739a;

    /* renamed from: b */
    public final Action f35740b;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35739a.mo5750a(new DoFinallyObserver(completableObserver, this.f35740b));
    }

    /* loaded from: classes2.dex */
    static final class DoFinallyObserver extends AtomicInteger implements CompletableObserver, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35741a;

        /* renamed from: b */
        public final Action f35742b;

        /* renamed from: c */
        public Disposable f35743c;

        public DoFinallyObserver(CompletableObserver completableObserver, Action action) {
            this.f35741a = completableObserver;
            this.f35742b = action;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f35743c, disposable)) {
                this.f35743c = disposable;
                this.f35741a.mo4508a(this);
            }
        }

        /* renamed from: b */
        public void m5542b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f35742b.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            this.f35741a.mo4503c();
            m5542b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35743c.mo123d();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35741a.mo4506a(th);
            m5542b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35743c.mo124a();
            m5542b();
        }
    }
}
