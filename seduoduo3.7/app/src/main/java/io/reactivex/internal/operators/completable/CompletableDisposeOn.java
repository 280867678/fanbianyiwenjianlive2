package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class CompletableDisposeOn extends Completable {

    /* renamed from: a */
    public final CompletableSource f35733a;

    /* renamed from: b */
    public final Scheduler f35734b;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35733a.mo5750a(new DisposeOnObserver(completableObserver, this.f35734b));
    }

    /* loaded from: classes2.dex */
    static final class DisposeOnObserver implements CompletableObserver, Disposable, Runnable {

        /* renamed from: a */
        public final CompletableObserver f35735a;

        /* renamed from: b */
        public final Scheduler f35736b;

        /* renamed from: c */
        public Disposable f35737c;

        /* renamed from: d */
        public volatile boolean f35738d;

        public DisposeOnObserver(CompletableObserver completableObserver, Scheduler scheduler) {
            this.f35735a = completableObserver;
            this.f35736b = scheduler;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            if (this.f35738d) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f35735a.mo4506a(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            if (!this.f35738d) {
                this.f35735a.mo4503c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35738d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f35737c.mo124a();
            this.f35737c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f35737c, disposable)) {
                this.f35737c = disposable;
                this.f35735a.mo4508a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35738d = true;
            this.f35736b.mo4751a(this);
        }
    }
}
